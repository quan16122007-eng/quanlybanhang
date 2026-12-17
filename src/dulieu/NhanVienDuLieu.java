package dulieu;

import java.sql.SQLException;
import java.util.List;
import thucthe.NhanVien;

public class NhanVienDuLieu {
    public List<NhanVien> layTatCa() throws SQLException {
        return TruyVan.lay("SELECT * FROM NhanVien ORDER BY MaNV", rs -> {
            NhanVien x = new NhanVien();
            x.setMaNV(rs.getInt("MaNV"));
            x.setHoTen(rs.getString("HoTen"));
            x.setGioiTinh(rs.getString("GioiTinh"));
            x.setNgaySinh(rs.getDate("NgaySinh"));
            x.setDiaChi(rs.getString("DiaChi"));
            x.setSoDienThoai(rs.getString("SoDienThoai"));
            x.setEmail(rs.getString("Email"));
            x.setChucVu(rs.getString("ChucVu"));
            x.setLuongCoBan(rs.getLong("LuongCoBan"));
            x.setNgayVaoLam(rs.getDate("NgayVaoLam"));
            x.setTrangThai(rs.getBoolean("TrangThai"));
            return x;
        });
    }

    public void them(NhanVien x) throws SQLException {
        TruyVan.capNhat("INSERT INTO NhanVien(HoTen, GioiTinh, NgaySinh, DiaChi, SoDienThoai, Email, ChucVu, LuongCoBan, NgayVaoLam, TrangThai) VALUES(?,?,?,?,?,?,?,?,?,?)",
                x.getHoTen(), x.getGioiTinh(), x.getNgaySinh(), x.getDiaChi(), x.getSoDienThoai(), x.getEmail(), x.getChucVu(), x.getLuongCoBan(), x.getNgayVaoLam(), x.isTrangThai());
    }

    public void sua(NhanVien x) throws SQLException {
        TruyVan.capNhat("UPDATE NhanVien SET HoTen=?, GioiTinh=?, NgaySinh=?, DiaChi=?, SoDienThoai=?, Email=?, ChucVu=?, LuongCoBan=?, NgayVaoLam=?, TrangThai=? WHERE MaNV=?",
                x.getHoTen(), x.getGioiTinh(), x.getNgaySinh(), x.getDiaChi(), x.getSoDienThoai(), x.getEmail(), x.getChucVu(), x.getLuongCoBan(), x.getNgayVaoLam(), x.isTrangThai(), x.getMaNV());
    }

    public void xoa(int ma) throws SQLException {
        TruyVan.capNhat("DELETE FROM NhanVien WHERE MaNV=?", ma);
    }
}
