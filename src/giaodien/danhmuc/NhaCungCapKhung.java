package giaodien.danhmuc;

import dulieu.NhaCungCapDuLieu;
import giaodien.chung.KhungQuanLy;
import java.util.List;
import javax.swing.JTextField;
import thucthe.NhaCungCap;
import tienich.DinhDang;

public class NhaCungCapKhung extends KhungQuanLy<NhaCungCap> {
    private final NhaCungCapDuLieu dl = new NhaCungCapDuLieu();
    private final JTextField tenNCC = them("Tên nhà cung cấp", new JTextField());
    private final JTextField sdt = them("Số điện thoại", new JTextField());
    private final JTextField email = them("Email", new JTextField());
    private final JTextField diaChi = them("Địa chỉ", new JTextField());

    public NhaCungCapKhung() {
        super(true, "Mã NCC", "Tên nhà cung cấp", "Điện thoại", "Email", "Địa chỉ");
    }

    @Override
    protected List<NhaCungCap> layDuLieu(String k) throws Exception {
        return dl.layTatCa();
    }

    @Override
    protected Object[] dong(NhaCungCap x) {
        return new Object[]{x.getMaNCC(), x.getTenNCC(), x.getSoDienThoai(), x.getEmail(), x.getDiaChi()};
    }

    @Override
    protected void doLenBieuMau(NhaCungCap x) {
        tenNCC.setText(x.getTenNCC() == null ? "" : x.getTenNCC());
        sdt.setText(x.getSoDienThoai() == null ? "" : x.getSoDienThoai());
        email.setText(x.getEmail() == null ? "" : x.getEmail());
        diaChi.setText(x.getDiaChi() == null ? "" : x.getDiaChi());
    }

    private NhaCungCap doc(int ma) {
        NhaCungCap x = new NhaCungCap();
        x.setMaNCC(ma);
        x.setTenNCC(DinhDang.batBuoc(tenNCC.getText(), "tên nhà cung cấp"));
        x.setSoDienThoai(DinhDang.kiemTraSDT(sdt.getText()));
        x.setEmail(DinhDang.kiemTraEmail(email.getText()));
        x.setDiaChi(DinhDang.rongThanhNull(diaChi.getText()));
        return x;
    }

    @Override
    protected void themMoi() throws Exception {
        dl.them(doc(0));
    }

    @Override
    protected void capNhat() throws Exception {
        dl.sua(doc(dangChon.getMaNCC()));
    }

    @Override
    protected void xoa() throws Exception {
        dl.xoa(dangChon.getMaNCC());
    }
}
