package dulieu;

import java.sql.SQLException;
import java.util.List;
import thucthe.KhachHang;

public class KhachHangDuLieu {
    public List<KhachHang> layTatCa() throws SQLException {
        return TruyVan.lay("SELECT * FROM KhachHang ORDER BY MaKH", rs -> {
            KhachHang x = new KhachHang();
            x.setMaKH(rs.getInt("MaKH"));
            x.setHoTen(rs.getString("HoTen"));
            x.setGioiTinh(rs.getString("GioiTinh"));
            x.setNgaySinh(rs.getDate("NgaySinh"));
            x.setDiaChi(rs.getString("DiaChi"));
            x.setSoDienThoai(rs.getString("SoDienThoai"));
            x.setEmail(rs.getString("Email"));
            x.setNgayDangKy(rs.getDate("NgayDangKy"));
            return x;
        });
    }

    public void them(KhachHang x) throws SQLException {
        TruyVan.capNhat("INSERT INTO KhachHang(HoTen, GioiTinh, NgaySinh, DiaChi, SoDienThoai, Email) VALUES(?,?,?,?,?,?)",
                x.getHoTen(), x.getGioiTinh(), x.getNgaySinh(), x.getDiaChi(), x.getSoDienThoai(), x.getEmail());
    }

    public void sua(KhachHang x) throws SQLException {
        TruyVan.capNhat("UPDATE KhachHang SET HoTen=?, GioiTinh=?, NgaySinh=?, DiaChi=?, SoDienThoai=?, Email=? WHERE MaKH=?",
                x.getHoTen(), x.getGioiTinh(), x.getNgaySinh(), x.getDiaChi(), x.getSoDienThoai(), x.getEmail(), x.getMaKH());
    }

    public void xoa(int ma) throws SQLException {
        TruyVan.capNhat("DELETE FROM KhachHang WHERE MaKH=?", ma);
    }
}
