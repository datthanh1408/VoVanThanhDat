import java.util.ArrayList;
import java.util.Scanner;
import java.util.List; // Sử dụng List thay vì ArrayList trong thuộc tính

public class CINEMAROOM {
    private String maPhong;
    private String loaiPhong;
    private int soLuongGhe;
    protected Scanner scanner = new Scanner(System.in);
    private List<SEAT> listSeat;

    public CINEMAROOM() {
        listSeat = new ArrayList<>();
    }

    public CINEMAROOM(String maPhong, String loaiPhong, int soLuongGhe) {
        this.maPhong = maPhong;
        this.loaiPhong = loaiPhong;
        this.soLuongGhe = soLuongGhe;
        listSeat = new ArrayList<>();
    }

    // Thêm getter/setter cho các thuộc tính (không có trong ảnh nhưng nên có)
    // ...

    public void Nhap() {
        System.out.println("Nhap ma phong: ");
        this.maPhong = this.scanner.nextLine();
        System.out.println("Nhap loai phong: ");
        this.loaiPhong = this.scanner.nextLine();
        System.out.println("Nhap so luong ghe: ");
        this.soLuongGhe = this.scanner.nextInt();
        this.scanner.nextLine(); // Đọc bỏ ký tự xuống dòng

        listSeat.clear(); // Xóa danh sách cũ nếu có
        System.out.println("Nhap danh sach ghe: ");
        // Vòng lặp bắt đầu từ 1 theo ảnh, nhưng nên bắt đầu từ 0 hoặc 1 tùy quy ước
        for (int i = 1; i <= this.soLuongGhe; i++) {
            SEAT seat = new SEAT();
            System.out.println("Nhap thong tin ghe thu " + i + ":");
            seat.Nhap();
            listSeat.add(seat);
        }
    }

    public void Xuat() {
        System.out.println("Ma phong: " + this.maPhong);
        System.out.println("Loai phong: " + this.loaiPhong);
        System.out.println("So luong ghe: " + this.soLuongGhe);
        System.out.println("In danh sach ghe: ");
        for (int i = 0; i < listSeat.size(); i++) {
            System.out.println("--- Ghe thu " + (i + 1) + " ---");
            listSeat.get(i).Xuat();
        }
    }
}