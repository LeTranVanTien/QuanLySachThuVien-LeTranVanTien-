package BaiTapTongKet;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class DSSach {
    private final ArrayList<Sach> danhSach = new ArrayList<>();

    public ArrayList<Sach> getDanhSach() {
        return danhSach;
    }

    public void themSach(Sach sach) throws NgoaiLeSach.DuLieuKhongHopLeException {
        for (Sach s : danhSach) {
            if (s.getMaSach().equalsIgnoreCase(sach.getMaSach())) {
                throw new NgoaiLeSach.DuLieuKhongHopLeException("Trung ma sach: " + sach.getMaSach());
            }
        }
        danhSach.add(sach);
    }

    public Sach timTheoMa(String maSach) throws NgoaiLeSach.KhongTimThaySachException {
        for (Sach s : danhSach) {
            if (s.getMaSach().equalsIgnoreCase(maSach)) {
                return s;
            }
        }
        throw new NgoaiLeSach.KhongTimThaySachException("Khong tim thay sach co ma: " + maSach);
    }

    public void suaSach(String maSach, String tenMoi, int namMoi, double giaMoi, int slMoi, String nxbMoi)
            throws NgoaiLeSach.KhongTimThaySachException, NgoaiLeSach.DuLieuKhongHopLeException {
        Sach s = timTheoMa(maSach);
        s.setTenSach(tenMoi);
        s.setNamXuatBan(namMoi);
        s.setDonGia(giaMoi);
        s.setSoLuong(slMoi);
        s.setNhaXuatBan(nxbMoi);
    }

    public void xoaTheoMa(String maSach) throws NgoaiLeSach.KhongTimThaySachException {
        Sach s = timTheoMa(maSach);
        danhSach.remove(s);
    }

    public void hienThiTatCa() {
        if (danhSach.isEmpty()) {
            System.out.println("Danh sach rong.");
            return;
        }
        for (Sach s : danhSach) {
            System.out.println(s); // Da hinh
        }
    }

    public void xuatSGKTheoNXB(String nxb) {
        boolean timThay = false;
        for (Sach s : danhSach) {
            if (s instanceof SachGiaoKhoa && s.getNhaXuatBan().equalsIgnoreCase(nxb)) {
                System.out.println(s);
                timThay = true;
            }
        }
        if (!timThay) {
            System.out.println("Khong co sach giao khoa nao cua NXB: " + nxb);
        }
    }

    public double tongTienSGK() {
        double tong = 0;
        for (Sach s : danhSach) {
            if (s instanceof SachGiaoKhoa) {
                tong += s.tinhThanhTien();
            }
        }
        return tong;
    }

    public double tongTienSTK() {
        double tong = 0;
        for (Sach s : danhSach) {
            if (s instanceof SachThamKhao) {
                tong += s.tinhThanhTien();
            }
        }
        return tong;
    }

    public double tongTienTatCa() {
        double tong = 0;
        for (Sach s : danhSach) {
            tong += s.tinhThanhTien();
        }
        return tong;
    }

    public double trungBinhDonGiaSTK() {
        double tong = 0;
        int dem = 0;
        for (Sach s : danhSach) {
            if (s instanceof SachThamKhao) {
                tong += s.getDonGia();
                dem++;
            }
        }
        return dem == 0 ? 0 : tong / dem;
    }

    public void ghiFile(String path) throws IOException {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(path))) {
            for (Sach s : danhSach) {
                bw.write(s.toFileLine());
                bw.newLine();
            }
        }
    }

    public int docFile(String path) throws IOException {
        File file = new File(path);
        if (!file.exists()) {
            return 0;
        }
        danhSach.clear();
        int dongLoi = 0;
        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (line.trim().isEmpty()) {
                    continue;
                }
                try {
                    Sach s = parseLine(line);
                    themSach(s);
                } catch (NgoaiLeSach.DuLieuKhongHopLeException | NumberFormatException e) {
                    dongLoi++;
                }
            }
        }
        return dongLoi;
    }

    private Sach parseLine(String line) throws NgoaiLeSach.DuLieuKhongHopLeException {
        String[] p = line.split("\\|");
        if (p.length != 9) {
            throw new NgoaiLeSach.DuLieuKhongHopLeException("Sai dinh dang dong.");
        }
        String loai = p[0].trim();
        String ma = p[1].trim();
        String ten = p[2].trim();
        String ngay = p[3].trim();
        int nam = Integer.parseInt(p[4].trim());
        double gia = Double.parseDouble(p[5].trim());
        int sl = Integer.parseInt(p[6].trim());
        String nxb = p[7].trim();
        String cuoi = p[8].trim();

        if ("SGK".equalsIgnoreCase(loai)) {
            return new SachGiaoKhoa(ma, ten, ngay, nam, gia, sl, nxb, cuoi);
        }
        if ("STK".equalsIgnoreCase(loai)) {
            double thue = Double.parseDouble(cuoi);
            return new SachThamKhao(ma, ten, ngay, nam, gia, sl, nxb, thue);
        }
        throw new NgoaiLeSach.DuLieuKhongHopLeException("Loai sach khong hop le: " + loai);
    }
}