package Bai1;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class TamGiacTest {
    private TamGiac tamGiac;

    @BeforeEach
    public void setUp() {
        tamGiac = new TamGiac();
    }

    @Test
    public void tamGiacDeu_BienDuoi1() {
        assertEquals("Deu", tamGiac.phanLoaiTamGiac(1, 1, 1));
    }

    @Test
    public void tamGiacDeu_BienTren1000() {
        assertEquals("Deu", tamGiac.phanLoaiTamGiac(1000, 1000, 1000));
    }

    @Test
    public void tamGiacCan() {
        assertEquals("Can", tamGiac.phanLoaiTamGiac(5, 5, 8));
    }

    @Test
    public void tamGiacThuong() {
        assertEquals("Thuong", tamGiac.phanLoaiTamGiac(3, 4, 5));
    }

    @Test
    public void khongPhaiTamGiac() {
        assertEquals("Khong phai tam giac", tamGiac.phanLoaiTamGiac(1, 2, 3));
    }

    @Test
    public void canhNhoHon1() {
        assertThrows(IllegalArgumentException.class, () -> tamGiac.phanLoaiTamGiac(0, 5, 5));
    }

    @Test
    public void canhLonHon1000() {
        assertThrows(IllegalArgumentException.class, () -> tamGiac.phanLoaiTamGiac(1001, 5, 5));
    }

    @Test
    public void canhAm() {
        assertThrows(IllegalArgumentException.class, () -> tamGiac.phanLoaiTamGiac(-3, 4, 5));
    }
}
