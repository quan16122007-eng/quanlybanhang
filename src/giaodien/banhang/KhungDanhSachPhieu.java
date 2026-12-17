package giaodien.banhang;

import giaodien.chung.CanTaiLai;
import giaodien.chung.GiaoDien;
import java.awt.BorderLayout;
import java.sql.Date;
import java.util.ArrayList;
import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import tienich.DinhDang;

public abstract class KhungDanhSachPhieu<T> extends JPanel implements CanTaiLai {
    private final DefaultTableModel mPhieu;
    private final DefaultTableModel mChiTiet = GiaoDien.moHinh("Mã SP", "Sản phẩm", "ĐVT", "SL", "Đơn giá", "Thành tiền");
    private final JTable bang;
    private final JTextField tu = new JTextField("01/01/" + java.time.LocalDate.now().getYear(), 9);
    private final JTextField den = new JTextField(DinhDang.ngay(new java.util.Date()), 9);
    protected final JPanel thanhNut;
    private List<T> ds = new ArrayList<>();

    protected KhungDanhSachPhieu(String... cot) {
        setLayout(new BorderLayout(0, 12));
        setBackground(GiaoDien.NEN);
        setBorder(BorderFactory.createEmptyBorder(16, 16, 16, 16));
        mPhieu = GiaoDien.moHinh(cot);
        bang = GiaoDien.bang(mPhieu);
        thanhNut = GiaoDien.hang(new JLabel("Từ ngày:"), tu, new JLabel("Đến ngày:"), den,
                GiaoDien.nut("Lọc", GiaoDien.CHINH, this::taiLai));
        tu.addActionListener(e -> taiLai());
        den.addActionListener(e -> taiLai());
        add(thanhNut, BorderLayout.NORTH);
        JSplitPane chia = new JSplitPane(JSplitPane.VERTICAL_SPLIT, GiaoDien.cuon(bang),
                GiaoDien.cuon(GiaoDien.bang(mChiTiet)));
        chia.setResizeWeight(0.6);
        add(chia, BorderLayout.CENTER);
        bang.getSelectionModel().addListSelectionListener(e -> {
            int i = bang.getSelectedRow();
            if (!e.getValueIsAdjusting() && i >= 0) {
                int dongMoHinh = bang.convertRowIndexToModel(i);
                if (dongMoHinh >= 0 && dongMoHinh < ds.size()) {
                    try {
                        mChiTiet.setRowCount(0);
                        for (Object[] d : chiTiet(ds.get(dongMoHinh))) {
                            Object[] hien = d.clone();
                            hien[4] = DinhDang.tien(hien[4]);
                            hien[5] = DinhDang.tien(hien[5]);
                            mChiTiet.addRow(hien);
                        }
                    } catch (Exception ex) {
                        GiaoDien.baoLoi(this, ex);
                    }
                }
            }
        });
    }

    protected T dangChon() {
        int i = bang.getSelectedRow();
        if (i < 0) {
            throw new IllegalArgumentException("Hãy chọn một phiếu");
        }
        return ds.get(bang.convertRowIndexToModel(i));
    }

    @Override
    public void taiLai() {
        try {
            Date dTu = DinhDang.docNgayBatBuoc(tu.getText(), "từ ngày");
            Date dDen = DinhDang.docNgayBatBuoc(den.getText(), "đến ngày");
            DinhDang.kiemTraKhoangNgay(dTu, dDen);
            ds = loc(dTu, dDen);
            mPhieu.setRowCount(0);
            mChiTiet.setRowCount(0);
            for (T x : ds) {
                mPhieu.addRow(dong(x));
            }
        } catch (Exception e) {
            GiaoDien.baoLoi(this, e);
        }
    }

    protected abstract List<T> loc(Date tu, Date den) throws Exception;

    protected abstract Object[] dong(T x);

    protected abstract List<Object[]> chiTiet(T x) throws Exception;
}
