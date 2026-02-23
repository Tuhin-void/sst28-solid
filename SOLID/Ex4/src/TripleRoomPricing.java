class TripleRoomPricing implements RoomPricing {

    public boolean supports(int roomType) {
        return roomType == LegacyRoomTypes.TRIPLE;
    }

    public Money monthly() {
        return new Money(12000.0);
    }
}