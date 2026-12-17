package giaodien.nhaphang;

import dulieu.NhaCungCapDuLieu;
import dulieu.PhieuNhapDuLieu;
import giaodien.banhang.KhungLapPhieu;
import java.util.ArrayList;
import java.util.List;
import javax.swing.*;
import thucthe.ChiTietPhieuNhap;
import thucthe.NhaCungCap;
import thucthe.PhieuNhap;
import tienich.DinhDang;
import tienich.PhienDangNhap;

public class NhapHangKhung extends KhungLapPhieu {
    private final JComboBox<NhaCungCap> ncc = new JComboBox<>();
    private final JTextField ghiChu = new JTextField();

    public NhapHangKhung() {
        super(false, "Lập phiếu nhập");
        thongTin.add(new JLabel("Nhà cung cấp"));
        thongTin.add(ncc);
        thongTin.add(new JLabel("Ghi chú"));
        thongTin.add(ghiChu);
    }

    @Override
    protected void napDanhMuc() throws Exception {
        NhaCungCap cu = (NhaCungCap) ncc.getSelectedItem();
        int maCu = cu == null ? -1 : cu.getMaNCC();
        ncc.removeAllItems();
        int chonLai = -1;
        int idx = 0;
        for (NhaCungCap x : new NhaCungCapDuLieu().layTatCa()) {
            ncc.addItem(x);
            if (x.getMaNCC() == maCu) {
                chonLai = idx;
            }
            idx++;
        }
        if (chonLai >= 0) {
            ncc.setSelectedIndex(chonLai);
        }
    }

    @Override
    protected String luu() throws Exception {
        NhaCungCap chonNCC = (NhaCungCap) ncc.getSelectedItem();
        if (chonNCC == null) {
            throw new IllegalArgumentException("Chưa có nhà cung cấp để lập phiếu nhập");
        }
        PhieuNhap p = new PhieuNhap();
        p.setMaNCC(chonNCC.getMaNCC());
        p.setMaNV(PhienDangNhap.taiKhoan.getMaNV());
        p.setGhiChu(DinhDang.rongThanhNull(ghiChu.getText()));
        List<ChiTietPhieuNhap> ds = new ArrayList<>();
        for (Dong d : gio.values()) {
            ChiTietPhieuNhap ct = new ChiTietPhieuNhap();
            ct.setMaSP(d.sp.getMaSP());
            ct.setSoLuong(d.soLuong);
            ct.setGiaNhap(d.gia);
            ds.add(ct);
        }
        int ma = new PhieuNhapDuLieu().lapPhieu(p, ds);
        ghiChu.setText("");
        return "Đã lập phiếu nhập PN" + ma;
    }
}
