package giaodien.nhansu;

import dulieu.NhanVienDuLieu;
import giaodien.chung.KhungQuanLy;
import java.sql.Date;
import java.util.List;
import javax.swing.*;
import thucthe.NhanVien;
import tienich.DinhDang;
import tienich.PhienDangNhap;

public class NhanVienKhung extends KhungQuanLy<NhanVien> {
    private final NhanVienDuLieu dl = new NhanVienDuLieu();
    private final JTextField ten = them("Họ tên", new JTextField());
    private final JComboBox<String> gioiTinh = them("Giới tính", new JComboBox<>(new String[]{"Nam", "Nữ"}));
    private final JTextField ngaySinh = them("Ngày sinh (dd/MM/yyyy)", new JTextField());
    private final JTextField diaChi = them("Địa chỉ", new JTextField());
    private final JTextField sdt = them("Số điện thoại", new JTextField());
    private final JTextField email = them("Email", new JTextField());
    private final JComboBox<String> chucVu = them("Chức vụ", taoOChucVu());
    private final JTextField luong = them("Lương cơ bản", new JTextField());
    private final JTextField vaoLam = them("Ngày vào làm (dd/MM/yyyy)", new JTextField());
    private final JCheckBox dangLam = them("Trạng thái", new JCheckBox("Đang làm việc", true));

    private static JComboBox<String> taoOChucVu() {
        JComboBox<String> cb = new JComboBox<>(new String[]{"Nhân viên bán hàng", "Thu ngân", "Thủ kho", "Quản lý"});
        cb.setEditable(true);
        return cb;
    }

    public NhanVienKhung() {
        super(true, "Mã", "Họ tên", "Giới tính", "Ngày sinh", "Điện thoại", "Chức vụ", "Lương", "Vào làm", "Trạng thái");
    }

    protected List<NhanVien> layDuLieu(String k) throws Exception {
        return dl.layTatCa();
    }

    protected Object[] dong(NhanVien x) {
        return new Object[]{x.getMaNV(), x.getHoTen(), x.getGioiTinh(), DinhDang.ngay(x.getNgaySinh()),
            x.getSoDienThoai(), x.getChucVu(), DinhDang.tien(x.getLuongCoBan()), DinhDang.ngay(x.getNgayVaoLam()),
            x.isTrangThai() ? "Đang làm" : "Đã nghỉ"};
    }

    protected void doLenBieuMau(NhanVien x) {
        ten.setText(x.getHoTen());
        gioiTinh.setSelectedItem(x.getGioiTinh());
        ngaySinh.setText(DinhDang.ngay(x.getNgaySinh()));
        diaChi.setText(x.getDiaChi() == null ? "" : x.getDiaChi());
        sdt.setText(x.getSoDienThoai() == null ? "" : x.getSoDienThoai());
        email.setText(x.getEmail() == null ? "" : x.getEmail());
        chucVu.setSelectedItem(x.getChucVu() == null ? "" : x.getChucVu());
        luong.setText(String.valueOf(x.getLuongCoBan()));
        vaoLam.setText(DinhDang.ngay(x.getNgayVaoLam()));
        dangLam.setSelected(x.isTrangThai());
    }

    private NhanVien doc(int ma) {
        NhanVien x = new NhanVien();
        x.setMaNV(ma);
        x.setHoTen(DinhDang.batBuoc(ten.getText(), "họ tên"));
        x.setGioiTinh((String) gioiTinh.getSelectedItem());
        Date ns = DinhDang.docNgay(ngaySinh.getText());
        if (DinhDang.laTuongLai(ns)) {
            throw new IllegalArgumentException("Ngày sinh không được lớn hơn ngày hiện tại");
        }
        x.setNgaySinh(ns);
        x.setDiaChi(DinhDang.rongThanhNull(diaChi.getText()));
        x.setSoDienThoai(DinhDang.kiemTraSDT(sdt.getText()));
        x.setEmail(DinhDang.kiemTraEmail(email.getText()));
        Object cvObj = chucVu.getEditor().getItem();
        x.setChucVu(DinhDang.rongThanhNull(cvObj == null ? null : cvObj.toString()));
        x.setLuongCoBan(DinhDang.docSo(luong.getText(), "Lương"));
        Date vl = DinhDang.docNgayBatBuoc(vaoLam.getText(), "ngày vào làm");
        if (ns != null && !vl.after(ns)) {
            throw new IllegalArgumentException("Ngày vào làm phải sau ngày sinh");
        }
        x.setNgayVaoLam(vl);
        x.setTrangThai(dangLam.isSelected());
        return x;
    }

    protected void themMoi() throws Exception {
        dl.them(doc(0));
    }

    protected void capNhat() throws Exception {
        NhanVien x = doc(dangChon.getMaNV());
        if (PhienDangNhap.taiKhoan != null
                && x.getMaNV() == PhienDangNhap.taiKhoan.getMaNV()
                && !x.isTrangThai()) {
            throw new IllegalArgumentException("Không thể chuyển trạng thái 'Đã nghỉ' cho chính nhân viên đang đăng nhập");
        }
        dl.sua(x);
    }

    protected void xoa() throws Exception {
        if (dangChon.getMaNV() == PhienDangNhap.taiKhoan.getMaNV()) {
            throw new IllegalArgumentException("Không thể xóa chính mình");
        }
        dl.xoa(dangChon.getMaNV());
    }
}
