interface AddOnPricing {
    boolean supports(AddOn addOn);
    Money monthly();
}