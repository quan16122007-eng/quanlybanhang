package tienich;

import thucthe.TaiKhoan;

public class PhienDangNhap {
    public static TaiKhoan taiKhoan;

    public static boolean laQuanTri() {
        return taiKhoan != null && "Admin".equalsIgnoreCase(taiKhoan.getVaiTro());
    }

    public static boolean duocNhapHang() {
        if (laQuanTri()) {
            return true;
        }
        return taiKhoan != null && taiKhoan.getChucVu() != null
                && "Thủ kho".equalsIgnoreCase(taiKhoan.getChucVu().trim());
    }

    public static void dangXuat() {
        taiKhoan = null;
    }
}
