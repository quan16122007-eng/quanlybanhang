package giaodien.banhang;

import dulieu.HoaDonDuLieu;
import giaodien.chung.GiaoDien;
import java.sql.Date;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import thucthe.HoaDon;
import tienich.DinhDang;
import tienich.PhienDangNhap;

public class HoaDonKhung extends KhungDanhSachPhieu<HoaDon> {
    private final HoaDonDuLieu dl = new HoaDonDuLieu();

    public HoaDonKhung() {
        super("Mã HĐ", "Ngày lập", "Nhân viên", "Khách hàng", "Tổng tiền", "Giảm giá", "Thanh toán", "Hình thức", "Trạng thái", "Ghi chú");
        thanhNut.add(GiaoDien.nut("Xác nhận thanh toán", GiaoDien.XANH, this::xacNhan));
        thanhNut.add(GiaoDien.nut("Xem phiếu in", GiaoDien.XAM, this::xemPhieu));
        if (PhienDangNhap.laQuanTri()) {
            thanhNut.add(GiaoDien.nut("Xóa (hoàn kho)", GiaoDien.DO, this::xoaPhieu));
        }
    }

    private void xacNhan() {
        try {
            HoaDon h = dangChon();
            if ("Đã thanh toán".equals(h.getTrangThai())) {
                GiaoDien.thongBao(this, "Hóa đơn HD" + h.getMaHD() + " đã được thanh toán trước đó.");
                return;
            }
            if (GiaoDien.xacNhan(this, "Xác nhận đã thanh toán cho hóa đơn HD" + h.getMaHD() + "?")) {
                dl.xacNhanThanhToan(h.getMaHD());
                taiLai();
                GiaoDien.thongBao(this, "Đã xác nhận thanh toán cho hóa đơn HD" + h.getMaHD());
            }
        } catch (Exception e) {
            GiaoDien.baoLoi(this, e);
        }
    }

    private void xoaPhieu() {
        try {
            int ma = dangChon().getMaHD();
            if (GiaoDien.xacNhan(this, "Xóa hóa đơn HD" + ma + "? Hàng sẽ được hoàn lại kho.")) {
                dl.xoa(ma);
                taiLai();
                GiaoDien.thongBao(this, "Đã xóa hóa đơn HD" + ma + " và hoàn kho thành công");
            }
        } catch (Exception e) {
            GiaoDien.baoLoi(this, e);
        }
    }

    private void xemPhieu() {
        try {
            HoaDon h = dangChon();
            StringBuilder s = new StringBuilder("          HÓA ĐƠN BÁN HÀNG\n\n");
            s.append("Số: HD").append(h.getMaHD()).append("\nNgày: ").append(DinhDang.ngayGio(h.getNgayLap()))
                    .append("\nNhân viên: ").append(h.getTenNV()).append("\nKhách hàng: ").append(h.getTenKH())
                    .append("\n----------------------------------------\n");
            for (Object[] d : dl.chiTiet(h.getMaHD())) {
                s.append(d[1]).append("\n   ").append(d[3]).append(" x ").append(DinhDang.tien(d[4]))
                        .append(" = ").append(DinhDang.tien(d[5])).append('\n');
            }
            s.append("----------------------------------------\nTổng tiền: ").append(DinhDang.tien(h.getTongTien()))
                    .append("\nGiảm giá: ").append(DinhDang.tien(h.getGiamGia()))
                    .append("\nThanh toán: ").append(DinhDang.tien(h.getThanhToan()))
                    .append("\nHình thức: ").append(h.getHinhThucThanhToan())
                    .append("\nTrạng thái: ").append(h.getTrangThai());
            JTextArea o = new JTextArea(s.toString(), 22, 36);
            o.setEditable(false);
            if (JOptionPane.showOptionDialog(this, new JScrollPane(o), "Phiếu hóa đơn", JOptionPane.YES_NO_OPTION,
                    JOptionPane.PLAIN_MESSAGE, null, new String[]{"In", "Đóng"}, "Đóng") == 0) {
                o.print();
            }
        } catch (Exception e) {
            GiaoDien.baoLoi(this, e);
        }
    }

    protected List<HoaDon> loc(Date tu, Date den) throws Exception {
        return dl.loc(tu, den);
    }

    protected Object[] dong(HoaDon h) {
        return new Object[]{"HD" + h.getMaHD(), DinhDang.ngayGio(h.getNgayLap()), h.getTenNV(), h.getTenKH(),
            DinhDang.tien(h.getTongTien()), DinhDang.tien(h.getGiamGia()), DinhDang.tien(h.getThanhToan()),
            h.getHinhThucThanhToan(), h.getTrangThai(), h.getGhiChu()};
    }

    protected List<Object[]> chiTiet(HoaDon h) throws Exception {
        return dl.chiTiet(h.getMaHD());
    }
}
