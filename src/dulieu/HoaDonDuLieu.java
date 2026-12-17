package dulieu;

import java.sql.Date;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import thucthe.ChiTietHoaDon;
import thucthe.HoaDon;

public class HoaDonDuLieu {
    public int lapHoaDon(HoaDon h, List<ChiTietHoaDon> ds) throws SQLException {
        List<Object[]> ct = new ArrayList<>();
        for (ChiTietHoaDon x : ds) {
            ct.add(new Object[]{x.getMaSP(), x.getSoLuong(), x.getDonGia()});
        }
        return GiaoDich.lapPhieu("INSERT INTO HoaDon(MaNV, MaKH, GiamGia, HinhThucThanhToan, TrangThai, GhiChu) VALUES(?,?,?,?,?,?)",
                new Object[]{h.getMaNV(), h.getMaKH(), h.getGiamGia(), h.getHinhThucThanhToan(), h.getTrangThai(), h.getGhiChu()},
                "INSERT INTO ChiTietHoaDon(MaHD, MaSP, SoLuong, DonGia) VALUES(?,?,?,?)", ct);
    }

    public List<HoaDon> loc(Date tu, Date den) throws SQLException {
        return TruyVan.lay("SELECT * FROM vw_HoaDon WHERE CAST(NgayLap AS DATE) BETWEEN ? AND ? ORDER BY MaHD DESC", rs -> {
            HoaDon x = new HoaDon();
            x.setMaHD(rs.getInt("MaHD"));
            x.setNgayLap(rs.getTimestamp("NgayLap"));
            x.setMaNV(rs.getInt("MaNV"));
            x.setTenNV(rs.getString("TenNV"));
            x.setMaKH(rs.getInt("MaKH"));
            x.setTenKH(rs.getString("TenKH"));
            x.setTongTien(rs.getLong("TongTien"));
            x.setGiamGia(rs.getLong("GiamGia"));
            x.setThanhToan(rs.getLong("ThanhToan"));
            x.setHinhThucThanhToan(rs.getString("HinhThucThanhToan"));
            x.setTrangThai(rs.getString("TrangThai"));
            x.setGhiChu(rs.getString("GhiChu"));
            return x;
        }, tu, den);
    }

    public List<Object[]> chiTiet(int ma) throws SQLException {
        return TruyVan.layBang("SELECT MaSP, TenSP, DonViTinh, SoLuong, DonGia, ThanhTien FROM vw_ChiTietHoaDon WHERE MaHD=?", ma);
    }

    public void xacNhanThanhToan(int ma) throws SQLException {
        TruyVan.capNhat("UPDATE HoaDon SET TrangThai = N'Đã thanh toán' WHERE MaHD=?", ma);
    }

    public void xoa(int ma) throws SQLException {
        TruyVan.capNhat("DELETE FROM HoaDon WHERE MaHD=?", ma);
    }
}
