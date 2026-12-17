package giaodien.banhang;

import dulieu.SanPhamDuLieu;
import giaodien.chung.CanTaiLai;
import giaodien.chung.GiaoDien;
import java.awt.*;
import java.text.ParseException;
import java.util.*;
import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import thucthe.SanPham;
import tienich.DinhDang;

public abstract class KhungLapPhieu extends JPanel implements CanTaiLai {
    protected static class Dong {
        public SanPham sp;
        public int soLuong;
        public long gia;
    }

    protected final Map<Integer, Dong> gio = new LinkedHashMap<>();
    private final DefaultTableModel mSP = GiaoDien.moHinh("Mã", "Sản phẩm", "Giá", "Tồn");
    private final DefaultTableModel mGio = GiaoDien.moHinh("Sản phẩm", "SL", "Đơn giá", "Thành tiền");
    private final JTable tSP = GiaoDien.bang(mSP);
    private final JTable tGio = GiaoDien.bang(mGio);
    private final JTextField oTim = new JTextField(18);
    private final JSpinner oSoLuong = new JSpinner(new SpinnerNumberModel(1, 1, 100000, 1));
    private final JTextField oGia = new JTextField(9);
    private final JLabel lTong = new JLabel();
    protected final JPanel thongTin = new JPanel(new GridLayout(0, 2, 8, 6));
    private List<SanPham> dsSP = new ArrayList<>();
    private final boolean laBanHang;

    protected KhungLapPhieu(boolean laBanHang, String chuNut) {
        this.laBanHang = laBanHang;
        setLayout(new GridLayout(1, 2, 12, 0));
        setBackground(GiaoDien.NEN);
        setBorder(BorderFactory.createEmptyBorder(16, 16, 16, 16));
        JPanel trai = new JPanel(new BorderLayout(0, 8));
        trai.setOpaque(false);
        trai.add(GiaoDien.hang(oTim, GiaoDien.nut("Tìm", GiaoDien.CHINH, this::timSanPham)), BorderLayout.NORTH);
        oTim.addActionListener(e -> timSanPham());
        trai.add(GiaoDien.cuon(tSP), BorderLayout.CENTER);
        JPanel duoi = GiaoDien.hang(new JLabel("Số lượng:"), oSoLuong);
        if (!laBanHang) {
            duoi.add(new JLabel("Giá nhập:"));
            duoi.add(oGia);
            tSP.getSelectionModel().addListSelectionListener(e -> {
                int i = tSP.getSelectedRow();
                if (!e.getValueIsAdjusting() && i >= 0 && i < dsSP.size()) {
                    oGia.setText(String.valueOf(dsSP.get(i).getGiaNhap()));
                }
            });
        }
        duoi.add(GiaoDien.nut("Thêm vào phiếu", GiaoDien.XANH, this::themDong));
        trai.add(duoi, BorderLayout.SOUTH);

        JPanel phai = new JPanel(new BorderLayout(0, 8));
        phai.setOpaque(false);
        thongTin.setOpaque(false);
        phai.add(thongTin, BorderLayout.NORTH);
        phai.add(GiaoDien.cuon(tGio), BorderLayout.CENTER);
        lTong.setFont(new Font("Segoe UI", Font.BOLD, 18));
        lTong.setForeground(GiaoDien.DO);
        JPanel cuoi = new JPanel(new GridLayout(2, 1));
        cuoi.setOpaque(false);
        cuoi.add(lTong);
        cuoi.add(GiaoDien.hang(GiaoDien.nut("Bỏ dòng", GiaoDien.DO, this::boDong),
                GiaoDien.nut(chuNut, GiaoDien.CHINH, this::hoanTat)));
        phai.add(cuoi, BorderLayout.SOUTH);
        add(trai);
        add(phai);
        veGio();
    }

    private void timSanPham() {
        try {
            String tuKhoa = oTim.getText().trim();
            dsSP = new SanPhamDuLieu().tim(tuKhoa);
            dsSP.removeIf(s -> !s.isTrangThai());
            mSP.setRowCount(0);
            for (SanPham s : dsSP) {
                mSP.addRow(new Object[]{s.getMaSP(), s.getTenSP(),
                    DinhDang.tien(laBanHang ? s.getGiaBan() : s.getGiaNhap()), s.getSoLuongTon()});
            }
            if (tuKhoa.isEmpty() && !gio.isEmpty()) {
                dongBoGioTheoKho();
            }
        } catch (Exception e) {
            GiaoDien.baoLoi(this, e);
        }
    }

