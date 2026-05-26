import java.util.ArrayList;

public class InvoiceManager implements Manage<Invoice> {

    private ArrayList<Invoice> invoices = new ArrayList<>();

    @Override
    public void add(Invoice item) {

        invoices.add(item);

        System.out.println("Hóa đơn đã được thêm thành công.");
    }

    @Override
    public void update(int id, Invoice item) {

        boolean isFound = false;

        for (Invoice invoice : invoices) {

            if (invoice.getId() == id) {

                invoice.setInvoiceCode(item.getInvoiceCode());
                invoice.setAmount(item.getAmount());

                isFound = true;

                break;
            }
        }

        if (isFound) {
            System.out.println("Hóa đơn đã được sửa thành công.");
        } else {
            System.out.println("Không tìm thấy hóa đơn!");
        }
    }

    @Override
    public void delete(int id) {

        Invoice foundInvoice = null;

        for (Invoice invoice : invoices) {

            if (invoice.getId() == id) {

                foundInvoice = invoice;

                break;
            }
        }

        if (foundInvoice != null) {

            invoices.remove(foundInvoice);

            System.out.println("Hóa đơn đã được xóa thành công.");
        } else {

            System.out.println("Không tìm thấy hóa đơn nào có id = " + id);
        }
    }

    @Override
    public void display() {

        if (invoices.isEmpty()) {

            System.out.println("Danh sách hóa đơn trống!");

            return;
        }

        System.out.println("\nDanh sách hóa đơn:");

        for (Invoice invoice : invoices) {

            System.out.println(invoice);
        }
    }
}