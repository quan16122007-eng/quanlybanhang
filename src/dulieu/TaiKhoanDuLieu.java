package dulieu;

import java.sql.SQLException;
import java.util.List;
import thucthe.TaiKhoan;

public class TaiKhoanDuLieu {
    public TaiKhoan dangNhap(String ten, String matKhau) throws SQLException {
        List<TaiKhoan> ds = TruyVan.lay("EXEC sp_DangNhap ?, ?", rs -> {
            TaiKhoan x = new TaiKhoan();
            x.setTenDangNhap(rs.getString("TenDangNhap"));
            x.setVaiTro(rs.getString("VaiTro"));
            x.setMaNV(rs.getInt("MaNV"));
            x.setHoTen(rs.getString("HoTen"));
            x.setChucVu(rs.getString("ChucVu"));
            return x;
        }, ten, matKhau);
        return ds.isEmpty() ? null : ds.get(0);
    }

    public List<TaiKhoan> layTatCa() throws SQLException {
        return TruyVan.lay("SELECT tk.*, nv.HoTen FROM TaiKhoan tk JOIN NhanVien nv ON tk.MaNV = nv.MaNV ORDER BY tk.TenDangNhap", rs -> {
            TaiKhoan x = new TaiKhoan();
            x.setTenDangNhap(rs.getString("TenDangNhap"));
            x.setMatKhau(rs.getString("MatKhau"));
            x.setMaNV(rs.getInt("MaNV"));
            x.setHoTen(rs.getString("HoTen"));
            x.setVaiTro(rs.getString("VaiTro"));
            x.setTrangThai(rs.getBoolean("TrangThai"));
            return x;
        });
    }

    public void them(TaiKhoan x) throws SQLException {
        TruyVan.capNhat("INSERT INTO TaiKhoan(TenDangNhap, MatKhau, MaNV, VaiTro, TrangThai) VALUES(?,?,?,?,?)",
                x.getTenDangNhap(), x.getMatKhau(), x.getMaNV(), x.getVaiTro(), x.isTrangThai());
    }

    public void sua(TaiKhoan x) throws SQLException {
        TruyVan.capNhat("UPDATE TaiKhoan SET MatKhau=?, MaNV=?, VaiTro=?, TrangThai=? WHERE TenDangNhap=?",
                x.getMatKhau(), x.getMaNV(), x.getVaiTro(), x.isTrangThai(), x.getTenDangNhap());
    }

    public void xoa(String ten) throws SQLException {
        TruyVan.capNhat("DELETE FROM TaiKhoan WHERE TenDangNhap=?", ten);
    }

    public boolean doiMatKhau(String ten, String cu, String moi) throws SQLException {
        return TruyVan.capNhat("UPDATE TaiKhoan SET MatKhau=? WHERE TenDangNhap=? AND MatKhau=?", moi, ten, cu) > 0;
    }
}
