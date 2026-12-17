package giaodien.hethong;

import dulieu.ThongKeDuLieu;
import giaodien.chung.CanTaiLai;
import giaodien.chung.GiaoDien;
import java.awt.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import tienich.DinhDang;
import tienich.PhienDangNhap;

public class TrangChuKhung extends JPanel implements CanTaiLai {
    private final JLabel[] so = new JLabel[4];
    private final DefaultTableModel sapHet = GiaoDien.moHinh("Mã SP", "Tên sản phẩm", "Loại", "ĐVT", "Tồn kho");

    public TrangChuKhung() {
        setLayout(new BorderLayout(0, 16));
        setBackground(GiaoDien.NEN);
        setBorder(BorderFactory.createEmptyBorder(16, 16, 16, 16));
        JPanel the = new JPanel(new GridLayout(1, 4, 16, 0));
        the.setOpaque(false);
        String[] ten = {"Doanh thu hôm nay", "Hóa đơn hôm nay", "Sản phẩm đang bán", "Sản phẩm sắp hết"};
        Color[] mau = {GiaoDien.CHINH, GiaoDien.XANH, GiaoDien.CAM, GiaoDien.DO};
        for (int i = 0; i < 4; i++) {
            JPanel p = new JPanel(new GridLayout(2, 1));
            p.setBackground(mau[i]);
            p.setBorder(BorderFactory.createEmptyBorder(18, 20, 18, 20));
            JLabel l = new JLabel(ten[i]);
            l.setForeground(Color.WHITE);
            so[i] = new JLabel("0");
            so[i].setForeground(Color.WHITE);
            so[i].setFont(new Font("Segoe UI", Font.BOLD, 26));
            p.add(l);
            p.add(so[i]);
            the.add(p);
        }
        JPanel tren = new JPanel(new BorderLayout(0, 12));
        tren.setOpaque(false);
        String hoTen = PhienDangNhap.taiKhoan == null ? "" : PhienDangNhap.taiKhoan.getHoTen();
        JLabel chao = new JLabel("Xin chào, " + hoTen + "!");
        chao.setFont(new Font("Segoe UI", Font.BOLD, 22));
        tren.add(chao, BorderLayout.NORTH);
        tren.add(the, BorderLayout.CENTER);
        add(tren, BorderLayout.NORTH);

        JPanel khuBang = new JPanel(new BorderLayout(0, 8));
        khuBang.setOpaque(false);
        JLabel tdBang = new JLabel("Danh sách sản phẩm sắp hết hàng (tồn kho <= 10)");
        tdBang.setFont(new Font("Segoe UI", Font.BOLD, 16));
        tdBang.setForeground(GiaoDien.TOI);
        khuBang.add(tdBang, BorderLayout.NORTH);
        khuBang.add(GiaoDien.cuon(GiaoDien.bang(sapHet)), BorderLayout.CENTER);
        add(khuBang, BorderLayout.CENTER);
    }

    @Override
    public void taiLai() {
        try {
            ThongKeDuLieu dl = new ThongKeDuLieu();
            Object[] t = dl.tongQuan();
            so[0].setText(DinhDang.tien(t[0]));
            for (int i = 1; i < 4; i++) {
                so[i].setText(String.valueOf(t[i]));
            }
            sapHet.setRowCount(0);
            for (Object[] d : dl.sapHet()) {
                sapHet.addRow(d);
            }
        } catch (Exception e) {
            GiaoDien.baoLoi(this, e);
        }
    }
}
