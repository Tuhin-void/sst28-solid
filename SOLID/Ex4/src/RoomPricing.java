interface RoomPricing {
    boolean supports(int roomType);
    Money monthly();
}