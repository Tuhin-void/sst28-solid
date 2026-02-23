class MessAddOnPricing implements AddOnPricing {

    public boolean supports(AddOn addOn) {
        return addOn == AddOn.MESS;
    }

    public Money monthly() {
        return new Money(1000.0);
    }
}