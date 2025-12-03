import java.util.Scanner;

public class MOVIE {
    private String ten;
    private String theLoai;
    private int thoiLuong;
    private String doTuoiGioiHan;
    protected Scanner scanner = new Scanner(System.in);

    public MOVIE() {
    }

    public MOVIE(String ten, String theLoai, int thoiLuong, String doTuoiGioiHan) {
        this.ten = ten;
        this.theLoai = theLoai;
        this.thoiLuong = thoiLuong;
        this.doTuoiGioiHan = doTuoiGioiHan;
    }

    public String getTen() {
        return ten;
    }

    public void setTen(String ten) {
        this.ten = ten;
    }

    public String getTheLoai() {
        return theLoai;
    }

    public void setTheLoai(String theLoai) {
        this.theLoai = theLoai;
    }

    public int getThoiLuong() {
        return thoiLuong;
    }

    public void setThoiLuong(int thoiLuong) {
        this.thoiLuong = thoiLuong;
    }

    public String getDoTuoiGioiHan() {
        return doTuoiGioiHan;
    }

    public void setDoTuoiGioiHan(String doTuoiGioiHan) {
        this.doTuoiGioiHan = doTuoiGioiHan;
    }

    public void Nhap() {
        System.out.println("Nhap ten: ");
        this.ten = this.scanner.nextLine();
        System.out.println("Nhap the loai: ");
        this.theLoai = this.scanner.nextLine();
        System.out.println("Nhap thoi luong: ");
        this.thoiLuong = this.scanner.nextInt();
        this.scanner.nextLine(); // Đọc bỏ ký tự xuống dòng
        System.out.println("Nhap do tuoi gioi han: ");
        this.doTuoiGioiHan = this.scanner.nextLine();
    }

    public void Xuat() {
        System.out.println("Ten: " + this.ten);
        System.out.println("The loai: " + this.theLoai);
        System.out.println("Thoi luong: " + this.thoiLuong);
        System.out.println("Do tuoi gioi han: " + this.doTuoiGioiHan);
    }
}