class DoubleRoomPricing implements RoomPricing {

    public boolean supports(int roomType) {
        return roomType == LegacyRoomTypes.DOUBLE;
    }

    public Money monthly() {
        return new Money(15000.0);
    }
}