import java.util.Scanner; // (Mặc dù Scanner đã có trong PERSON, nhưng thêm vào để đảm bảo)

public class STAFF extends PERSON {
    private String chucVu;
    private double luong;

    public STAFF() {
    }

    public STAFF(String ma, String hoTen, String soDienThoai) {
        super(ma, hoTen, soDienThoai);
    }

    public STAFF(String chucVu, double luong) {
        this.chucVu = chucVu;
        this.luong = luong;
    }

    public STAFF(String ma, String hoTen, String soDienThoai, String chucVu, double luong) {
        super(ma, hoTen, soDienThoai);
        this.chucVu = chucVu;
        this.luong = luong;
    }

    public String getChucVu() {
        return chucVu;
    }

    public void setChucVu(String chucVu) {
        this.chucVu = chucVu;
    }

    public double getLuong() {
        return luong;
    }

    public void setLuong(double luong) {
        this.luong = luong;
    }

    @Override
    public void Nhap() {
        super.Nhap(); // Gọi Nhap() của lớp cha
        System.out.println("Nhap chuc vu: ");
        this.chucVu = this.scanner.nextLine();
        System.out.println("Nhap luong: ");
        // Lưu ý: scanner.nextDouble() có thể gây lỗi khi chuyển sang nextLine() sau đó
        this.luong = this.scanner.nextDouble();
        this.scanner.nextLine(); // Đọc bỏ ký tự xuống dòng
    }

    @Override
    public void Xuat() {
        super.Xuat(); // Gọi Xuat() của lớp cha
        System.out.println("Chuc vu: " + this.chucVu);
        System.out.println("Luong: " + this.luong);
    }
}