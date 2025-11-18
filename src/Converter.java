public class Converter {

    public static final int CONSTANT_TO_KM = 100000;
    public static final int CONSTANT_TO_KILOCALORIES = 1000;
    public static final int STEPS_TO_SM = 75;
    public static final int STEPS_TO_CALORIES = 50;

   // int stepsToKm = 0;
   // int stepsToKilocalories = 0;


    int convertToKm(int steps) {
        int stepsToKm = (steps * STEPS_TO_SM) / CONSTANT_TO_KM;
        return stepsToKm;
    }

    int convertStepsToKilocalories(int steps) {
        int stepsToKilocalories = (steps * STEPS_TO_CALORIES) / CONSTANT_TO_KILOCALORIES;
        return stepsToKilocalories;
    }
}
