import java.util.*;

class PricingCalculator {

    private final TaxPolicy taxPolicy;
    private final DiscountPolicy discountPolicy;

    public PricingCalculator(TaxPolicy taxPolicy,
                             DiscountPolicy discountPolicy) {
        this.taxPolicy = taxPolicy;
        this.discountPolicy = discountPolicy;
    }

    public Invoice calculate(String invoiceId,
                             String customerType,
                             List<OrderLine> lines,
                             Map<String, MenuItem> menu) {

        double subtotal = 0.0;

        for (OrderLine l : lines) {
            MenuItem item = menu.get(l.itemId);
            subtotal += item.price * l.qty;
        }

        double taxPct = taxPolicy.taxPercent(customerType);
        double tax = subtotal * (taxPct / 100.0);

        double discount =
                discountPolicy.discountAmount(customerType, subtotal, lines.size());

        double total = subtotal + tax - discount;

        return new Invoice(invoiceId, customerType, lines, menu,
        subtotal, taxPct, tax, discount, total);
    }
}