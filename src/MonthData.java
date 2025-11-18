public class MonthData {
    int[] days = new int[30];
    //int monthNumber;

    public void printDaysAndStepsFromMonth() {
        for (int i = 0; i < days.length; i++) {
            System.out.println((i + 1) + "-й день: " + days[i]);
        }
    }

    public int sumStepsFromMonth() {
        int sumStepsFromMonth = 0;
        for (int i = 0; i < days.length; i++) {
            sumStepsFromMonth += days[i];
        }
        return sumStepsFromMonth;
    }

    public int maxSteps() {
        int maxSteps = 0;
        for (int i = 0; i < days.length; i++) {
            if (days[i] > maxSteps) {
                maxSteps = days[i];
            }
        }
        return maxSteps;
    }

    public int bestSeries(int goalByStepsPerDay) {
        int currentSeries = 0;
        int finalSeries = 0;

        for (int i = 0; i < days.length; i++) {
            if (days[i] >= goalByStepsPerDay) {
                currentSeries++;
                if (finalSeries < currentSeries) {
                    finalSeries = currentSeries;
                }
            } else {
                currentSeries = 0;
            }
        }
        return finalSeries;

    }
}
