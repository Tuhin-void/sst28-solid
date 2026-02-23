class GymAddOnPricing implements AddOnPricing {

    public boolean supports(AddOn addOn) {
        return addOn == AddOn.GYM;
    }

    public Money monthly() {
        return new Money(300.0);
    }
}