package Bai2;

public class CauThu {
    private String maCT;
    private String hoTen;
    private int tuoi;
    private int soAo;
    private String viTri;

    public CauThu() {
    }

    public CauThu(String maCT, String hoTen, int tuoi, int soAo, String viTri) {
        this.maCT = maCT;
        this.hoTen = hoTen;
        this.tuoi = tuoi;
        this.soAo = soAo;
        this.viTri = viTri;
    }

    public String getMaCT() {
        return maCT;
    }

    public void setMaCT(String maCT) {
        this.maCT = maCT;
    }

    public String getHoTen() {
        return hoTen;
    }

    public void setHoTen(String hoTen) {
        this.hoTen = hoTen;
    }

    public int getTuoi() {
        return tuoi;
    }

    public void setTuoi(int tuoi) {
        this.tuoi = tuoi;
    }

    public int getSoAo() {
        return soAo;
    }

    public void setSoAo(int soAo) {
        this.soAo = soAo;
    }

    public String getViTri() {
        return viTri;
    }

    public void setViTri(String viTri) {
        this.viTri = viTri;
    }
}
