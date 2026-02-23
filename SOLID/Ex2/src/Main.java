import java.util.*;

public class Main {

    public static void main(String[] args) {

        System.out.println("=== Cafeteria Billing ===");

        TaxPolicy taxPolicy = new TaxRules();
        DiscountPolicy discountPolicy = new DiscountRules();

        PricingCalculator calculator =
                new PricingCalculator(taxPolicy, discountPolicy);

        InvoiceFormatter formatter = new InvoiceFormatter();
        InvoiceRepository repository =
                new FileInvoiceRepository(new FileStore());

        CafeteriaSystem system =
                new CafeteriaSystem(calculator, formatter, repository);

        system.addToMenu(new MenuItem("1", "Veg Thali", 80.00));
        system.addToMenu(new MenuItem("2", "Coffee", 30.00));

        List<OrderLine> lines = new ArrayList<>();
        lines.add(new OrderLine("1", 2));
        lines.add(new OrderLine("2", 1));

        system.checkout("student", lines);
    }
}