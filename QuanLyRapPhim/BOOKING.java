import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class BOOKING {
    private String maBooking;
    private PERSON person;
    private HashMap<String, TICKET> listTicket;
    protected Scanner scanner = new Scanner(System.in);

    public BOOKING() {
        listTicket = new HashMap<>();
    }

    public BOOKING(String maBooking, PERSON person, HashMap<String, TICKET> listTicket, Scanner scanner) {
        this.maBooking = maBooking;
        this.person = person;
        this.listTicket = listTicket;
        this.scanner = scanner;
    }

    // Các Getter và Setter
    public String getMaBooking() { return maBooking; }
    public void setMaBooking(String maBooking) { this.maBooking = maBooking; }
    public PERSON getPerson() { return person; }
    public void setPerson(PERSON person) { this.person = person; }
    public HashMap<String, TICKET> getListTicket() { return listTicket; }
    public void setListTicket(HashMap<String, TICKET> listTicket) { this.listTicket = listTicket; }


    public void Nhap() {
        System.out.println("Nhap Ma Booking: ");
        this.maBooking = this.scanner.nextLine();

        // Nhập thông tin Khách hàng (Person)
        System.out.println("Nhap thong tin khach hang: ");
        this.person = new PERSON();
        this.person.Nhap();

        char c = 'y';
        while (c == 'y') {
            System.out.println("Nhap ve? (y/n)");
            // Khởi tạo vé và nhập thông tin
            TICKET ve = new TICKET();
            ve.Nhap();

            // Thêm vé vào danh sách. Key là MaVe
            this.listTicket.put(ve.getMaVe(), ve);

            System.out.println("Tiep tuc mua ve? (y/n)");
            String input = this.scanner.nextLine().toLowerCase();
            if (!input.isEmpty()) {
                c = input.charAt(0);
            } else {
                c = 'n'; // Thoát nếu người dùng chỉ nhấn Enter
            }
        }
    }

    public void Xuat() {
        System.out.println("Ma booking: " + this.maBooking);
        System.out.println("Thong tin khach hang: ");
        this.person.Xuat();

        System.out.println("Danh sach ve: ");
        for (TICKET ticket : this.listTicket.values()) {
            ticket.Xuat();
        }
    }

    public void XoaVe() {
        System.out.println("Nhap ma ve can huy: ");
        String maVe = scanner.nextLine();
        // Xóa vé khỏi HashMap dựa trên Key (MaVe)
        TICKET removedTicket = this.listTicket.remove(maVe);
        if (removedTicket != null) {
            System.out.println("Da huy ve co ma: " + maVe);
        } else {
            System.out.println("Khong tim thay ve co ma: " + maVe);
        }
    }

    public void TongTien() {
        double tongTien = 0;
        for (TICKET ticket : this.listTicket.values()) {
            tongTien += ticket.getGia();
        }
        System.out.println("Tong tien can thanh toan: " + tongTien);
    }
}