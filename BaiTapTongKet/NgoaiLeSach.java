package BaiTapTongKet;

public class NgoaiLeSach {
    public static class DuLieuKhongHopLeException extends Exception {
        public DuLieuKhongHopLeException(String message) {
            super(message);
        }
    }

    public static class KhongTimThaySachException extends Exception {
        public KhongTimThaySachException(String message) {
            super(message);
        }
    }
}