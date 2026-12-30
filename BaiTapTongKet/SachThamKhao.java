package BaiTapTongKet;

public class SachThamKhao extends Sach {
    private double thue;

    public SachThamKhao() {
    }

    public SachThamKhao(String maSach, String tenSach, String ngayNhap, int namXuatBan,
                         double donGia, int soLuong, String nhaXuatBan, double thue)
            throws NgoaiLeSach.DuLieuKhongHopLeException {
        super(maSach, tenSach, ngayNhap, namXuatBan, donGia, soLuong, nhaXuatBan);
        setThue(thue);
    }

    public double getThue() {
        return thue;
    }

    public void setThue(double thue) throws NgoaiLeSach.DuLieuKhongHopLeException {
        if (thue < 0) {
            throw new NgoaiLeSach.DuLieuKhongHopLeException("Thue khong duoc am.");
        }
        this.thue = thue;
    }

    @Override
    public double tinhThanhTien() {
        return getSoLuong() * getDonGia() + thue;
    }

    @Override
    public String toFileLine() {
        return String.join("|",
                "STK", getMaSach(), getTenSach(), getNgayNhap(),
                String.valueOf(getNamXuatBan()), String.valueOf(getDonGia()),
                String.valueOf(getSoLuong()), getNhaXuatBan(), String.valueOf(thue));
    }

    @Override
    public String toString() {
        return "[STK] " + super.toString()
                + String.format(" | Thue: %.2f | Thanh tien: %.2f", thue, tinhThanhTien());
    }
}