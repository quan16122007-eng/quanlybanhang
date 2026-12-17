package giaodien.hethong;

import dulieu.TaiKhoanDuLieu;
import giaodien.chung.GiaoDien;
import java.awt.*;
import javax.swing.*;
import thucthe.TaiKhoan;
import tienich.DinhDang;
import tienich.PhienDangNhap;

public class DangNhapKhung extends JFrame {
    private final JTextField ten = new JTextField();
    private final JPasswordField matKhau = new JPasswordField();

    public DangNhapKhung() {
        super("Đăng nhập");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(760, 440);
        setLocationRelativeTo(null);
        setResizable(false);
        setLayout(new GridLayout(1, 2));
        JPanel trai = new JPanel(new GridBagLayout()) {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setPaint(new GradientPaint(0, 0, GiaoDien.CHINH, getWidth(), getHeight(), GiaoDien.TOI));
                g2.fillRect(0, 0, getWidth(), getHeight());
                g2.dispose();
            }
        };
        JLabel logo = new JLabel("<html><center>QUẢN LÝ<br>BÁN HÀNG</center></html>");
        logo.setForeground(Color.WHITE);
        logo.setFont(new Font("Segoe UI", Font.BOLD, 34));
        trai.add(logo);

        JPanel phai = new JPanel(new GridLayout(0, 1, 0, 8));
        phai.setBackground(Color.WHITE);
        phai.setBorder(BorderFactory.createEmptyBorder(60, 50, 60, 50));
        JLabel td = new JLabel("Đăng nhập");
        td.setFont(new Font("Segoe UI", Font.BOLD, 26));
        JButton nut = GiaoDien.nut("Đăng nhập", GiaoDien.CHINH, this::dangNhap);
        phai.add(td);
        phai.add(new JLabel("Tên đăng nhập"));
        phai.add(ten);
        phai.add(new JLabel("Mật khẩu"));
        phai.add(matKhau);
        phai.add(nut);
        add(trai);
        add(phai);
        getRootPane().setDefaultButton(nut);
    }

    private void dangNhap() {
        try {
            String tenDN = DinhDang.batBuoc(ten.getText(), "tên đăng nhập");
            String mk = new String(matKhau.getPassword());
            if (mk.isEmpty()) {
                throw new IllegalArgumentException("Chưa nhập mật khẩu");
            }
            TaiKhoan tk = new TaiKhoanDuLieu().dangNhap(tenDN, mk);
            if (tk == null) {
                throw new IllegalArgumentException("Sai tài khoản, mật khẩu hoặc tài khoản đã bị khóa");
            }
            PhienDangNhap.taiKhoan = tk;
            dispose();
            new ManHinhChinh().setVisible(true);
        } catch (Exception e) {
            GiaoDien.baoLoi(this, e);
        }
    }
}
