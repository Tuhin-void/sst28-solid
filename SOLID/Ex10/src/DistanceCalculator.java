public class DistanceCalculator implements DistanceService {

    @Override
    public double km(GeoPoint a, GeoPoint b) {
        double d = Math.abs(a.lat - b.lat) + Math.abs(a.lon - b.lon);
        double km = Math.round((d * 85.7142857) * 10.0) / 10.0;
        return km;
    }
}