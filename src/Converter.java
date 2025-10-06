public class Converter {
    public int convertToKm(int steps) {
        double distanceInKm = steps * 0.00075;
        return (int) distanceInKm;
    }

    public int convertStepsToKilocalories(int steps) {
        int calories = steps * 50;
        int kilocalories = calories / 1000;
        return kilocalories;
    }
}