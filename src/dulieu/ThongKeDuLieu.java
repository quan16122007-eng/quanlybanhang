package dulieu;

import java.sql.Date;
import java.sql.SQLException;
import java.util.List;

public class ThongKeDuLieu {
    public List<Object[]> theoNgay(Date tu, Date den) throws SQLException {
        return TruyVan.layBang("EXEC sp_DoanhThuTheoNgay ?, ?", tu, den);
    }

    public List<Object[]> theoThang(int nam) throws SQLException {
        return TruyVan.layBang("EXEC sp_DoanhThuTheoThang ?", nam);
    }

    public List<Object[]> loiNhuan(int nam) throws SQLException {
        return TruyVan.layBang("EXEC sp_LoiNhuanTheoThang ?", nam);
    }

    public List<Object[]> banChay(int top, Date tu, Date den) throws SQLException {
        return TruyVan.layBang("EXEC sp_TopSanPhamBanChay ?, ?, ?", top, tu, den);
    }

    public List<Object[]> sapHet() throws SQLException {
        return TruyVan.layBang("SELECT * FROM vw_SanPhamSapHet ORDER BY SoLuongTon");
    }

    public Object[] tongQuan() throws SQLException {
        List<Object[]> ds = TruyVan.layBang("SELECT "
                + "(SELECT ISNULL(SUM(ThanhToan),0) FROM HoaDon WHERE TrangThai=N'Đã thanh toán' AND CAST(NgayLap AS DATE)=CAST(GETDATE() AS DATE)), "
                + "(SELECT COUNT(*) FROM HoaDon WHERE CAST(NgayLap AS DATE)=CAST(GETDATE() AS DATE)), "
                + "(SELECT COUNT(*) FROM SanPham WHERE TrangThai=1), "
                + "(SELECT COUNT(*) FROM vw_SanPhamSapHet)");
        return ds.isEmpty() ? new Object[]{0L, 0, 0, 0} : ds.get(0);
    }
}
