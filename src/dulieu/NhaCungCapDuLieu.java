package dulieu;

import java.sql.SQLException;
import java.util.List;
import thucthe.NhaCungCap;

public class NhaCungCapDuLieu {
    public List<NhaCungCap> layTatCa() throws SQLException {
        return TruyVan.lay("SELECT * FROM NhaCungCap ORDER BY MaNCC", rs -> {
            NhaCungCap x = new NhaCungCap();
            x.setMaNCC(rs.getInt("MaNCC"));
            x.setTenNCC(rs.getString("TenNCC"));
            x.setDiaChi(rs.getString("DiaChi"));
            x.setSoDienThoai(rs.getString("SoDienThoai"));
            x.setEmail(rs.getString("Email"));
            return x;
        });
    }

    public void them(NhaCungCap x) throws SQLException {
        TruyVan.capNhat("INSERT INTO NhaCungCap(TenNCC, DiaChi, SoDienThoai, Email) VALUES(?,?,?,?)",
                x.getTenNCC(), x.getDiaChi(), x.getSoDienThoai(), x.getEmail());
    }

    public void sua(NhaCungCap x) throws SQLException {
        TruyVan.capNhat("UPDATE NhaCungCap SET TenNCC=?, DiaChi=?, SoDienThoai=?, Email=? WHERE MaNCC=?",
                x.getTenNCC(), x.getDiaChi(), x.getSoDienThoai(), x.getEmail(), x.getMaNCC());
    }

    public void xoa(int ma) throws SQLException {
        TruyVan.capNhat("DELETE FROM NhaCungCap WHERE MaNCC=?", ma);
    }
}
