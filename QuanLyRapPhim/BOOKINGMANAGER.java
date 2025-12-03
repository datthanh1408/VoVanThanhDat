import java.util.HashMap;
import java.util.Scanner;

public class BOOKINGMANAGER {
    private HashMap<String, BOOKING> listBooking;
    protected Scanner scanner = new Scanner(System.in);

    public BOOKINGMANAGER() {
        listBooking = new HashMap<>();
    }

    public BOOKINGMANAGER(HashMap<String, BOOKING> listBooking, Scanner scanner) {
        this.listBooking = listBooking;
        this.scanner = scanner;
    }

    // Các Getter và Setter
    public HashMap<String, BOOKING> getListBooking() { return listBooking; }
    public void setListBooking(HashMap<String, BOOKING> listBooking) { this.listBooking = listBooking; }
    public Scanner getScanner() { return scanner; }
    public void setScanner(Scanner scanner) { this.scanner = scanner; }


    public void BookTicket() {
        System.out.println("Quan ly booking: ");
        char c = 'y';
        while (c == 'y') {
            System.out.println("Nhap danh sach khach hang dat ve: ");

            // Tạo đối tượng BOOKING mới và nhập thông tin
            BOOKING booking = new BOOKING();
            booking.Nhap();

            // Thêm booking vào danh sách. Key là MaBooking
            this.listBooking.put(booking.getMaBooking(), booking);

            System.out.println("Tiep tuc lap phieu dat ve khac? (y/n)");
            String input = this.scanner.nextLine().toLowerCase();
            if (!input.isEmpty()) {
                c = input.charAt(0);
            } else {
                c = 'n';
            }
        }
    }

    public void Xuat() {
        System.out.println("Danh sach dat ve: ");
        for (BOOKING booking : this.listBooking.values()) {
            booking.Xuat();
        }
    }

    public void Xoa() {
        System.out.println("Nhap ma dat ve can huy: ");
        String maDatVe = scanner.nextLine();
        BOOKING removedBooking = this.listBooking.remove(maDatVe);
        if (removedBooking != null) {
            System.out.println("Da huy dat ve co ma: " + maDatVe);
        } else {
            System.out.println("Khong tim thay dat ve co ma: " + maDatVe);
        }
    }

    public void TimKiem() {
        System.out.println("Nhap ma dat ve can tim: ");
        String maDatVe = scanner.nextLine();
        BOOKING foundBooking = this.listBooking.get(maDatVe);

        if (foundBooking != null) {
            System.out.println("Thong tin dat ve: ");
            foundBooking.Xuat();
        } else {
            System.out.println("Khong tim thay dat ve co ma: " + maDatVe);
        }
    }
}