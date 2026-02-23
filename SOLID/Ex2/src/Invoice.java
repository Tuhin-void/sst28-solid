import java.util.List;
import java.util.Map;

class Invoice {

    String id;
    String customerType;
    List<OrderLine> lines;
    Map<String, MenuItem> menu;

    double subtotal;
    double taxPercent;
    double tax;
    double discount;
    double total;

    public Invoice(String id,
                   String customerType,
                   List<OrderLine> lines,
                   Map<String, MenuItem> menu,
                   double subtotal,
                   double taxPercent,
                   double tax,
                   double discount,
                   double total) {

        this.id = id;
        this.customerType = customerType;
        this.lines = lines;
        this.menu = menu;
        this.subtotal = subtotal;
        this.taxPercent = taxPercent;
        this.tax = tax;
        this.discount = discount;
        this.total = total;
    }
}