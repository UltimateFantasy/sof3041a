package Bai2;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class CauThuServiceTest {
    private CauThuService service;

    @BeforeEach
    public void setUp() {
        service = new CauThuService();
        service.them(new CauThu("CT01", "Duong Chi Viet", 1, 10, "Tien dao"));
    }

    @Test
    public void themHopLe() {
        service.them(new CauThu("CT02", "Duong Chi Viet", 2, 7, "Tien ve"));
        assertEquals(2, service.getAll().size());
    }

    @Test
    public void themBienDuoiSoAo1() {
        service.them(new CauThu("CT02", "Duong Chi Viet", 3, 1, "Thu mon"));
        assertEquals(2, service.getAll().size());
    }

    @Test
    public void themBienTrenSoAo99() {
        service.them(new CauThu("CT02", "Duong Chi Viet", 4, 99, "Hau ve"));
        assertEquals(2, service.getAll().size());
    }

    @Test
    public void themSoAoNhoHon1() {
        CauThu ct = new CauThu("CT02", "Duong Chi Viet", 5, 0, "Hau ve");
        assertThrows(IllegalArgumentException.class, () -> service.them(ct));
    }

    @Test
    public void themSoAoLonHon99() {
        CauThu ct = new CauThu("CT02", "Duong Chi Viet", 67, 100, "Hau ve");
        assertThrows(IllegalArgumentException.class, () -> service.them(ct));
    }

    @Test
    public void themSoAoAm() {
        CauThu ct = new CauThu("CT02", "Duong Chi Viet", 89, -5, "Hau ve");
        assertThrows(IllegalArgumentException.class, () -> service.them(ct));
    }

    @Test
    public void themTrungMaCT() {
        CauThu ct = new CauThu("CT01", "Duong Chi Viet", 111, 9, "Tien dao");
        assertThrows(IllegalArgumentException.class, () -> service.them(ct));
    }

    @Test
    public void themMaCTTrong() {
        CauThu ct = new CauThu("", "Duong Chi Viet", 124124, 9, "Tien dao");
        assertThrows(IllegalArgumentException.class, () -> service.them(ct));
    }
}
