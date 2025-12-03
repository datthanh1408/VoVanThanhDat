import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

public class SHOWTIME {
    protected Scanner scanner = new Scanner(System.in);
    private Date thoiGianChieu;
    private MOVIE movie;
    private CINEMAROOM cinemaroom;

    public SHOWTIME() {
    }

    public SHOWTIME(Scanner scanner, Date thoiGianChieu, MOVIE movie, CINEMAROOM cinemaroom) {
        this.scanner = scanner;
        this.thoiGianChieu = thoiGianChieu;
        this.movie = movie;
        this.cinemaroom = cinemaroom;
    }

    // Các Getter và Setter
    public Scanner getScanner() { return scanner; }
    public void setScanner(Scanner scanner) { this.scanner = scanner; }
    public Date getThoiGianChieu() { return thoiGianChieu; }
    public void setThoiGianChieu(Date thoiGianChieu) { this.thoiGianChieu = thoiGianChieu; }
    public MOVIE getMovie() { return movie; }
    public void setMovie(MOVIE movie) { this.movie = movie; }
    public CINEMAROOM getCinemaroom() { return cinemaroom; }
    public void setCinemaroom(CINEMAROOM cinemaroom) { this.cinemaroom = cinemaroom; }


    public void Nhap() {
        try {
            System.out.println("Nhap thoi gian chieu: ");
            SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");

            // Đọc thời gian chiếu dưới dạng String
            String thoiGianStr = this.scanner.nextLine();
            this.thoiGianChieu = dateFormat.parse(thoiGianStr);

            // Nhập thông tin phim
            System.out.println("Nhap thong tin phim: ");
            this.movie = new MOVIE();
            this.movie.Nhap();

            // Nhập thông tin phòng chiếu
            System.out.println("Nhap thong tin phong chieu: ");
            this.cinemaroom = new CINEMAROOM();
            this.cinemaroom.Nhap();

        } catch (ParseException ex) {
            System.out.println("Loi dinh dang thoi gian. Vui long nhap dung dinh dang dd/MM/yyyy HH:mm:ss.");
            ex.printStackTrace();
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    public void Xuat() {
        SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
        System.out.println("Thoi gian chieu: " + dateFormat.format(this.thoiGianChieu));
        this.movie.Xuat();
        this.cinemaroom.Xuat();
    }
}