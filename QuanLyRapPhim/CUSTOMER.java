import java.util.Scanner; // (Mặc dù Scanner đã có trong PERSON, nhưng thêm vào để đảm bảo)

public class CUSTOMER extends PERSON {
    private String email;
    private String cccd;

    public CUSTOMER() {
    }

    public CUSTOMER(String ma, String hoTen, String soDienThoai) {
        super(ma, hoTen, soDienThoai);
    }

    public CUSTOMER(String email, String cccd) {
        this.email = email;
        this.cccd = cccd;
    }

    public CUSTOMER(String ma, String hoTen, String soDienThoai, String email, String cccd) {
        super(ma, hoTen, soDienThoai);
        this.email = email;
        this.cccd = cccd;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getcccd() {
        return cccd;
    }

    public void setcccd(String cccd) {
        this.cccd = cccd;
    }

    @Override
    public void Nhap() {
        super.Nhap(); // Gọi Nhap() của lớp cha để nhập ma, hoTen, soDienThoai
        System.out.println("Nhap email: ");
        this.email = this.scanner.nextLine();
        System.out.println("Nhap cccd: ");
        this.cccd = this.scanner.nextLine();
    }

    @Override
    public void Xuat() {
        super.Xuat(); // Gọi Xuat() của lớp cha để xuất ma, hoTen, soDienThoai
        System.out.println("Email: " + this.email);
        System.out.println("CCCD: " + this.cccd);
    }
}