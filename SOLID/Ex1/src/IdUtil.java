class IdUtil {

    private static int counter = 1;

    public static String generateId() {
        String id = String.format("SST-2026-%04d", counter);
        counter++;
        return id;
    }
}