public class FileInvoiceRepository implements InvoiceRepository {

    private final FileStore store;

    public FileInvoiceRepository(FileStore store) {
        this.store = store;
    }

    public void save(Invoice invoice, String printable) {

        store.save(invoice.id, printable);

        System.out.println("Saved invoice: " + invoice.id +
                " (lines=" + store.countLines(invoice.id) + ")");
    }
}