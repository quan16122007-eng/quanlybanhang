package ketnoi;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class KetNoiCSDL {
    private static final Properties CAU_HINH = new Properties();

    static {
        File tep = new File("cauhinh.properties");
        if (tep.isFile()) {
            try (Reader r = new InputStreamReader(new FileInputStream(tep), StandardCharsets.UTF_8)) {
                CAU_HINH.load(r);
            } catch (IOException e) {
                System.err.println("Không đọc được cauhinh.properties, dùng cấu hình mặc định.");
            }
        } else {
            try (InputStream is = KetNoiCSDL.class.getClassLoader().getResourceAsStream("cauhinh.properties")) {
                if (is != null) {
                    try (Reader r = new InputStreamReader(is, StandardCharsets.UTF_8)) {
                        CAU_HINH.load(r);
                    }
                }
            } catch (IOException e) {
                System.err.println("Không đọc được cauhinh.properties trong classpath, dùng cấu hình mặc định.");
            }
        }
    }

    public static Connection layKetNoi() throws SQLException {
        String url = CAU_HINH.getProperty("url",
                "jdbc:sqlserver://127.0.0.1:1433;databaseName=QuanLyBanHang;encrypt=true;trustServerCertificate=true;").trim();
        String user = CAU_HINH.getProperty("user", "QuanLyBanHang").trim();
        String password = CAU_HINH.getProperty("password", "123456").trim();
        return DriverManager.getConnection(url, user, password);
    }
}
