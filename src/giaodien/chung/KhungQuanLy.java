package giaodien.chung;

import java.awt.*;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import javax.swing.text.JTextComponent;

public abstract class KhungQuanLy<T> extends JPanel implements CanTaiLai {
    private final DefaultTableModel moHinh;
    private final JTable bang;
    private final JPanel bieuMau = new JPanel(new GridBagLayout());
    private final JTextField oTim = new JTextField(22);
    private List<T> duLieu = new ArrayList<>();
    protected T dangChon;
    private int soDong;

    protected KhungQuanLy(boolean choSua, String... cot) {
        setLayout(new BorderLayout(12, 12));
        setBackground(GiaoDien.NEN);
        setBorder(new EmptyBorder(16, 16, 16, 16));
        String[] tatCa = Arrays.copyOf(cot, cot.length + 1);
        tatCa[cot.length] = "ViTri";
        moHinh = GiaoDien.moHinh(tatCa);
        bang = GiaoDien.bang(moHinh);
        bang.removeColumn(bang.getColumnModel().getColumn(cot.length));
        add(GiaoDien.hang(new JLabel("Tìm kiếm:"), oTim,
                GiaoDien.nut("Tìm", GiaoDien.CHINH, this::taiLai),
                GiaoDien.nut("Làm mới", GiaoDien.XAM, () -> {
                    oTim.setText("");
                    taiLai();
                })), BorderLayout.NORTH);
        oTim.addActionListener(e -> taiLai());
        add(GiaoDien.cuon(bang), BorderLayout.CENTER);
        bang.getSelectionModel().addListSelectionListener(e -> {
            int i = bang.getSelectedRow();
            if (!e.getValueIsAdjusting() && i >= 0) {
                int dongMoHinh = bang.convertRowIndexToModel(i);
                int viTri = (Integer) moHinh.getValueAt(dongMoHinh, cot.length);
                if (viTri >= 0 && viTri < duLieu.size()) {
                    dangChon = duLieu.get(viTri);
                    doLenBieuMau(dangChon);
                }
            }
        });
        if (choSua) {
            JPanel phai = new JPanel(new BorderLayout(0, 10));
            phai.setBackground(Color.WHITE);
            phai.setBorder(new EmptyBorder(14, 14, 14, 14));
            phai.setPreferredSize(new Dimension(340, 0));
            bieuMau.setBackground(Color.WHITE);
            JPanel tren = new JPanel(new BorderLayout());
            tren.setBackground(Color.WHITE);
            tren.add(bieuMau, BorderLayout.NORTH);
            phai.add(GiaoDien.cuon(tren), BorderLayout.CENTER);
            JPanel nut = new JPanel(new GridLayout(2, 2, 8, 8));
            nut.setOpaque(false);
            nut.add(GiaoDien.nut("Thêm", GiaoDien.XANH, () -> thucHien("them")));
            nut.add(GiaoDien.nut("Sửa", GiaoDien.CHINH, () -> thucHien("sua")));
            nut.add(GiaoDien.nut("Xóa", GiaoDien.DO, () -> thucHien("xoa")));
            nut.add(GiaoDien.nut("Nhập lại", GiaoDien.XAM, this::datLai));
            phai.add(nut, BorderLayout.SOUTH);
            add(phai, BorderLayout.EAST);
        }
    }

    protected <C extends JComponent> C them(String nhan, C o) {
        GridBagConstraints g = new GridBagConstraints();
        g.gridx = 0;
        g.gridy = soDong++;
        g.weightx = 1;
        g.fill = GridBagConstraints.HORIZONTAL;
        g.insets = new Insets(6, 2, 2, 6);
        bieuMau.add(new JLabel(nhan), g);
        g.gridy = soDong++;
        g.insets = new Insets(0, 2, 2, 6);
        o.setPreferredSize(new Dimension(270, 32));
        bieuMau.add(o, g);
        return o;
    }

    private void thucHien(String viec) {
        try {
            if (!viec.equals("them") && dangChon == null) {
                throw new IllegalArgumentException("Hãy chọn một dòng trong bảng");
            }
            if (viec.equals("them")) {
                themMoi();
            } else if (viec.equals("sua")) {
                capNhat();
            } else {
                if (!GiaoDien.xacNhan(this, "Bạn chắc chắn muốn xóa?")) {
                    return;
                }
                xoa();
            }
            GiaoDien.thongBao(this, "Thực hiện thành công");
            datLai();
            taiLai();
        } catch (Exception e) {
            GiaoDien.baoLoi(this, e);
        }
    }

    private boolean khopTuKhoa(Object[] d, String khoa) {
        if (khoa.isEmpty()) {
            return true;
        }
        StringBuilder ghep = new StringBuilder();
        for (Object o : d) {
            if (o != null) {
                ghep.append(o.toString().toLowerCase()).append(' ');
            }
        }
        return ghep.toString().contains(khoa);
    }

    @Override
    public void taiLai() {
        try {
            napDanhMuc();
            duLieu = layDuLieu(oTim.getText().trim());
            String khoa = oTim.getText().trim().toLowerCase();
            moHinh.setRowCount(0);
            for (int i = 0; i < duLieu.size(); i++) {
                Object[] d = dong(duLieu.get(i));
                if (tuTimKiem() || khopTuKhoa(d, khoa)) {
                    Object[] coViTri = Arrays.copyOf(d, d.length + 1, Object[].class);
                    coViTri[d.length] = i;
                    moHinh.addRow(coViTri);
                }
            }
            datLai();
        } catch (Exception e) {
            GiaoDien.baoLoi(this, e);
        }
    }

    private void xoaTrangThanhPhan(Component c) {
        if (c instanceof JTextComponent) {
            ((JTextComponent) c).setText("");
            c.setEnabled(true);
        } else if (c instanceof JComboBox) {
            JComboBox<?> cb = (JComboBox<?>) c;
            if (cb.getItemCount() > 0) {
                cb.setSelectedIndex(0);
            } else if (cb.isEditable()) {
                cb.setSelectedItem("");
            }
        } else if (c instanceof JCheckBox) {
            ((JCheckBox) c).setSelected(true);
        } else if (c instanceof JScrollPane) {
            Component view = ((JScrollPane) c).getViewport().getView();
            if (view != null) {
                xoaTrangThanhPhan(view);
            }
        } else if (c instanceof Container) {
            for (Component con : ((Container) c).getComponents()) {
                xoaTrangThanhPhan(con);
            }
        }
    }

    protected void datLai() {
        dangChon = null;
        bang.clearSelection();
        for (Component c : bieuMau.getComponents()) {
            xoaTrangThanhPhan(c);
        }
    }

    protected boolean tuTimKiem() {
        return false;
    }

    protected void napDanhMuc() throws Exception {
    }

    protected abstract List<T> layDuLieu(String tuKhoa) throws Exception;

    protected abstract Object[] dong(T x);

    protected void doLenBieuMau(T x) {
    }

    protected void themMoi() throws Exception {
    }

    protected void capNhat() throws Exception {
    }

    protected void xoa() throws Exception {
    }
}
