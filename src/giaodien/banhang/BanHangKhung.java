package giaodien.banhang;

import dulieu.HoaDonDuLieu;
import dulieu.KhachHangDuLieu;
import java.util.ArrayList;
import java.util.List;
import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import thucthe.ChiTietHoaDon;
import thucthe.HoaDon;
import thucthe.KhachHang;
import tienich.DinhDang;
import tienich.PhienDangNhap;

public class BanHangKhung extends KhungLapPhieu {
    private final JComboBox<KhachHang> khach = new JComboBox<>();
    private final JComboBox<String> hinhThuc = new JComboBox<>(new String[]{"Tiền mặt", "Chuyển khoản", "Thẻ"});
    private final JComboBox<String> trangThai = new JComboBox<>(new String[]{"Đã thanh toán", "Chưa thanh toán"});
    private final JTextField giamGia = new JTextField("0");
    private final JTextField ghiChu = new JTextField();

    public BanHangKhung() {
        super(true, "Lập hóa đơn");
        Object[][] o = {{"Khách hàng", khach}, {"Thanh toán", hinhThuc}, {"Trạng thái", trangThai},
            {"Giảm giá (đ)", giamGia}, {"Ghi chú", ghiChu}};
        for (Object[] x : o) {
            thongTin.add(new JLabel((String) x[0]));
            thongTin.add((JComponent) x[1]);
        }
        giamGia.getDocument().addDocumentListener(new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent e) {
                veGio();
            }

            @Override
            public void removeUpdate(DocumentEvent e) {
                veGio();
            }

            @Override
            public void changedUpdate(DocumentEvent e) {
                veGio();
            }
        });
    }

    @Override
    protected String vanBanTong() {
        long tong = tongTien();
        String s = giamGia == null ? "0" : giamGia.getText().trim();
        if (s.isEmpty() || s.equals("0")) {
            return "Tổng tiền: " + DinhDang.tien(tong);
        }
        try {
            long giam = DinhDang.docSo(s, "Giảm giá");
            if (giam > tong) {
                return "Tổng: " + DinhDang.tien(tong) + " (Giảm giá vượt tổng tiền!)";
            }
            return "Tổng: " + DinhDang.tien(tong) + "  |  Phải trả: " + DinhDang.tien(tong - giam);
        } catch (IllegalArgumentException e) {
            return "Tổng: " + DinhDang.tien(tong) + " (Giảm giá không hợp lệ)";
        }
    }

    @Override
    protected void napDanhMuc() throws Exception {
        KhachHang cu = (KhachHang) khach.getSelectedItem();
        int maCu = cu == null ? -1 : cu.getMaKH();
        khach.removeAllItems();
        int chonLai = -1;
        int idx = 0;
        for (KhachHang x : new KhachHangDuLieu().layTatCa()) {
            khach.addItem(x);
            if (x.getMaKH() == maCu) {
                chonLai = idx;
            }
            idx++;
        }
        if (chonLai >= 0) {
            khach.setSelectedIndex(chonLai);
        }
    }

    @Override
    protected String luu() throws Exception {
        KhachHang kh = (KhachHang) khach.getSelectedItem();
        if (kh == null) {
            throw new IllegalArgumentException("Chưa có khách hàng để lập hóa đơn");
        }
        HoaDon h = new HoaDon();
        h.setMaNV(PhienDangNhap.taiKhoan.getMaNV());
        h.setMaKH(kh.getMaKH());
        String chuoiGiam = giamGia.getText().trim();
        h.setGiamGia(chuoiGiam.isEmpty() ? 0 : DinhDang.docSo(chuoiGiam, "Giảm giá"));
        if (h.getGiamGia() > tongTien()) {
            throw new IllegalArgumentException("Giảm giá không được lớn hơn tổng tiền");
        }
        h.setHinhThucThanhToan((String) hinhThuc.getSelectedItem());
        h.setTrangThai((String) trangThai.getSelectedItem());
        h.setGhiChu(DinhDang.rongThanhNull(ghiChu.getText()));
        List<ChiTietHoaDon> ds = new ArrayList<>();
        for (Dong d : gio.values()) {
            ChiTietHoaDon ct = new ChiTietHoaDon();
            ct.setMaSP(d.sp.getMaSP());
            ct.setSoLuong(d.soLuong);
            ct.setDonGia(d.gia);
            ds.add(ct);
        }
        long phaiTra = tongTien() - h.getGiamGia();
        int ma = new HoaDonDuLieu().lapHoaDon(h, ds);
        giamGia.setText("0");
        ghiChu.setText("");
        return "Đã lập hóa đơn HD" + ma + "\nKhách cần trả: " + DinhDang.tien(phaiTra);
    }
}
