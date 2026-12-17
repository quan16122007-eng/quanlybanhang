package giaodien.thongke;

import dulieu.ThongKeDuLieu;
import giaodien.chung.CanTaiLai;
import giaodien.chung.GiaoDien;
import java.awt.*;
import java.text.ParseException;
import java.time.LocalDate;
import java.util.*;
import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import tienich.DinhDang;

public class ThongKeKhung extends JPanel implements CanTaiLai {
    private final ThongKeDuLieu dl = new ThongKeDuLieu();
    private final JComboBox<String> loai = new JComboBox<>(new String[]{"Doanh thu theo ngày", "Doanh thu theo tháng",
        "Lợi nhuận theo tháng", "Sản phẩm bán chạy", "Sản phẩm sắp hết"});
    private final JTextField tu = new JTextField(DinhDang.ngay(java.sql.Date.valueOf(LocalDate.now().withDayOfMonth(1))), 9);
    private final JTextField den = new JTextField(DinhDang.ngay(new Date()), 9);
    private final JTextField nam = new JTextField(String.valueOf(LocalDate.now().getYear()), 5);
    private final JSpinner top = new JSpinner(new SpinnerNumberModel(5, 1, 100, 1));
    private final DefaultTableModel moHinh = GiaoDien.moHinh();
    private final BieuDoCot bieuDo = new BieuDoCot();
    private final JScrollPane cuonBang = GiaoDien.cuon(GiaoDien.bang(moHinh));
    private final JPanel giua = new JPanel(new GridLayout(2, 1, 0, 12));

    public ThongKeKhung() {
        setLayout(new BorderLayout(0, 12));
        setBackground(GiaoDien.NEN);
        setBorder(BorderFactory.createEmptyBorder(16, 16, 16, 16));
        add(GiaoDien.hang(loai, new JLabel("Từ:"), tu, new JLabel("Đến:"), den, new JLabel("Năm:"), nam,
                new JLabel("Top:"), top, GiaoDien.nut("Xem", GiaoDien.CHINH, this::taiLai)), BorderLayout.NORTH);
        tu.addActionListener(e -> taiLai());
        den.addActionListener(e -> taiLai());
        nam.addActionListener(e -> taiLai());
        giua.setOpaque(false);
        giua.add(bieuDo);
        giua.add(cuonBang);
        add(giua, BorderLayout.CENTER);
        loai.addActionListener(e -> taiLai());
    }

    @Override
    public void taiLai() {
        try {
            int k = loai.getSelectedIndex();
            List<Object[]> ds;
            String[] cot;
            int nhan = 0;
            int giaTri = 2;
            boolean laTien = true;
            boolean nhieuNam = false;

            if (k == 0) {
                java.sql.Date dTu = DinhDang.docNgayBatBuoc(tu.getText(), "từ ngày");
                java.sql.Date dDen = DinhDang.docNgayBatBuoc(den.getText(), "đến ngày");
                DinhDang.kiemTraKhoangNgay(dTu, dDen);
                nhieuNam = dTu.toLocalDate().getYear() != dDen.toLocalDate().getYear();
                ds = dl.theoNgay(dTu, dDen);
                cot = new String[]{"Ngày", "Số hóa đơn", "Doanh thu"};
            } else if (k == 1) {
                ds = dl.theoThang(DinhDang.docNam(nam.getText()));
                cot = new String[]{"Tháng", "Số hóa đơn", "Doanh thu"};
            } else if (k == 2) {
                ds = dl.loiNhuan(DinhDang.docNam(nam.getText()));
                cot = new String[]{"Tháng", "Doanh thu bán", "Giá vốn", "Lợi nhuận gộp"};
                giaTri = 3;
            } else if (k == 3) {
                try {
                    top.commitEdit();
                } catch (ParseException ex) {
                    throw new IllegalArgumentException("Top phải là số nguyên từ 1 đến 100");
                }
                java.sql.Date dTu = DinhDang.docNgay(tu.getText());
                java.sql.Date dDen = DinhDang.docNgay(den.getText());
                DinhDang.kiemTraKhoangNgay(dTu, dDen);
                ds = dl.banChay((Integer) top.getValue(), dTu, dDen);
                cot = new String[]{"Mã SP", "Tên sản phẩm", "Số lượng", "Doanh thu"};
                nhan = 1;
                laTien = false;
            } else {
                ds = dl.sapHet();
                cot = new String[]{"Mã SP", "Tên sản phẩm", "Loại", "ĐVT", "Tồn kho"};
                nhan = 1;
            }

            moHinh.setDataVector(new Object[0][0], cot);
            Map<String, Long> m = new LinkedHashMap<>();
            for (Object[] d : ds) {
                if (k < 4) {
                    String ten;
                    if (k == 0 && d[nhan] instanceof Date) {
                        String ngayDayDu = DinhDang.ngay((Date) d[nhan]);
                        ten = nhieuNam ? ngayDayDu.substring(0, 6) + ngayDayDu.substring(8) : ngayDayDu.substring(0, 5);
                    } else if (k == 1 || k == 2) {
                        ten = "T" + d[nhan];
                    } else {
                        ten = String.valueOf(d[nhan]);
                        if (ten.length() > 14) {
                            ten = ten.substring(0, 13) + "…";
                        }
                        if (m.containsKey(ten)) {
                            ten = ten + " (#" + d[0] + ")";
                        }
                    }
                    long gt = d[giaTri] instanceof Number ? ((Number) d[giaTri]).longValue() : 0L;
                    m.put(ten, gt);
                }
                Object[] hien = d.clone();
                if (k == 0 && d[0] instanceof Date) {
                    hien[0] = DinhDang.ngay((Date) d[0]);
                }
                for (int i = 0; i < cot.length; i++) {
                    if (cot[i].startsWith("Doanh") || cot[i].startsWith("Giá") || cot[i].startsWith("Lợi")) {
                        hien[i] = DinhDang.tien(d[i]);
                    }
                }
                moHinh.addRow(hien);
            }

            giua.removeAll();
            if (k < 4) {
                giua.setLayout(new GridLayout(2, 1, 0, 12));
                giua.add(bieuDo);
                giua.add(cuonBang);
                bieuDo.dat(m, laTien);
            } else {
                giua.setLayout(new GridLayout(1, 1));
                giua.add(cuonBang);
            }
            giua.revalidate();
            giua.repaint();
        } catch (Exception e) {
            GiaoDien.baoLoi(this, e);
        }
    }
}
