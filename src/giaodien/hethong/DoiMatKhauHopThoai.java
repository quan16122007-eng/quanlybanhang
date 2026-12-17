package giaodien.hethong;

import dulieu.TaiKhoanDuLieu;
import giaodien.chung.GiaoDien;
import java.awt.Component;
import javax.swing.*;
import tienich.PhienDangNhap;

public class DoiMatKhauHopThoai {
    public static void mo(Component cha) {
        if (PhienDangNhap.taiKhoan == null) {
            GiaoDien.baoLoi(cha, new IllegalStateException("Phiên đăng nhập không hợp lệ"));
            return;
        }
        JPasswordField cu = new JPasswordField(), moi = new JPasswordField(), lai = new JPasswordField();
        Object[] o = {"Mật khẩu cũ", cu, "Mật khẩu mới (tối thiểu 6 ký tự, không khoảng trắng)", moi, "Nhập lại mật khẩu mới", lai};
        if (JOptionPane.showConfirmDialog(cha, o, "Đổi mật khẩu", JOptionPane.OK_CANCEL_OPTION) != JOptionPane.OK_OPTION) {
            return;
        }
        try {
            String mkCu = new String(cu.getPassword());
            String mkMoi = new String(moi.getPassword());
            String mkLai = new String(lai.getPassword());
            if (mkCu.isEmpty()) {
                throw new IllegalArgumentException("Chưa nhập mật khẩu cũ");
            }
            if (mkMoi.trim().length() < 6 || mkMoi.contains(" ")) {
                throw new IllegalArgumentException("Mật khẩu mới phải từ 6 ký tự trở lên và không chứa khoảng trắng");
            }
            if (!mkMoi.equals(mkLai)) {
                throw new IllegalArgumentException("Mật khẩu nhập lại không khớp");
            }
            if (mkMoi.equals(mkCu)) {
                throw new IllegalArgumentException("Mật khẩu mới phải khác mật khẩu cũ");
            }
            if (!new TaiKhoanDuLieu().doiMatKhau(PhienDangNhap.taiKhoan.getTenDangNhap(), mkCu, mkMoi)) {
                throw new IllegalArgumentException("Mật khẩu cũ không đúng");
            }
            GiaoDien.thongBao(cha, "Đổi mật khẩu thành công");
        } catch (Exception e) {
            GiaoDien.baoLoi(cha, e);
        }
    }
}
