import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class KhachHangServiceTest {
    private KhachHangService khachHangService;

    @BeforeEach
    void setUp() {
        khachHangService = new KhachHangService();
    }

    @Test
    void HL_bien0() {
        KhachHang kh = new KhachHang("KH001", "Nguyen Van A", 18, 0, "Silver");
        assertTrue(khachHangService.themKhachHang(kh));
    }

    @Test
    void HL_trenbien1() {
        KhachHang kh = new KhachHang("KH002", "Nguyen Van A", 18, 1, "Silver");
        assertTrue(khachHangService.themKhachHang(kh));
    }

    @Test
    void HL_bien10000() {
        KhachHang kh = new KhachHang("KH003", "Nguyen Van A", 18, 10000, "Diamond");
        assertTrue(khachHangService.themKhachHang(kh));
    }

    @Test
    void HL_canbien9999() {
        KhachHang kh = new KhachHang("KH004", "Nguyen Van A", 18, 9999, "Diamond");
        assertTrue(khachHangService.themKhachHang(kh));
    }

    @Test
    void KHL_bienam() {
        KhachHang kh = new KhachHang("KH005", "Nguyen Van A", 18, -1, "Silver");
        assertThrows(IllegalArgumentException.class, () -> khachHangService.themKhachHang(kh));
    }

    @Test
    void KHL_maKHTrong() {
        KhachHang kh = new KhachHang("", "Nguyen Van A", 18, 1000, "Silver");
        assertThrows(IllegalArgumentException.class, () -> khachHangService.themKhachHang(kh));
    }

    @Test
    void KHL_hoTenTrong() {
        KhachHang kh = new KhachHang("KH005", "", 18, 1000, "Silver");
        assertThrows(IllegalArgumentException.class, () -> khachHangService.themKhachHang(kh));
    }

    @Test
    void KHL_hangTVTrong() {
        KhachHang kh = new KhachHang("KH005", "Nguyen Van A", 18, -1, "");
        assertThrows(IllegalArgumentException.class, () -> khachHangService.themKhachHang(kh));
    }
}