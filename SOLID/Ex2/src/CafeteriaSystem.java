import java.util.*;

public class CafeteriaSystem {

    private final Map<String, MenuItem> menu = new LinkedHashMap<>();
    private final PricingCalculator calculator;
    private final InvoiceFormatter formatter;
    private final InvoiceRepository repository;

    private int invoiceSeq = 1000;

    public CafeteriaSystem(PricingCalculator calculator,
                           InvoiceFormatter formatter,
                           InvoiceRepository repository) {
        this.calculator = calculator;
        this.formatter = formatter;
        this.repository = repository;
    }

    public void addToMenu(MenuItem i) {
        menu.put(i.id, i);
    }

    public void checkout(String customerType, List<OrderLine> lines) {

        String invId = "INV-" + (++invoiceSeq);

        Invoice invoice =
                calculator.calculate(invId, customerType, lines, menu);

        String printable = formatter.format(invoice);

        System.out.print(printable);

        repository.save(invoice, printable);
    }
}