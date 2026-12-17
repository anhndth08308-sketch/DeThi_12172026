import java.util.ArrayList;
import java.util.List;

public class KhachHangService {
    private List<KhachHang> dsKhachHang = new ArrayList<>();
    //ham them
    public boolean themKhachHang(KhachHang kh){
        //cac truong k de trong
        if (kh == null){
            throw new IllegalArgumentException("Doi tuong khach hang k duoc de trong");
        }
        //validate trong
        if (kh.getMaKH() == null || kh.getMaKH().trim().isEmpty() ||
                kh.getHoTen() == null || kh.getHoTen().trim().isEmpty() ||
                kh.getHangThanhVien() == null || kh.getHangThanhVien().trim().isEmpty()){
            throw new IllegalArgumentException("Cac truong khong duoc de trong.");
        }

        if (kh.getDiemTichLuy() < 0 || kh.getDiemTichLuy() > 10000){
            throw new IllegalArgumentException("Diem tich luy nam trong khoang 0 den 10000");
        }
        dsKhachHang.add(kh);
        return true;
    }

}
