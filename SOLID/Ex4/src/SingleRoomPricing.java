class SingleRoomPricing implements RoomPricing {

    public boolean supports(int roomType) {
        return roomType == LegacyRoomTypes.SINGLE;
    }

    public Money monthly() {
        return new Money(14000.0);
    }
}