import java.util.*;

public class HostelFeeCalculator {

    private final FakeBookingRepo repo;
    private final List<RoomPricing> roomPricings = new ArrayList<>();
    private final List<AddOnPricing> addOnPricings = new ArrayList<>();

    public HostelFeeCalculator(FakeBookingRepo repo) {
        this.repo = repo;

        roomPricings.add(new SingleRoomPricing());
        roomPricings.add(new DoubleRoomPricing());
        roomPricings.add(new TripleRoomPricing());
        roomPricings.add(new DeluxeRoomPricing());

        addOnPricings.add(new MessAddOnPricing());
        addOnPricings.add(new LaundryAddOnPricing());
        addOnPricings.add(new GymAddOnPricing());
    }

    public void process(BookingRequest req) {

        FeeBreakdown fees = calculate(req);

        ReceiptPrinter.print(req, fees.monthly, fees.deposit);

        String bookingId = "H-" + (7000 + new Random(1).nextInt(1000));

        repo.save(bookingId, req, fees.monthly, fees.deposit);
    }

    private FeeBreakdown calculate(BookingRequest req) {

        Money base = findRoomPricing(req.roomType);

        Money addOnTotal = new Money(0.0);
        for (AddOn a : req.addOns) {
            addOnTotal = addOnTotal.plus(findAddOnPricing(a));
        }

        Money monthly = base.plus(addOnTotal);
        Money deposit = new Money(5000.0);

        return new FeeBreakdown(monthly, deposit);
    }

    private Money findRoomPricing(int roomType) {
        for (RoomPricing r : roomPricings) {
            if (r.supports(roomType)) return r.monthly();
        }
        return new Money(0.0);
    }

    private Money findAddOnPricing(AddOn addOn) {
        for (AddOnPricing p : addOnPricings) {
            if (p.supports(addOn)) return p.monthly();
        }
        return new Money(0.0);
    }
}