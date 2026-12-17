package dulieu;

import java.sql.SQLException;
import java.util.List;
import thucthe.LoaiSanPham;

public class LoaiSanPhamDuLieu {
    public List<LoaiSanPham> layTatCa() throws SQLException {
        return TruyVan.lay("SELECT * FROM LoaiSanPham ORDER BY MaLoai", rs -> {
            LoaiSanPham x = new LoaiSanPham();
            x.setMaLoai(rs.getInt("MaLoai"));
            x.setTenLoai(rs.getString("TenLoai"));
            x.setMoTa(rs.getString("MoTa"));
            return x;
        });
    }

    public void them(LoaiSanPham x) throws SQLException {
        TruyVan.capNhat("INSERT INTO LoaiSanPham(TenLoai, MoTa) VALUES(?,?)", x.getTenLoai(), x.getMoTa());
    }

    public void sua(LoaiSanPham x) throws SQLException {
        TruyVan.capNhat("UPDATE LoaiSanPham SET TenLoai=?, MoTa=? WHERE MaLoai=?", x.getTenLoai(), x.getMoTa(), x.getMaLoai());
    }

    public void xoa(int ma) throws SQLException {
        TruyVan.capNhat("DELETE FROM LoaiSanPham WHERE MaLoai=?", ma);
    }
}
