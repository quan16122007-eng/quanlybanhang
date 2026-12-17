package tienich;

import java.sql.Date;
import java.text.*;
import java.time.LocalDate;
import java.util.Locale;

public class DinhDang {
    private static DecimalFormat taoDinhDangSo() {
        return new DecimalFormat("#,##0", DecimalFormatSymbols.getInstance(new Locale("vi", "VN")));
    }

    public static String tien(Object so) {
        return taoDinhDangSo().format(so == null ? 0 : so) + " đ";
    }

    public static String so(Object so) {
        return taoDinhDangSo().format(so == null ? 0 : so);
    }

    public static String ngay(java.util.Date d) {
        return d == null ? "" : new SimpleDateFormat("dd/MM/yyyy").format(d);
    }

    public static String ngayGio(java.util.Date d) {
        return d == null ? "" : new SimpleDateFormat("dd/MM/yyyy HH:mm").format(d);
    }

    public static Date docNgay(String s) {
        if (s == null || s.trim().isEmpty()) {
            return null;
        }
        String chuoi = s.trim();
        if (!chuoi.matches("\\d{1,2}/\\d{1,2}/\\d{4}")) {
            throw new IllegalArgumentException("Ngày phải có dạng dd/MM/yyyy (năm gồm 4 chữ số): " + s);
        }
        try {
            SimpleDateFormat f = new SimpleDateFormat("dd/MM/yyyy");
            f.setLenient(false);
            Date kq = new Date(f.parse(chuoi).getTime());
            int nam = kq.toLocalDate().getYear();
            if (nam < 1900 || nam > 2100) {
                throw new IllegalArgumentException("Năm phải nằm trong khoảng 1900 - 2100: " + s);
            }
            return kq;
        } catch (ParseException e) {
            throw new IllegalArgumentException("Ngày không hợp lệ (định dạng dd/MM/yyyy): " + s);
        }
    }

    public static Date docNgayBatBuoc(String s, String tenO) {
        Date d = docNgay(batBuoc(s, tenO));
        if (d == null) {
            throw new IllegalArgumentException("Chưa nhập " + tenO);
        }
        return d;
    }

    public static int docNam(String s) {
        String chuoi = batBuoc(s, "năm");
        if (!chuoi.matches("\\d{4}")) {
            throw new IllegalArgumentException("Năm phải gồm 4 chữ số (1900 - 2100)");
        }
        int nam = Integer.parseInt(chuoi);
        if (nam < 1900 || nam > 2100) {
            throw new IllegalArgumentException("Năm phải nằm trong khoảng 1900 - 2100");
        }
        return nam;
    }

    public static long docSo(String s, String tenO) {
        if (s == null) {
            throw new IllegalArgumentException("Chưa nhập " + tenO);
        }
        String sach = s.trim().replaceAll("[\\sđĐ]+$", "").replaceAll("\\s+", "");
        if (!sach.matches("\\d{1,15}") && !sach.matches("\\d{1,3}([.,]\\d{3})+")) {
            throw new IllegalArgumentException(tenO + " phải là số nguyên không âm hợp lệ");
        }
        String so = sach.replaceAll("[.,]", "");
        if (so.length() > 15) {
            throw new IllegalArgumentException(tenO + " vượt quá giới hạn cho phép");
        }
        return Long.parseLong(so);
    }

    public static String batBuoc(String s, String tenO) {
        if (s == null || s.trim().isEmpty()) {
            throw new IllegalArgumentException("Chưa nhập " + tenO);
        }
        return s.trim();
    }

    public static String rongThanhNull(String s) {
        return (s == null || s.trim().isEmpty()) ? null : s.trim();
    }

    public static String kiemTraSDT(String s) {
        String kq = rongThanhNull(s);
        if (kq != null && !kq.matches("0\\d{9,10}")) {
            throw new IllegalArgumentException("Số điện thoại không hợp lệ (gồm 10-11 chữ số, bắt đầu bằng 0)");
        }
        return kq;
    }

    public static String kiemTraEmail(String s) {
        String kq = rongThanhNull(s);
        if (kq != null && !kq.matches("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")) {
            throw new IllegalArgumentException("Email không đúng định dạng");
        }
        return kq;
    }

    public static void kiemTraKhoangNgay(Date tu, Date den) {
        if (tu != null && den != null && tu.after(den)) {
            throw new IllegalArgumentException("Từ ngày không được lớn hơn đến ngày");
        }
    }

    public static boolean laTuongLai(Date d) {
        return d != null && d.toLocalDate().isAfter(LocalDate.now());
    }
}
