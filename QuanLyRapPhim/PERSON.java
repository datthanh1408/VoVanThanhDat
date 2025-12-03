import java.util.Scanner;

public class PERSON {
    private String ma;
    private String hoTen;
    private String soDienThoai;
    protected Scanner scanner = new Scanner(System.in);

    public PERSON() {
    }

    public PERSON(String ma, String hoTen, String soDienThoai) {
        this.ma = ma;
        this.hoTen = hoTen;
        this.soDienThoai = soDienThoai;
    }

    public String getMa() {
        return ma;
    }

    public void setMa(String ma) {
        this.ma = ma;
    }

    public String getHoTen() {
        return hoTen;
    }

    public void setHoTen(String hoTen) {
        this.hoTen = hoTen;
    }

    public String getSoDienThoai() {
        return soDienThoai;
    }

    public void setSoDienThoai(String soDienThoai) {
        this.soDienThoai = soDienThoai;
    }

    public void Nhap() {
        System.out.println("Nhap ma: ");
        this.ma = this.scanner.nextLine();
        System.out.println("Nhap ho ten: ");
        this.hoTen = this.scanner.nextLine();
        System.out.println("Nhap so dien thoai: ");
        this.soDienThoai = this.scanner.nextLine();
    }

    public void Xuat() {
        System.out.println("Ma: " + this.ma);
        System.out.println("Ho ten: " + this.hoTen);
        System.out.println("So dien thoai: " + this.soDienThoai);
    }
}