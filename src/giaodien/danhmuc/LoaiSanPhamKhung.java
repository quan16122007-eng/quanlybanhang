package giaodien.danhmuc;

import dulieu.LoaiSanPhamDuLieu;
import giaodien.chung.KhungQuanLy;
import java.util.List;
import javax.swing.JTextField;
import thucthe.LoaiSanPham;
import tienich.DinhDang;

public class LoaiSanPhamKhung extends KhungQuanLy<LoaiSanPham> {
    private final LoaiSanPhamDuLieu dl = new LoaiSanPhamDuLieu();
    private final JTextField tenLoai = them("Tên loại sản phẩm", new JTextField());
    private final JTextField moTa = them("Mô tả", new JTextField());

    public LoaiSanPhamKhung() {
        super(true, "Mã loại", "Tên loại sản phẩm", "Mô tả");
    }

    @Override
    protected List<LoaiSanPham> layDuLieu(String k) throws Exception {
        return dl.layTatCa();
    }

    @Override
    protected Object[] dong(LoaiSanPham x) {
        return new Object[]{x.getMaLoai(), x.getTenLoai(), x.getMoTa()};
    }

    @Override
    protected void doLenBieuMau(LoaiSanPham x) {
        tenLoai.setText(x.getTenLoai() == null ? "" : x.getTenLoai());
        moTa.setText(x.getMoTa() == null ? "" : x.getMoTa());
    }

    private LoaiSanPham doc(int ma) {
        LoaiSanPham x = new LoaiSanPham();
        x.setMaLoai(ma);
        x.setTenLoai(DinhDang.batBuoc(tenLoai.getText(), "tên loại sản phẩm"));
        x.setMoTa(DinhDang.rongThanhNull(moTa.getText()));
        return x;
    }

    @Override
    protected void themMoi() throws Exception {
        dl.them(doc(0));
    }

    @Override
    protected void capNhat() throws Exception {
        dl.sua(doc(dangChon.getMaLoai()));
    }

    @Override
    protected void xoa() throws Exception {
        dl.xoa(dangChon.getMaLoai());
    }
}
