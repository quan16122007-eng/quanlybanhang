package dulieu;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import thucthe.SanPham;

public class SanPhamDuLieu {
    private SanPham doc(ResultSet rs) throws SQLException {
        SanPham x = new SanPham();
        x.setMaSP(rs.getInt("MaSP"));
        x.setTenSP(rs.getString("TenSP"));
        x.setMaLoai(rs.getInt("MaLoai"));
        x.setTenLoai(rs.getString("TenLoai"));
        int ncc = rs.getInt("MaNCC");
        x.setMaNCC(rs.wasNull() ? null : ncc);
        x.setTenNCC(rs.getString("TenNCC"));
        x.setDonViTinh(rs.getString("DonViTinh"));
        x.setGiaNhap(rs.getLong("GiaNhap"));
        x.setGiaBan(rs.getLong("GiaBan"));
        x.setSoLuongTon(rs.getInt("SoLuongTon"));
        x.setMoTa(rs.getString("MoTa"));
        x.setHinhAnh(rs.getString("HinhAnh"));
        x.setTrangThai(rs.getBoolean("TrangThai"));
        return x;
    }

    public List<SanPham> tim(String tuKhoa) throws SQLException {
        if (tuKhoa == null || tuKhoa.trim().isEmpty()) {
            return TruyVan.lay("SELECT * FROM vw_SanPham ORDER BY MaSP", this::doc);
        }
        return TruyVan.lay("EXEC sp_TimSanPham ?", this::doc, tuKhoa.trim());
    }

    public void them(SanPham x) throws SQLException {
        TruyVan.capNhat("INSERT INTO SanPham(TenSP, MaLoai, MaNCC, DonViTinh, GiaNhap, GiaBan, MoTa, HinhAnh, TrangThai) VALUES(?,?,?,?,?,?,?,?,?)",
                x.getTenSP(), x.getMaLoai(), x.getMaNCC(), x.getDonViTinh(), x.getGiaNhap(), x.getGiaBan(), x.getMoTa(), x.getHinhAnh(), x.isTrangThai());
    }

    public void sua(SanPham x) throws SQLException {
        TruyVan.capNhat("UPDATE SanPham SET TenSP=?, MaLoai=?, MaNCC=?, DonViTinh=?, GiaNhap=?, GiaBan=?, MoTa=?, HinhAnh=?, TrangThai=? WHERE MaSP=?",
                x.getTenSP(), x.getMaLoai(), x.getMaNCC(), x.getDonViTinh(), x.getGiaNhap(), x.getGiaBan(), x.getMoTa(), x.getHinhAnh(), x.isTrangThai(), x.getMaSP());
    }

    public void xoa(int ma) throws SQLException {
        TruyVan.capNhat("DELETE FROM SanPham WHERE MaSP=?", ma);
    }
}
