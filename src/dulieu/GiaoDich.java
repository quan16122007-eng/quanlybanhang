package dulieu;

import java.sql.*;
import java.util.List;
import ketnoi.KetNoiCSDL;

public class GiaoDich {
    public static int lapPhieu(String sqlPhieu, Object[] phieu, String sqlChiTiet, List<Object[]> chiTiet) throws SQLException {
        if (chiTiet == null || chiTiet.isEmpty()) {
            throw new IllegalArgumentException("Phiếu phải có ít nhất một dòng chi tiết");
        }
        try (Connection c = KetNoiCSDL.layKetNoi()) {
            c.setAutoCommit(false);
            try {
                int ma;
                try (PreparedStatement p = c.prepareStatement(sqlPhieu, Statement.RETURN_GENERATED_KEYS)) {
                    TruyVan.gan(p, phieu);
                    p.executeUpdate();
                    try (ResultSet rs = p.getGeneratedKeys()) {
                        if (!rs.next()) {
                            throw new SQLException("Không lấy được mã phiếu tự sinh từ CSDL.");
                        }
                        ma = rs.getInt(1);
                    }
                }
                try (PreparedStatement p = c.prepareStatement(sqlChiTiet)) {
                    for (Object[] d : chiTiet) {
                        TruyVan.gan(p, ma, d[0], d[1], d[2]);
                        p.executeUpdate();
                    }
                }
                c.commit();
                return ma;
            } catch (SQLException | RuntimeException e) {
                try {
                    c.rollback();
                } catch (SQLException boQua) {
                    e.addSuppressed(boQua);
                }
                throw e;
            }
        }
    }
}
