import java.util.Scanner;

public class TICKET {
    private String maVe;
    private double gia;
    private SEAT seat;
    private SHOWTIME showtime;
    protected Scanner scanner = new Scanner(System.in);

    public TICKET() {
    }

    public TICKET(Scanner scanner, String maVe, double gia, SEAT seat, SHOWTIME showtime) {
        this.scanner = scanner;
        this.maVe = maVe;
        this.gia = gia;
        this.seat = seat;
        this.showtime = showtime;
    }

    // Các Getter và Setter
    public Scanner getScanner() { return scanner; }
    public void setScanner(Scanner scanner) { this.scanner = scanner; }
    public String getMaVe() { return maVe; }
    public void setMaVe(String maVe) { this.maVe = maVe; }
    public double getGia() { return gia; }
    public void setGia(double gia) { this.gia = gia; }
    public SEAT getSeat() { return seat; }
    public void setSeat(SEAT seat) { this.seat = seat; }
    public SHOWTIME getShowtime() { return showtime; }
    public void setShowtime(SHOWTIME showtime) { this.showtime = showtime; }


    public void Nhap() {
        System.out.println("Nhap thong tin ve: ");
        System.out.println("Nhap ma ve: ");
        this.maVe = this.scanner.nextLine();

        // Nhập thông tin ghế
        this.seat = new SEAT();
        System.out.println("Nhap thong tin ghe: ");
        this.seat.Nhap();

        // Nhập thông tin suất chiếu
        this.showtime = new SHOWTIME();
        System.out.println("Nhap thong tin suat chieu: ");
        this.showtime.Nhap();

        System.out.println("Nhap gia ve: ");
        this.gia = this.scanner.nextDouble();
        this.scanner.nextLine(); // Đọc bỏ ký tự xuống dòng
    }

    public void Xuat() {
        System.out.println("Ma ve: " + this.maVe);
        System.out.println("Gia ve: " + this.gia);
        System.out.println("Thong tin ghe: ");
        this.seat.Xuat();
        System.out.println("Thong tin suat chieu: ");
        this.showtime.Xuat();
    }
}