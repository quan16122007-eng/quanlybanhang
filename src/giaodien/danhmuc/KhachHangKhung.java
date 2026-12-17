package giaodien.danhmuc;

import dulieu.KhachHangDuLieu;
import giaodien.chung.KhungQuanLy;
import java.sql.Date;
import java.util.List;
import javax.swing.*;
import thucthe.KhachHang;
import tienich.DinhDang;

public class KhachHangKhung extends KhungQuanLy<KhachHang> {
    private final KhachHangDuLieu dl = new KhachHangDuLieu();
    private final JTextField hoTen = them("Họ tên", new JTextField());
    private final JComboBox<String> gioiTinh = them("Giới tính", new JComboBox<>(new String[]{"", "Nam", "Nữ"}));
    private final JTextField ngaySinh = them("Ngày sinh (dd/MM/yyyy)", new JTextField());
    private final JTextField sdt = them("Số điện thoại", new JTextField());
    private final JTextField email = them("Email", new JTextField());
    private final JTextField diaChi = them("Địa chỉ", new JTextField());

    public KhachHangKhung() {
        super(true, "Mã KH", "Họ tên", "Giới tính", "Ngày sinh", "Điện thoại", "Email", "Địa chỉ", "Ngày ĐK");
    }

    @Override
    protected List<KhachHang> layDuLieu(String k) throws Exception {
        return dl.layTatCa();
    }

    @Override
    protected Object[] dong(KhachHang x) {
        return new Object[]{x.getMaKH(), x.getHoTen(), x.getGioiTinh(), DinhDang.ngay(x.getNgaySinh()),
            x.getSoDienThoai(), x.getEmail(), x.getDiaChi(), DinhDang.ngay(x.getNgayDangKy())};
    }

    @Override
    protected void doLenBieuMau(KhachHang x) {
        hoTen.setText(x.getHoTen() == null ? "" : x.getHoTen());
        gioiTinh.setSelectedItem(x.getGioiTinh() == null ? "" : x.getGioiTinh());
        ngaySinh.setText(DinhDang.ngay(x.getNgaySinh()));
        sdt.setText(x.getSoDienThoai() == null ? "" : x.getSoDienThoai());
        email.setText(x.getEmail() == null ? "" : x.getEmail());
        diaChi.setText(x.getDiaChi() == null ? "" : x.getDiaChi());
    }

    private KhachHang doc(int ma) {
        KhachHang x = new KhachHang();
        x.setMaKH(ma);
        x.setHoTen(DinhDang.batBuoc(hoTen.getText(), "họ tên khách hàng"));
        String gt = (String) gioiTinh.getSelectedItem();
        x.setGioiTinh(DinhDang.rongThanhNull(gt));
        Date ns = DinhDang.docNgay(ngaySinh.getText());
        if (DinhDang.laTuongLai(ns)) {
            throw new IllegalArgumentException("Ngày sinh không được lớn hơn ngày hiện tại");
        }
        x.setNgaySinh(ns);
        x.setSoDienThoai(DinhDang.kiemTraSDT(sdt.getText()));
        x.setEmail(DinhDang.kiemTraEmail(email.getText()));
        x.setDiaChi(DinhDang.rongThanhNull(diaChi.getText()));
        return x;
    }

    @Override
    protected void themMoi() throws Exception {
        dl.them(doc(0));
    }

    @Override
    protected void capNhat() throws Exception {
        dl.sua(doc(dangChon.getMaKH()));
    }

    @Override
    protected void xoa() throws Exception {
        if (dangChon.getMaKH() == 1) {
            throw new IllegalArgumentException("Không thể xóa khách hàng mặc định (Khách lẻ)");
        }
        dl.xoa(dangChon.getMaKH());
    }
}
