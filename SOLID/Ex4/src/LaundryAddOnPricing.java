class LaundryAddOnPricing implements AddOnPricing {

    public boolean supports(AddOn addOn) {
        return addOn == AddOn.LAUNDRY;
    }

    public Money monthly() {
        return new Money(500.0);
    }
}