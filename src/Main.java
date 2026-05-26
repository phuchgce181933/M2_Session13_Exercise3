import java.util.Scanner;

public class Main {

    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        InvoiceManager manager = new InvoiceManager();

        while (true) {

            showMenu();

            int choice;

            try {

                System.out.print("Lựa chọn của bạn: ");

                choice = Integer.parseInt(scanner.nextLine());

            } catch (Exception e) {

                System.out.println("Vui lòng nhập số!");

                continue;
            }

            switch (choice) {

                case 1:
                    addInvoice(manager);
                    break;

                case 2:
                    updateInvoice(manager);
                    break;

                case 3:
                    deleteInvoice(manager);
                    break;

                case 4:
                    manager.display();
                    break;

                case 5:
                    System.out.println("Thoát chương trình!");
                    return;

                default:
                    System.out.println("Lựa chọn không hợp lệ!");
            }
        }
    }

    // Hiển thị menu
    public static void showMenu() {

        System.out.println("\n******** MENU QUẢN LÝ HÓA ĐƠN ********");
        System.out.println("1. Thêm hóa đơn");
        System.out.println("2. Sửa hóa đơn");
        System.out.println("3. Xóa hóa đơn");
        System.out.println("4. Hiển thị danh sách hóa đơn");
        System.out.println("5. Thoát");
    }

    // Thêm hóa đơn
    public static void addInvoice(InvoiceManager manager) {

        System.out.print("Nhập ID hóa đơn: ");
        int id = Integer.parseInt(scanner.nextLine());

        String invoiceCode;

        do {

            System.out.print("Nhập mã hóa đơn: ");

            invoiceCode = scanner.nextLine().trim();

            if (invoiceCode.isEmpty()) {

                System.out.println("Vui lòng không để trống!");
            }

        } while (invoiceCode.isEmpty());

        double amount;

        while (true) {

            try {

                System.out.print("Nhập số tiền: ");

                amount = Double.parseDouble(scanner.nextLine());

                if (amount > 0) {
                    break;
                }

                System.out.println("Vui lòng nhập số thực > 0!");

            } catch (Exception e) {

                System.out.println("Vui lòng nhập đúng định dạng số!");
            }
        }

        Invoice invoice = new Invoice(id, invoiceCode, amount);

        manager.add(invoice);
    }

    // Sửa hóa đơn
    public static void updateInvoice(InvoiceManager manager) {

        manager.display();

        System.out.print("Nhập ID hóa đơn cần sửa: ");

        int id = Integer.parseInt(scanner.nextLine());

        String invoiceCode;

        do {

            System.out.print("Nhập mã hóa đơn mới: ");

            invoiceCode = scanner.nextLine().trim();

            if (invoiceCode.isEmpty()) {

                System.out.println("Vui lòng không để trống!");
            }

        } while (invoiceCode.isEmpty());

        double amount;

        while (true) {

            try {

                System.out.print("Nhập số tiền mới: ");

                amount = Double.parseDouble(scanner.nextLine());

                if (amount >= 0) {
                    break;
                }

                System.out.println("Vui lòng nhập số thực >= 0 !");

            } catch (Exception e) {

                System.out.println("Vui lòng nhập đúng định dạng số!");
            }
        }

        Invoice invoice = new Invoice(id, invoiceCode, amount);

        manager.update(id, invoice);
    }

    // Xóa hóa đơn
    public static void deleteInvoice(InvoiceManager manager) {

        manager.display();

        System.out.print("Nhập ID hóa đơn cần xóa: ");

        int id = Integer.parseInt(scanner.nextLine());

        manager.delete(id);
    }
}