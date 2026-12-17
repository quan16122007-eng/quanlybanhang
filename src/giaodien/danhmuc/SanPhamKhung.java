package giaodien.danhmuc;

import dulieu.LoaiSanPhamDuLieu;
import dulieu.NhaCungCapDuLieu;
import dulieu.SanPhamDuLieu;
import giaodien.chung.KhungQuanLy;
import java.util.List;
import javax.swing.*;
import thucthe.LoaiSanPham;
import thucthe.NhaCungCap;
import thucthe.SanPham;
import tienich.DinhDang;

public class SanPhamKhung extends KhungQuanLy<SanPham> {
    private final SanPhamDuLieu dl = new SanPhamDuLieu();
    private final JTextField tenSP = them("Tên sản phẩm", new JTextField());
    private final JComboBox<LoaiSanPham> loai = them("Loại sản phẩm", new JComboBox<>());
    private final JComboBox<NhaCungCap> ncc = them("Nhà cung cấp", new JComboBox<>());
    private final JTextField donViTinh = them("Đơn vị tính", new JTextField("Cái"));
    private final JTextField giaNhap = them("Giá nhập (đ)", new JTextField("0"));
    private final JTextField giaBan = them("Giá bán (đ)", new JTextField("0"));
    private final JTextField moTa = them("Mô tả", new JTextField());
    private final JTextField hinhAnh = them("Hình ảnh (đường dẫn)", new JTextField());
    private final JCheckBox trangThai = them("Trạng thái", new JCheckBox("Đang kinh doanh", true));

    public SanPhamKhung(boolean choSua) {
        super(choSua, "Mã SP", "Tên sản phẩm", "Loại", "Nhà cung cấp", "ĐVT", "Giá nhập", "Giá bán", "Tồn kho", "Trạng thái");
    }

    @Override
    protected boolean tuTimKiem() {
        return true;
    }

    @Override
    protected void napDanhMuc() throws Exception {
        loai.removeAllItems();
        for (LoaiSanPham x : new LoaiSanPhamDuLieu().layTatCa()) {
            loai.addItem(x);
        }
        ncc.removeAllItems();
        NhaCungCap khongChon = new NhaCungCap();
        khongChon.setMaNCC(0);
        khongChon.setTenNCC("-- Không chọn --");
        ncc.addItem(khongChon);
        for (NhaCungCap x : new NhaCungCapDuLieu().layTatCa()) {
            ncc.addItem(x);
        }
    }

    @Override
    protected List<SanPham> layDuLieu(String tuKhoa) throws Exception {
        return dl.tim(tuKhoa);
    }

    @Override
    protected Object[] dong(SanPham x) {
        return new Object[]{x.getMaSP(), x.getTenSP(), x.getTenLoai(), x.getTenNCC(), x.getDonViTinh(),
            DinhDang.tien(x.getGiaNhap()), DinhDang.tien(x.getGiaBan()), x.getSoLuongTon(),
            x.isTrangThai() ? "Đang bán" : "Ngừng bán"};
    }

    @Override
    protected void doLenBieuMau(SanPham x) {
        tenSP.setText(x.getTenSP() == null ? "" : x.getTenSP());
        for (int i = 0; i < loai.getItemCount(); i++) {
            if (loai.getItemAt(i).getMaLoai() == x.getMaLoai()) {
                loai.setSelectedIndex(i);
                break;
            }
        }
        ncc.setSelectedIndex(0);
        if (x.getMaNCC() != null) {
            for (int i = 1; i < ncc.getItemCount(); i++) {
                if (ncc.getItemAt(i).getMaNCC() == x.getMaNCC()) {
                    ncc.setSelectedIndex(i);
                    break;
                }
            }
        }
        donViTinh.setText(x.getDonViTinh() == null ? "Cái" : x.getDonViTinh());
        giaNhap.setText(String.valueOf(x.getGiaNhap()));
        giaBan.setText(String.valueOf(x.getGiaBan()));
        moTa.setText(x.getMoTa() == null ? "" : x.getMoTa());
        hinhAnh.setText(x.getHinhAnh() == null ? "" : x.getHinhAnh());
        trangThai.setSelected(x.isTrangThai());
    }

    @Override
    protected void datLai() {
        super.datLai();
        donViTinh.setText("Cái");
        giaNhap.setText("0");
        giaBan.setText("0");
    }

    private SanPham doc(int ma) {
        LoaiSanPham chonLoai = (LoaiSanPham) loai.getSelectedItem();
        if (chonLoai == null) {
            throw new IllegalArgumentException("Chưa có loại sản phẩm, hãy thêm loại sản phẩm trước");
        }
        SanPham x = new SanPham();
        x.setMaSP(ma);
        x.setTenSP(DinhDang.batBuoc(tenSP.getText(), "tên sản phẩm"));
        x.setMaLoai(chonLoai.getMaLoai());
        NhaCungCap chonNCC = (NhaCungCap) ncc.getSelectedItem();
        x.setMaNCC((chonNCC == null || chonNCC.getMaNCC() == 0) ? null : chonNCC.getMaNCC());
        x.setDonViTinh(DinhDang.batBuoc(donViTinh.getText(), "đơn vị tính"));
        x.setGiaNhap(DinhDang.docSo(giaNhap.getText(), "Giá nhập"));
        x.setGiaBan(DinhDang.docSo(giaBan.getText(), "Giá bán"));
        x.setMoTa(DinhDang.rongThanhNull(moTa.getText()));
        x.setHinhAnh(DinhDang.rongThanhNull(hinhAnh.getText()));
        x.setTrangThai(trangThai.isSelected());
        return x;
    }

    @Override
    protected void themMoi() throws Exception {
        dl.them(doc(0));
    }

    @Override
    protected void capNhat() throws Exception {
        dl.sua(doc(dangChon.getMaSP()));
    }

    @Override
    protected void xoa() throws Exception {
        dl.xoa(dangChon.getMaSP());
    }
}
