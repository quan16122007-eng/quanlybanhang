package giaodien.nhansu;

import dulieu.NhanVienDuLieu;
import dulieu.TaiKhoanDuLieu;
import giaodien.chung.KhungQuanLy;
import java.util.List;
import javax.swing.*;
import thucthe.NhanVien;
import thucthe.TaiKhoan;
import tienich.DinhDang;
import tienich.PhienDangNhap;

public class TaiKhoanKhung extends KhungQuanLy<TaiKhoan> {
    private final TaiKhoanDuLieu dl = new TaiKhoanDuLieu();
    private final JTextField ten = them("Tên đăng nhập", new JTextField());
    private final JPasswordField matKhau = them("Mật khẩu (tối thiểu 6 ký tự)", new JPasswordField());
    private final JComboBox<NhanVien> nhanVien = them("Nhân viên", new JComboBox<>());
    private final JComboBox<String> vaiTro = them("Vai trò", new JComboBox<>(new String[]{"NhanVien", "Admin"}));
    private final JCheckBox hoatDong = them("Trạng thái", new JCheckBox("Đang hoạt động", true));

    public TaiKhoanKhung() {
        super(true, "Tên đăng nhập", "Nhân viên", "Vai trò", "Trạng thái");
    }

    @Override
    protected void napDanhMuc() throws Exception {
        nhanVien.removeAllItems();
        for (NhanVien x : new NhanVienDuLieu().layTatCa()) {
            nhanVien.addItem(x);
        }
    }

    protected List<TaiKhoan> layDuLieu(String k) throws Exception {
        return dl.layTatCa();
    }

    protected Object[] dong(TaiKhoan x) {
        return new Object[]{x.getTenDangNhap(), x.getHoTen(), x.getVaiTro(), x.isTrangThai() ? "Hoạt động" : "Đã khóa"};
    }

    protected void doLenBieuMau(TaiKhoan x) {
        ten.setText(x.getTenDangNhap());
        ten.setEnabled(false);
        matKhau.setText(x.getMatKhau());
        for (int i = 0; i < nhanVien.getItemCount(); i++) {
            if (nhanVien.getItemAt(i).getMaNV() == x.getMaNV()) {
                nhanVien.setSelectedIndex(i);
                break;
            }
        }
        vaiTro.setSelectedItem(x.getVaiTro());
        hoatDong.setSelected(x.isTrangThai());
    }

    private TaiKhoan doc(String tenDN, boolean laThemMoi) {
        if (laThemMoi && !tenDN.matches("[A-Za-z0-9_.-]{3,50}")) {
            throw new IllegalArgumentException("Tên đăng nhập gồm 3-50 ký tự chữ, số hoặc _ . - (không dấu, không khoảng trắng)");
        }
        NhanVien nv = (NhanVien) nhanVien.getSelectedItem();
        if (nv == null) {
            throw new IllegalArgumentException("Chưa có nhân viên để gán tài khoản");
        }
        String mk = new String(matKhau.getPassword());
        if (mk.trim().length() < 6 || mk.contains(" ")) {
            throw new IllegalArgumentException("Mật khẩu phải có ít nhất 6 ký tự và không chứa khoảng trắng");
        }
        TaiKhoan x = new TaiKhoan();
        x.setTenDangNhap(tenDN);
        x.setMatKhau(mk);
        x.setMaNV(nv.getMaNV());
        x.setVaiTro((String) vaiTro.getSelectedItem());
        x.setTrangThai(hoatDong.isSelected());
        return x;
    }

    private boolean laChinhMinh() {
        return PhienDangNhap.taiKhoan != null
                && dangChon.getTenDangNhap().equalsIgnoreCase(PhienDangNhap.taiKhoan.getTenDangNhap());
    }

    protected void themMoi() throws Exception {
        dl.them(doc(DinhDang.batBuoc(ten.getText(), "tên đăng nhập"), true));
    }

    protected void capNhat() throws Exception {
        TaiKhoan x = doc(dangChon.getTenDangNhap(), false);
        if (laChinhMinh()) {
            if (!x.isTrangThai() || !"Admin".equals(x.getVaiTro())) {
                throw new IllegalArgumentException("Không thể tự khóa hoặc hạ quyền tài khoản đang dùng");
            }
            if (x.getMaNV() != dangChon.getMaNV()) {
                throw new IllegalArgumentException("Không thể đổi nhân viên gắn với tài khoản đang đăng nhập");
            }
        }
        dl.sua(x);
    }

    protected void xoa() throws Exception {
        if (laChinhMinh()) {
            throw new IllegalArgumentException("Không thể xóa tài khoản đang dùng");
        }
        dl.xoa(dangChon.getTenDangNhap());
    }
}
