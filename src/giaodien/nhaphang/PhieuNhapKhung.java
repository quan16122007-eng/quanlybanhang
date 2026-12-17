package giaodien.nhaphang;

import dulieu.PhieuNhapDuLieu;
import giaodien.banhang.KhungDanhSachPhieu;
import giaodien.chung.GiaoDien;
import java.sql.Date;
import java.util.List;
import thucthe.PhieuNhap;
import tienich.DinhDang;
import tienich.PhienDangNhap;

public class PhieuNhapKhung extends KhungDanhSachPhieu<PhieuNhap> {
    private final PhieuNhapDuLieu dl = new PhieuNhapDuLieu();

    public PhieuNhapKhung() {
        super("Mã PN", "Ngày nhập", "Nhà cung cấp", "Nhân viên", "Tổng tiền", "Ghi chú");
        if (PhienDangNhap.laQuanTri()) {
            thanhNut.add(GiaoDien.nut("Xóa phiếu", GiaoDien.DO, this::xoaPhieu));
        }
    }

    private void xoaPhieu() {
        try {
            int ma = dangChon().getMaPN();
            if (GiaoDien.xacNhan(this, "Xóa phiếu nhập PN" + ma + "? Tồn kho sẽ bị trừ lại.")) {
                dl.xoa(ma);
                taiLai();
                GiaoDien.thongBao(this, "Đã xóa phiếu nhập PN" + ma + " và cập nhật tồn kho thành công");
            }
        } catch (Exception e) {
            GiaoDien.baoLoi(this, e);
        }
    }

    protected List<PhieuNhap> loc(Date tu, Date den) throws Exception {
        return dl.loc(tu, den);
    }

    protected Object[] dong(PhieuNhap p) {
        return new Object[]{"PN" + p.getMaPN(), DinhDang.ngayGio(p.getNgayNhap()), p.getTenNCC(), p.getTenNV(),
            DinhDang.tien(p.getTongTien()), p.getGhiChu()};
    }

    protected List<Object[]> chiTiet(PhieuNhap p) throws Exception {
        return dl.chiTiet(p.getMaPN());
    }
}
