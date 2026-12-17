package dulieu;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import ketnoi.KetNoiCSDL;

public class TruyVan {
    public interface ChuyenDoi<T> {
        T doc(ResultSet rs) throws SQLException;
    }

    public static <T> List<T> lay(String sql, ChuyenDoi<T> cd, Object... thamSo) throws SQLException {
        try (Connection c = KetNoiCSDL.layKetNoi(); PreparedStatement p = c.prepareStatement(sql)) {
            gan(p, thamSo);
            try (ResultSet rs = p.executeQuery()) {
                List<T> ds = new ArrayList<>();
                while (rs.next()) {
                    ds.add(cd.doc(rs));
                }
                return ds;
            }
        }
    }

    public static List<Object[]> layBang(String sql, Object... thamSo) throws SQLException {
        return lay(sql, rs -> {
            Object[] dong = new Object[rs.getMetaData().getColumnCount()];
            for (int i = 0; i < dong.length; i++) {
                dong[i] = rs.getObject(i + 1);
            }
            return dong;
        }, thamSo);
    }

    public static int capNhat(String sql, Object... thamSo) throws SQLException {
        try (Connection c = KetNoiCSDL.layKetNoi(); PreparedStatement p = c.prepareStatement(sql)) {
            gan(p, thamSo);
            return p.executeUpdate();
        }
    }

    public static void gan(PreparedStatement p, Object... thamSo) throws SQLException {
        if (thamSo == null) {
            return;
        }
        for (int i = 0; i < thamSo.length; i++) {
            p.setObject(i + 1, thamSo[i]);
        }
    }
}
