import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner mainScanner = new Scanner(System.in);
        BOOKINGMANAGER bookingManager = new BOOKINGMANAGER(); // Quản lý toàn bộ hệ thống đặt vé

        int choice;
        do {
            System.out.println("\n----- HE THONG QUAN LY DAT VE RAP CHIEU PHIM -----");
            System.out.println("1. Dat ve moi");
            System.out.println("2. Hien thi danh sach cac Booking");
            System.out.println("3. Xoa mot Booking");
            System.out.println("4. Tim kiem Booking theo Ma");
            System.out.println("0. Thoat");
            System.out.print("Vui long chon chuc nang: ");

            choice = mainScanner.nextInt();
            mainScanner.nextLine(); // Đọc bỏ ký tự xuống dòng sau nextInt()

            switch (choice) {
                case 1:
                    System.out.println("\n--- DAT VE MOI ---");
                    bookingManager.BookTicket();
                    System.out.println("Dat ve thanh cong!");
                    break;
                case 2:
                    System.out.println("\n--- DANH SACH CAC BOOKING ---");
                    if (bookingManager.getListBooking().isEmpty()) {
                        System.out.println("Chua co Booking nao trong he thong.");
                    } else {
                        bookingManager.Xuat();
                    }
                    break;
                case 3:
                    System.out.println("\n--- XOA BOOKING ---");
                    bookingManager.Xoa();
                    break;
                case 4:
                    System.out.println("\n--- TIM KIEM BOOKING ---");
                    bookingManager.TimKiem();
                    break;
                case 0:
                    System.out.println("Cam on ban da su dung he thong. Tam biet!");
                    break;
                default:
                    System.out.println("Lua chon khong hop le. Vui long chon lai.");
                    break;
            }
        } while (choice != 0);

        mainScanner.close(); // Đóng scanner khi kết thúc chương trình
    }
}