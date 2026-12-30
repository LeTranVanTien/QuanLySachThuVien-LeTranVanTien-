package BaiTapTongKet;

import java.io.IOException;
import java.util.Scanner;

public class MainThuVien {
    private static final String FILE_PATH = "SACH.TXT";

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        DSSach ql = new DSSach();

        try {
            int loi = ql.docFile(FILE_PATH);
            System.out.printf("Da tai %d sach tu %s (bo qua %d dong loi).%n",
                    ql.getDanhSach().size(), FILE_PATH, loi);
        } catch (IOException e) {
            System.out.println("Khong doc duoc file khoi tao: " + e.getMessage());
        }

        while (true) {
            System.out.println("\n================ QUAN LY THU VIEN ================");
            System.out.println("1. Them sach (SGK / STK)");
            System.out.println("2. Sua sach theo ma");
            System.out.println("3. Xoa sach theo ma");
            System.out.println("4. Tim kiem theo ma");
            System.out.println("5. Hien thi tat ca sach");
            System.out.println("6. Thong ke (tong SGK, STK, tat ca, TB don gia STK)");
            System.out.println("7. Xuat sach giao khoa theo NXB");
            System.out.println("8. Ghi ra SACH.TXT");
            System.out.println("9. Doc lai tu SACH.TXT");
            System.out.println("0. Luu va thoat");
            System.out.print("Chon: ");

            String chon = sc.nextLine().trim();
            try {
                switch (chon) {
                    case "1" -> nhapSachMoi(sc, ql);
                    case "2" -> {
                        System.out.print("Ma sach can sua: ");
                        String ma = sc.nextLine();
                        System.out.print("Ten moi: ");
                        String ten = sc.nextLine();
                        System.out.print("Nam XB moi: ");
                        int nam = Integer.parseInt(sc.nextLine().trim());
                        System.out.print("Don gia moi: ");
                        double gia = Double.parseDouble(sc.nextLine().trim());
                        System.out.print("So luong moi: ");
                        int sl = Integer.parseInt(sc.nextLine().trim());
                        System.out.print("NXB moi: ");
                        String nxb = sc.nextLine();
                        ql.suaSach(ma, ten, nam, gia, sl, nxb);
                        System.out.println("Cap nhat thanh cong.");
                    }
                    case "3" -> {
                        System.out.print("Ma sach can xoa: ");
                        ql.xoaTheoMa(sc.nextLine());
                        System.out.println("Xoa thanh cong.");
                    }
                    case "4" -> {
                        System.out.print("Ma sach can tim: ");
                        System.out.println(ql.timTheoMa(sc.nextLine()));
                    }
                    case "5" -> ql.hienThiTatCa();
                    case "6" -> {
                        System.out.printf("Tong tien SGK: %.2f%n", ql.tongTienSGK());
                        System.out.printf("Tong tien STK: %.2f%n", ql.tongTienSTK());
                        System.out.printf("Tong tien tat ca sach: %.2f%n", ql.tongTienTatCa());
                        System.out.printf("Trung binh don gia STK: %.2f%n", ql.trungBinhDonGiaSTK());
                    }
                    case "7" -> {
                        System.out.print("Nhap ten NXB: ");
                        ql.xuatSGKTheoNXB(sc.nextLine().trim());
                    }
                    case "8" -> {
                        ql.ghiFile(FILE_PATH);
                        System.out.println("Da ghi file " + FILE_PATH);
                    }
                    case "9" -> {
                        int loi = ql.docFile(FILE_PATH);
                        System.out.printf("Da doc %d sach (bo qua %d dong loi).%n",
                                ql.getDanhSach().size(), loi);
                    }
                    case "0" -> {
                        ql.ghiFile(FILE_PATH);
                        System.out.println("Da luu " + FILE_PATH + ". Tam biet!");
                        sc.close();
                        return;
                    }
                    default -> System.out.println("Lua chon khong hop le.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Loi dinh dang so: vui long nhap dung so.");
            } catch (NgoaiLeSach.DuLieuKhongHopLeException | NgoaiLeSach.KhongTimThaySachException e) {
                System.out.println("Loi: " + e.getMessage());
            } catch (IOException e) {
                System.out.println("Loi file: " + e.getMessage());
            }
        }
    }

    private static void nhapSachMoi(Scanner sc, DSSach ql)
            throws NgoaiLeSach.DuLieuKhongHopLeException {
        System.out.print("Loai sach (1: SGK, 2: STK): ");
        String loai = sc.nextLine().trim();
        System.out.print("Ma sach: ");
        String ma = sc.nextLine();
        System.out.print("Ten sach: ");
        String ten = sc.nextLine();
        System.out.print("Ngay nhap (dd/MM/yyyy): ");
        String ngay = sc.nextLine();
        System.out.print("Nam xuat ban: ");
        int nam = Integer.parseInt(sc.nextLine().trim());
        System.out.print("Don gia: ");
        double gia = Double.parseDouble(sc.nextLine().trim());
        System.out.print("So luong: ");
        int sl = Integer.parseInt(sc.nextLine().trim());
        System.out.print("Nha xuat ban: ");
        String nxb = sc.nextLine();

        if ("1".equals(loai)) {
            System.out.print("Tinh trang (moi/cu): ");
            String tt = sc.nextLine();
            ql.themSach(new SachGiaoKhoa(ma, ten, ngay, nam, gia, sl, nxb, tt));
        } else if ("2".equals(loai)) {
            System.out.print("Thue: ");
            double thue = Double.parseDouble(sc.nextLine().trim());
            ql.themSach(new SachThamKhao(ma, ten, ngay, nam, gia, sl, nxb, thue));
        } else {
            throw new NgoaiLeSach.DuLieuKhongHopLeException("Loai sach chi nhan 1 hoac 2.");
        }
        System.out.println("Them sach thanh cong.");
    }
}