    private void dongBoGioTheoKho() {
        Map<Integer, SanPham> banDo = new HashMap<>();
        for (SanPham s : dsSP) {
            banDo.put(s.getMaSP(), s);
        }
        Iterator<Map.Entry<Integer, Dong>> it = gio.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<Integer, Dong> e = it.next();
            SanPham moi = banDo.get(e.getKey());
            if (moi == null || (laBanHang && moi.getSoLuongTon() <= 0)) {
                it.remove();
            } else {
                Dong d = e.getValue();
                d.sp = moi;
                if (laBanHang) {
                    d.gia = moi.getGiaBan();
                    if (d.soLuong > moi.getSoLuongTon()) {
                        d.soLuong = moi.getSoLuongTon();
                    }
                }
            }
        }
        veGio();
    }

    private void themDong() {
        try {
            int i = tSP.getSelectedRow();
            if (i < 0 || i >= dsSP.size()) {
                throw new IllegalArgumentException("Hãy chọn sản phẩm");
            }
            try {
                oSoLuong.commitEdit();
            } catch (ParseException ex) {
                throw new IllegalArgumentException("Số lượng phải là số nguyên dương (1 - 100.000)");
            }
            int sl = (Integer) oSoLuong.getValue();
            if (sl <= 0) {
                throw new IllegalArgumentException("Số lượng phải lớn hơn 0");
            }
            SanPham s = dsSP.get(i);
            if (laBanHang && s.getSoLuongTon() <= 0) {
                throw new IllegalArgumentException("Sản phẩm " + s.getTenSP() + " đã hết hàng");
            }
            Dong cu = gio.get(s.getMaSP());
            int tong = sl + (cu == null ? 0 : cu.soLuong);
            if (laBanHang && tong > s.getSoLuongTon()) {
                throw new IllegalArgumentException("Tồn kho chỉ còn " + s.getSoLuongTon());
            }
            Dong d = new Dong();
            d.sp = s;
            d.soLuong = tong;
            d.gia = laBanHang ? s.getGiaBan() : DinhDang.docSo(oGia.getText(), "Giá nhập");
            gio.put(s.getMaSP(), d);
            veGio();
        } catch (Exception e) {
            GiaoDien.baoLoi(this, e);
        }
    }

    private void boDong() {
        int i = tGio.getSelectedRow();
        if (i < 0) {
            GiaoDien.thongBao(this, "Hãy chọn dòng cần bỏ trong phiếu");
            return;
        }
        List<Integer> khoa = new ArrayList<>(gio.keySet());
        if (i < khoa.size()) {
            gio.remove(khoa.get(i));
            veGio();
        }
    }

    protected long tongTien() {
        long t = 0;
        for (Dong d : gio.values()) {
            t += d.gia * d.soLuong;
        }
        return t;
    }

    protected String vanBanTong() {
        return "Tổng tiền: " + DinhDang.tien(tongTien());
    }

    protected void veGio() {
        mGio.setRowCount(0);
        for (Dong d : gio.values()) {
            mGio.addRow(new Object[]{d.sp.getTenSP(), d.soLuong, DinhDang.tien(d.gia), DinhDang.tien(d.gia * d.soLuong)});
        }
        lTong.setText(vanBanTong());
    }

    private void hoanTat() {
        try {
            if (gio.isEmpty()) {
                throw new IllegalArgumentException("Phiếu chưa có sản phẩm");
            }
            String thongBao = luu();
            gio.clear();
            veGio();
            taiLai();
            GiaoDien.thongBao(this, thongBao);
        } catch (Exception e) {
            GiaoDien.baoLoi(this, e);
        }
    }

    @Override
    public void taiLai() {
        timSanPham();
        try {
            napDanhMuc();
        } catch (Exception e) {
            GiaoDien.baoLoi(this, e);
        }
    }

    protected abstract void napDanhMuc() throws Exception;

    protected abstract String luu() throws Exception;
}
