package Bai1;

public class TamGiac {

    public String phanLoaiTamGiac(int a, int b, int c) {
        if (a < 1 || a > 1000 || b < 1 || b > 1000 || c < 1 || c > 1000) {
            throw new IllegalArgumentException("Canh phai nam trong khoang 1 - 1000");
        }
        if (a + b <= c || a + c <= b || b + c <= a) {
            return "Khong phai tam giac";
        }
        if (a == b && b == c) {
            return "Deu";
        }
        if (a == b || a == c || b == c) {
            return "Can";
        }
        return "Thuong";
    }
}
