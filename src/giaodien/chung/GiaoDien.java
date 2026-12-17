package giaodien.chung;

import java.awt.*;
import java.sql.SQLException;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.plaf.FontUIResource;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;

public class GiaoDien {
    public static final Color CHINH = new Color(37, 99, 235);
    public static final Color XANH = new Color(22, 163, 74);
    public static final Color DO = new Color(220, 38, 38);
    public static final Color CAM = new Color(234, 88, 12);
    public static final Color XAM = new Color(100, 116, 139);
    public static final Color NEN = new Color(241, 245, 249);
    public static final Color TOI = new Color(15, 23, 42);

    public static void caiDat() {
        FontUIResource f = new FontUIResource("Segoe UI", Font.PLAIN, 14);
        for (Object khoa : java.util.Collections.list(UIManager.getDefaults().keys())) {
            if (UIManager.get(khoa) instanceof FontUIResource) {
                UIManager.put(khoa, f);
            }
        }
    }

    public static JButton nut(String chu, Color mau, Runnable viec) {
        JButton b = new JButton(chu) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(getModel().isRollover() ? mau.darker() : mau);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 12, 12);
                g2.dispose();
                super.paintComponent(g);
            }
        };
        b.setForeground(Color.WHITE);
        b.setContentAreaFilled(false);
        b.setOpaque(false);
        b.setBorder(new EmptyBorder(9, 16, 9, 16));
        b.setFocusPainted(false);
        b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        b.addActionListener(e -> viec.run());
        return b;
    }

    public static DefaultTableModel moHinh(String... cot) {
        return new DefaultTableModel(cot, 0) {
            @Override
            public boolean isCellEditable(int d, int c) {
                return false;
            }
        };
    }

    public static JTable bang(DefaultTableModel m) {
        JTable t = new JTable(m);
        t.setRowHeight(32);
        t.setShowVerticalLines(false);
        t.setGridColor(new Color(226, 232, 240));
        t.setSelectionBackground(new Color(219, 234, 254));
        t.setSelectionForeground(TOI);
        t.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        t.getTableHeader().setReorderingAllowed(false);
        DefaultTableCellRenderer r = new DefaultTableCellRenderer();
        r.setBackground(TOI);
        r.setForeground(Color.WHITE);
        r.setBorder(new EmptyBorder(8, 6, 8, 6));
        t.getTableHeader().setDefaultRenderer(r);
        return t;
    }

    public static JScrollPane cuon(Component c) {
        JScrollPane s = new JScrollPane(c);
        s.getViewport().setBackground(Color.WHITE);
        s.setBorder(BorderFactory.createLineBorder(new Color(226, 232, 240)));
        return s;
    }

    public static JPanel hang(Component... ds) {
        JPanel p = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 4));
        p.setOpaque(false);
        for (Component c : ds) {
            p.add(c);
        }
        return p;
    }

    public static void baoLoi(Component cha, Exception e) {
        String m = e == null ? null : e.getMessage();
        if (m == null || m.trim().isEmpty()) {
            m = e == null ? "Đã xảy ra lỗi không xác định." : "Đã xảy ra lỗi: " + e.getClass().getSimpleName();
        }
        if (e instanceof SQLException) {
            SQLException sqlEx = (SQLException) e;
            int ma = sqlEx.getErrorCode();
            String state = sqlEx.getSQLState();
            if (ma == 547) {
                m = "Dữ liệu đang được sử dụng ở bảng khác hoặc vi phạm ràng buộc.\n" + m;
            } else if (ma == 2627 || ma == 2601) {
                m = "Dữ liệu bị trùng (khóa chính hoặc trường duy nhất đã tồn tại).\n" + m;
            } else if ("08S01".equals(state) || "08001".equals(state)) {
                m = "Không thể kết nối tới SQL Server. Vui lòng kiểm tra dịch vụ SQL Server và file cauhinh.properties.\n" + m;
            }
        }
        JOptionPane.showMessageDialog(cha, m, "Lỗi", JOptionPane.ERROR_MESSAGE);
    }

    public static void thongBao(Component cha, String m) {
        JOptionPane.showMessageDialog(cha, m, "Thông báo", JOptionPane.INFORMATION_MESSAGE);
    }

    public static boolean xacNhan(Component cha, String m) {
        return JOptionPane.showConfirmDialog(cha, m, "Xác nhận", JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION;
    }
}
