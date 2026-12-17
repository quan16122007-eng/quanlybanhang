package giaodien.thongke;

import giaodien.chung.GiaoDien;
import java.awt.*;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import javax.swing.JPanel;
import tienich.DinhDang;

public class BieuDoCot extends JPanel {
    private final Map<String, Long> duLieu = new LinkedHashMap<>();
    private boolean laTien = true;

    public BieuDoCot() {
        setBackground(Color.WHITE);
    }

    public void dat(Map<String, Long> moi) {
        dat(moi, true);
    }

    public void dat(Map<String, Long> moi, boolean laTien) {
        this.laTien = laTien;
        duLieu.clear();
        duLieu.putAll(moi);
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        if (duLieu.isEmpty()) {
            g2.setColor(GiaoDien.XAM);
            g2.drawString("Chưa có dữ liệu", 20, 30);
            return;
        }
        long max = Math.max(1, Collections.max(duLieu.values()));
        int rong = Math.max(1, (getWidth() - 30) / duLieu.size());
        int cao = Math.max(10, getHeight() - 62);
        int buocNhan = Math.max(1, (int) Math.ceil(65.0 / rong));
        FontMetrics fm = g2.getFontMetrics();
        int x = 15;
        int idx = 0;
        for (Map.Entry<String, Long> e : duLieu.entrySet()) {
            int h = (int) (Math.max(0, e.getValue()) * cao / max);
            int bw = Math.max(4, Math.min(60, rong - 8));
            int bx = x + (rong - bw) / 2;
            int by = getHeight() - 30 - h;
            g2.setColor(GiaoDien.CHINH);
            g2.fillRoundRect(bx, by, bw, h, 8, 8);

            g2.setColor(GiaoDien.TOI);
            if (idx % buocNhan == 0) {
                String nhan = e.getKey();
                int nw = fm.stringWidth(nhan);
                g2.drawString(nhan, x + Math.max(2, (rong - nw) / 2), getHeight() - 12);
            }
            if (rong >= 65) {
                String gt = laTien ? DinhDang.tien(e.getValue()) : DinhDang.so(e.getValue());
                int gw = fm.stringWidth(gt);
                g2.drawString(gt, x + Math.max(2, (rong - gw) / 2), Math.max(14, by - 6));
            }
            x += rong;
            idx++;
        }
    }
}
