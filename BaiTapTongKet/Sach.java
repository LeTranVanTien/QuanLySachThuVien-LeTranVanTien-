package BaiTapTongKet;

import java.time.LocalDate;

public abstract class Sach implements ITinhTien {
    private String maSach;
    private String tenSach;
    private String ngayNhap; // dd/MM/yyyy
    private int namXuatBan;
    private double donGia;
    private int soLuong;
    private String nhaXuatBan;

    public Sach() {
    }

    public Sach(String maSach, String tenSach, String ngayNhap, int namXuatBan,
                double donGia, int soLuong, String nhaXuatBan)
            throws NgoaiLeSach.DuLieuKhongHopLeException {
        setMaSach(maSach);
        setTenSach(tenSach);
        setNgayNhap(ngayNhap);
        setNamXuatBan(namXuatBan);
        setDonGia(donGia);
        setSoLuong(soLuong);
        setNhaXuatBan(nhaXuatBan);
    }

    public String getMaSach() {
        return maSach;
    }

    public void setMaSach(String maSach) throws NgoaiLeSach.DuLieuKhongHopLeException {
        if (maSach == null || maSach.trim().isEmpty()) {
            throw new NgoaiLeSach.DuLieuKhongHopLeException("Ma sach khong duoc de trong.");
        }
        this.maSach = maSach.trim();
    }

    public String getTenSach() {
        return tenSach;
    }

    public void setTenSach(String tenSach) throws NgoaiLeSach.DuLieuKhongHopLeException {
        if (tenSach == null || tenSach.trim().isEmpty()) {
            throw new NgoaiLeSach.DuLieuKhongHopLeException("Ten sach khong duoc de trong.");
        }
        this.tenSach = tenSach.trim();
    }

    public String getNgayNhap() {
        return ngayNhap;
    }

    public void setNgayNhap(String ngayNhap) {
        this.ngayNhap = ngayNhap == null ? "" : ngayNhap.trim();
    }

    public int getNamXuatBan() {
        return namXuatBan;
    }

    public void setNamXuatBan(int namXuatBan) throws NgoaiLeSach.DuLieuKhongHopLeException {
        int namHienTai = LocalDate.now().getYear();
        if (namXuatBan < 1900 || namXuatBan > namHienTai) {
            throw new NgoaiLeSach.DuLieuKhongHopLeException(
                    "Nam xuat ban phai trong khoang 1900 - " + namHienTai);
        }
        this.namXuatBan = namXuatBan;
    }

    public double getDonGia() {
        return donGia;
    }

    public void setDonGia(double donGia) throws NgoaiLeSach.DuLieuKhongHopLeException {
        if (donGia < 0) {
            throw new NgoaiLeSach.DuLieuKhongHopLeException("Don gia khong duoc am.");
        }
        this.donGia = donGia;
    }

    public int getSoLuong() {
        return soLuong;
    }

    public void setSoLuong(int soLuong) throws NgoaiLeSach.DuLieuKhongHopLeException {
        if (soLuong <= 0) {
            throw new NgoaiLeSach.DuLieuKhongHopLeException("So luong phai lon hon 0.");
        }
        this.soLuong = soLuong;
    }

    public String getNhaXuatBan() {
        return nhaXuatBan;
    }

    public void setNhaXuatBan(String nhaXuatBan) {
        this.nhaXuatBan = nhaXuatBan == null ? "" : nhaXuatBan.trim();
    }

    // Overloading minh hoa
    public double tinhTamTinh() {
        return donGia * soLuong;
    }

    public double tinhTamTinh(double giamGia) {
        return Math.max(0, donGia * soLuong - giamGia);
    }

    public abstract String toFileLine();

    @Override
    public String toString() {
        return String.format("Ma: %s | Ten: %s | Ngay: %s | Nam XB: %d | Gia: %.2f | SL: %d | NXB: %s",
                maSach, tenSach, ngayNhap, namXuatBan, donGia, soLuong, nhaXuatBan);
    }
}