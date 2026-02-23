class DeluxeRoomPricing implements RoomPricing {

    public boolean supports(int roomType) {
        return roomType == LegacyRoomTypes.DELUXE;
    }

    public Money monthly() {
        return new Money(16000.0);
    }
}