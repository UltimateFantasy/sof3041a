package Bai2;

import java.util.ArrayList;
import java.util.List;

public class CauThuService {
    private List<CauThu> danhSach = new ArrayList<>();

    public List<CauThu> getAll() {
        return danhSach;
    }

    public boolean tonTaiMa(String maCT) {
        for (CauThu ct : danhSach) {
            if (ct.getMaCT().equals(maCT)) {
                return true;
            }
        }
        return false;
    }

    public void them(CauThu ct) {
        if (ct == null
                || ct.getMaCT() == null || ct.getMaCT().trim().isEmpty()
                || ct.getHoTen() == null || ct.getHoTen().trim().isEmpty()
                || ct.getViTri() == null || ct.getViTri().trim().isEmpty()) {
            throw new IllegalArgumentException("Cac truong khong duoc de trong");
        }
        if (ct.getSoAo() < 1 || ct.getSoAo() > 99) {
            throw new IllegalArgumentException("So ao phai tu 1 den 99");
        }
        if (tonTaiMa(ct.getMaCT())) {
            throw new IllegalArgumentException("Ma cau thu da ton tai");
        }
        danhSach.add(ct);
    }
}
