package giaodien.hethong;

import giaodien.banhang.BanHangKhung;
import giaodien.banhang.HoaDonKhung;
import giaodien.chung.CanTaiLai;
import giaodien.chung.GiaoDien;
import giaodien.danhmuc.*;
import giaodien.nhansu.NhanVienKhung;
import giaodien.nhansu.TaiKhoanKhung;
import giaodien.nhaphang.NhapHangKhung;
import giaodien.nhaphang.PhieuNhapKhung;
import giaodien.thongke.ThongKeKhung;
import java.awt.*;
import javax.swing.*;
import tienich.PhienDangNhap;

public class ManHinhChinh extends JFrame {
    private final CardLayout the = new CardLayout();
    private final JPanel noiDung = new JPanel(the);
    private final JPanel menu = new JPanel();
    private final JLabel tieuDe = new JLabel();

    public ManHinhChinh() {
        super("Quản lý bán hàng");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(1360, 780);
        setMinimumSize(new Dimension(1100, 700));
        setLocationRelativeTo(null);
        menu.setLayout(new BoxLayout(menu, BoxLayout.Y_AXIS));
        menu.setBackground(GiaoDien.TOI);
        menu.setBorder(BorderFactory.createEmptyBorder(16, 12, 16, 12));
        boolean admin = PhienDangNhap.laQuanTri();

        TrangChuKhung trangChu = new TrangChuKhung();
        muc("Trang chủ", trangChu);
        muc("Bán hàng", new BanHangKhung());
        muc("Hóa đơn", new HoaDonKhung());
        muc("Khách hàng", new KhachHangKhung());
        muc("Sản phẩm", new SanPhamKhung(admin));
        if (admin) {
            muc("Loại sản phẩm", new LoaiSanPhamKhung());
            muc("Nhà cung cấp", new NhaCungCapKhung());
        }
        if (PhienDangNhap.duocNhapHang()) {
            muc("Nhập hàng", new NhapHangKhung());
            muc("Phiếu nhập", new PhieuNhapKhung());
        }
        if (admin) {
            muc("Nhân viên", new NhanVienKhung());
            muc("Tài khoản", new TaiKhoanKhung());
            muc("Thống kê", new ThongKeKhung());
        }
        menu.add(Box.createVerticalGlue());
        nutMenu("Đổi mật khẩu", GiaoDien.XAM, () -> DoiMatKhauHopThoai.mo(this));
        nutMenu("Đăng xuất", GiaoDien.DO, () -> {
            if (GiaoDien.xacNhan(this, "Bạn có chắc chắn muốn đăng xuất?")) {
                PhienDangNhap.dangXuat();
                dispose();
                new DangNhapKhung().setVisible(true);
            }
        });

        tieuDe.setFont(new Font("Segoe UI", Font.BOLD, 20));
        JPanel thanhTren = new JPanel(new BorderLayout());
        thanhTren.setBackground(Color.WHITE);
        thanhTren.setBorder(BorderFactory.createEmptyBorder(14, 20, 14, 20));
        thanhTren.add(tieuDe, BorderLayout.WEST);
        if (PhienDangNhap.taiKhoan != null) {
            String vaiTro = PhienDangNhap.laQuanTri() ? "Quản trị" : (PhienDangNhap.taiKhoan.getChucVu() != null ? PhienDangNhap.taiKhoan.getChucVu() : "Nhân viên");
            JLabel nguoiDung = new JLabel(PhienDangNhap.taiKhoan.getHoTen() + " (" + vaiTro + ")");
            nguoiDung.setForeground(GiaoDien.XAM);
            thanhTren.add(nguoiDung, BorderLayout.EAST);
        }

        JPanel phai = new JPanel(new BorderLayout());
        phai.add(thanhTren, BorderLayout.NORTH);
        phai.add(noiDung, BorderLayout.CENTER);
        add(menu, BorderLayout.WEST);
        add(phai, BorderLayout.CENTER);
        mo("Trang chủ", trangChu);
    }

    private <K extends JPanel & CanTaiLai> void muc(String ten, K khung) {
        noiDung.add(khung, ten);
        nutMenu(ten, new Color(30, 41, 59), () -> mo(ten, khung));
    }

    private void nutMenu(String ten, Color mau, Runnable viec) {
        JButton b = GiaoDien.nut(ten, mau, viec);
        b.setMaximumSize(new Dimension(180, 36));
        b.setPreferredSize(new Dimension(180, 36));
        b.setHorizontalAlignment(SwingConstants.LEFT);
        menu.add(b);
        menu.add(Box.createVerticalStrut(4));
    }

    private void mo(String ten, CanTaiLai khung) {
        tieuDe.setText(ten);
        the.show(noiDung, ten);
        khung.taiLai();
    }
}
