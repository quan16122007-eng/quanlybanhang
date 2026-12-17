package dulieu;

import java.sql.Date;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import thucthe.ChiTietPhieuNhap;
import thucthe.PhieuNhap;

public class PhieuNhapDuLieu {
    public int lapPhieu(PhieuNhap pn, List<ChiTietPhieuNhap> ds) throws SQLException {
        List<Object[]> ct = new ArrayList<>();
        for (ChiTietPhieuNhap x : ds) {
            ct.add(new Object[]{x.getMaSP(), x.getSoLuong(), x.getGiaNhap()});
        }
        return GiaoDich.lapPhieu("INSERT INTO PhieuNhap(MaNCC, MaNV, GhiChu) VALUES(?,?,?)",
                new Object[]{pn.getMaNCC(), pn.getMaNV(), pn.getGhiChu()},
                "INSERT INTO ChiTietPhieuNhap(MaPN, MaSP, SoLuong, GiaNhap) VALUES(?,?,?,?)", ct);
    }

    public List<PhieuNhap> loc(Date tu, Date den) throws SQLException {
        return TruyVan.lay("SELECT * FROM vw_PhieuNhap WHERE CAST(NgayNhap AS DATE) BETWEEN ? AND ? ORDER BY MaPN DESC", rs -> {
            PhieuNhap x = new PhieuNhap();
            x.setMaPN(rs.getInt("MaPN"));
            x.setNgayNhap(rs.getTimestamp("NgayNhap"));
            x.setMaNCC(rs.getInt("MaNCC"));
            x.setTenNCC(rs.getString("TenNCC"));
            x.setMaNV(rs.getInt("MaNV"));
            x.setTenNV(rs.getString("TenNV"));
            x.setTongTien(rs.getLong("TongTien"));
            x.setGhiChu(rs.getString("GhiChu"));
            return x;
        }, tu, den);
    }

    public List<Object[]> chiTiet(int ma) throws SQLException {
        return TruyVan.layBang("SELECT MaSP, TenSP, DonViTinh, SoLuong, GiaNhap, ThanhTien FROM vw_ChiTietPhieuNhap WHERE MaPN=?", ma);
    }

    public void xoa(int ma) throws SQLException {
        TruyVan.capNhat("DELETE FROM PhieuNhap WHERE MaPN=?", ma);
    }
}
