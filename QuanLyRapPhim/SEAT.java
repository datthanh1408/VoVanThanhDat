import java.util.Scanner;

public class SEAT {
    private int soGhe;
    private String loaiGhe;
    private String dayGhe;
    protected Scanner scanner = new Scanner(System.in);

    public SEAT() {
    }

    public SEAT(int soGhe, String loaiGhe, String dayGhe) {
        this.soGhe = soGhe;
        this.loaiGhe = loaiGhe;
        this.dayGhe = dayGhe;
    }

    public int getSoGhe() {
        return soGhe;
    }

    public void setSoGhe(int soGhe) {
        this.soGhe = soGhe;
    }

    public String getLoaiGhe() {
        return loaiGhe;
    }

    public void setLoaiGhe(String loaiGhe) {
        this.loaiGhe = loaiGhe;
    }

    public String getDayGhe() {
        return dayGhe;
    }

    public void setDayGhe(String dayGhe) {
        this.dayGhe = dayGhe;
    }

    public void Nhap() {
        System.out.println("Nhap so ghe: ");
        this.soGhe = this.scanner.nextInt();
        this.scanner.nextLine(); // Đọc bỏ ký tự xuống dòng
        System.out.println("Nhap loai ghe: ");
        this.loaiGhe = this.scanner.nextLine();
        System.out.println("Nhap day ghe: ");
        this.dayGhe = this.scanner.nextLine();
    }

    public void Xuat() {
        System.out.println("So ghe: " + this.soGhe);
        System.out.println("Loai ghe: " + this.loaiGhe);
        System.out.println("Day ghe: " + this.dayGhe);
    }
}