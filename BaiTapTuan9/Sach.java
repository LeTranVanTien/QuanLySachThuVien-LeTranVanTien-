package BaiTapTuan9;

import java.util.Scanner;

public abstract class Sach implements IThanhtien {
    protected String maSach;
    protected String ngayNhap; // Dinh dang: dd/MM/yyyy
    protected double donGia;
    protected int soLuong;
    protected String nhaXuatBan;

    public Sach() {
    }

    public Sach(String maSach, String ngayNhap, double donGia, int soLuong, String nhaXuatBan) {
        this.maSach = maSach;
        this.ngayNhap = ngayNhap;
        this.donGia = donGia;
        this.soLuong = soLuong;
        this.nhaXuatBan = nhaXuatBan;
    }

    public void nhap(Scanner sc) {
        System.out.print("Nhap ma sach: ");
        maSach = sc.nextLine();
        System.out.print("Nhap ngay nhap (ngay/thang/nam): ");
        ngayNhap = sc.nextLine();
        System.out.print("Nhap don gia: ");
        donGia = Double.parseDouble(sc.nextLine());
        System.out.print("Nhap so luong: ");
        soLuong = Integer.parseInt(sc.nextLine());
        System.out.print("Nhap nha xuat ban: ");
        nhaXuatBan = sc.nextLine();
    }

    public void xuat() {
        System.out.printf("Ma: %s | Ngay nhap: %s | Don gia: %.2f | SL: %d | NXB: %s",
                maSach, ngayNhap, donGia, soLuong, nhaXuatBan);
    }

    @Override
    public abstract double tinhThanhTien();

    public double getDonGia() {
        return donGia;
    }

    public String getNhaXuatBan() {
        return nhaXuatBan;
    }
}