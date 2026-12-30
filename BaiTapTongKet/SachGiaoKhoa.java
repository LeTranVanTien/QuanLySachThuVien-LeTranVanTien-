package BaiTapTongKet;

public class SachGiaoKhoa extends Sach {
    private String tinhTrang; // "moi" hoac "cu"

    public SachGiaoKhoa() {
    }

    public SachGiaoKhoa(String maSach, String tenSach, String ngayNhap, int namXuatBan,
                        double donGia, int soLuong, String nhaXuatBan, String tinhTrang)
            throws NgoaiLeSach.DuLieuKhongHopLeException {
        super(maSach, tenSach, ngayNhap, namXuatBan, donGia, soLuong, nhaXuatBan);
        setTinhTrang(tinhTrang);
    }

    public String getTinhTrang() {
        return tinhTrang;
    }

    public void setTinhTrang(String tinhTrang) throws NgoaiLeSach.DuLieuKhongHopLeException {
        if (tinhTrang == null ||
                (!tinhTrang.equalsIgnoreCase("cu") && !tinhTrang.equalsIgnoreCase("moi"))) {
            throw new NgoaiLeSach.DuLieuKhongHopLeException("Tinh trang phai la 'moi' hoac 'cu'.");
        }
        this.tinhTrang = tinhTrang.trim().toLowerCase();
    }

    @Override
    public double tinhThanhTien() {
        if ("cu".equalsIgnoreCase(tinhTrang)) {
            return getSoLuong() * getDonGia() * 0.5;
        }
        return getSoLuong() * getDonGia();
    }

    @Override
    public String toFileLine() {
        return String.join("|",
                "SGK", getMaSach(), getTenSach(), getNgayNhap(),
                String.valueOf(getNamXuatBan()), String.valueOf(getDonGia()),
                String.valueOf(getSoLuong()), getNhaXuatBan(), tinhTrang);
    }

    @Override
    public String toString() {
        return "[SGK] " + super.toString()
                + String.format(" | Tinh trang: %s | Thanh tien: %.2f", tinhTrang, tinhThanhTien());
    }
}