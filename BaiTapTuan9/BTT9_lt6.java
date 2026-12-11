package BaiTapTuan9;

import java.util.ArrayList;
import java.util.Scanner;

public class BTT9_lt6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<SachGiaoKhoa> dsSGK = new ArrayList<>();
        ArrayList<SachThamKhao> dsSTK = new ArrayList<>();
        ArrayList<Sach> dsTatCaSach = new ArrayList<>();

        // 1. Nhap danh sach Sach Giao Khoa
        System.out   .print("Nhap so luong sach giao khoa: ");
        int nSGK = Integer.parseInt(sc.nextLine());
        for (int i = 0; i < nSGK; i++) {
            System.out.println("--- Nhap sach giao khoa thu " + (i + 1) + " ---");
            SachGiaoKhoa sgk = new SachGiaoKhoa();
            sgk.nhap(sc);
            dsSGK.add(sgk);
            dsTatCaSach.add(sgk);
        }

        // 2. Nhap danh sach Sach Tham Khao
        System.out.print("\nNhap so luong sach tham khao: ");
        int nSTK = Integer.parseInt(sc.nextLine());
        for (int i = 0; i < nSTK; i++) {
            System.out.println("--- Nhap sach tham khao thu " + (i + 1) + " ---");
            SachThamKhao stk = new SachThamKhao();
            stk.nhap(sc);
            dsSTK.add(stk);
            dsTatCaSach.add(stk);
        }

        // 3. Xuat danh sach va tinh tong thanh tien tung loai
        System.out.println("\n=== DANH SACH SACH GIAO KHOA ===");
        double tongTienSGK = 0;
        for (SachGiaoKhoa sgk : dsSGK) {
            sgk.xuat();
            tongTienSGK += sgk.tinhThanhTien();
        }

        System.out.println("\n=== DANH SACH SACH THAM KHAO ===");
        double tongTienSTK = 0;
        double tongDonGiaSTK = 0;
        for (SachThamKhao stk : dsSTK) {
            stk.xuat();
            tongTienSTK += stk.tinhThanhTien();
            tongDonGiaSTK += stk.getDonGia();
        }

        System.out.printf("%nTong thanh tien sach giao khoa: %.2f%n", tongTienSGK);
        System.out.printf("Tong thanh tien sach tham khao: %.2f%n", tongTienSTK);

        // Yeu cau 3: Tinh tong tien cua tat ca cac cuon sach trong thu vien
        double tongTienTatCaSach = 0;
        for (IThanhtien sach : dsTatCaSach) {
            tongTienTatCaSach += sach.tinhThanhTien();
        }
        System.out.printf("Tong tien tat ca sach trong thu vien: %.2f%n", tongTienTatCaSach);

        // 4. Tinh trung binh cong don gia sach tham khao
        if (!dsSTK.isEmpty()) {
            double trungBinhDonGiaSTK = tongDonGiaSTK / dsSTK.size();
            System.out.printf("Trung binh cong don gia sach tham khao: %.2f%n", trungBinhDonGiaSTK);
        } else {
            System.out.println("Khong co sach tham khao de tinh trung binh cong don gia.");
        }

        // 5. Xuat sach giao khoa cua nha xuat ban X
        System.out.print("\nNhap ten nha xuat ban X can tim (cho sach giao khoa): ");
        String nxbX = sc.nextLine().trim();
        System.out.println("=== SACH GIAO KHOA CUA NXB " + nxbX + " ===");
        boolean timThay = false;
        for (SachGiaoKhoa sgk : dsSGK) {
            if (sgk.getNhaXuatBan().equalsIgnoreCase(nxbX)) {
                sgk.xuat();
                timThay = true;
            }
        }
        if (!timThay) {
            System.out.println("Khong tim thay sach giao khoa nao cua nha xuat ban " + nxbX);
        }

        sc.close();
    }
}