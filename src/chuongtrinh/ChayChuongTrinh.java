package chuongtrinh;

import giaodien.chung.GiaoDien;
import giaodien.hethong.DangNhapKhung;
import javax.swing.SwingUtilities;

public class ChayChuongTrinh {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            GiaoDien.caiDat();
            new DangNhapKhung().setVisible(true);
        });
    }
}
