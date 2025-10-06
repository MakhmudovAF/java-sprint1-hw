import java.util.Arrays;

public class MonthData {
    private int[] days;

    public MonthData() {
        this.days = new int[30];

        for (int i = 0; i < days.length; i++) {
            days[i] = 0;
        }
    }

    public int[] getDays() {
        return days;
    }

    public void setDays(int[] days) {
        this.days = days;
    }

    public void setDay(int day, int steps) {
        this.days[day] = steps;
    }

    public void printDaysAndStepsFromMonth() {
        for (int i = 0; i < days.length; i++) {
            System.out.println((i + 1) + " день: " + days[i]);
        }
    }

    public int sumStepsFromMonth() {
        int sumSteps = 0;

        for (int day : days) {
            sumSteps += day;
        }

        return sumSteps;
    }

    public int maxSteps() {
        int maxSteps = 0;

        for (int day : days) {
            maxSteps = Integer.max(maxSteps, day);
        }

        return maxSteps;
    }

    public int bestSeries(int goalByStepsPerDay) {
        int bestSeries = 0;
        int currentBestSeries = 0;

        for (int day : days) {
            if (day >= goalByStepsPerDay) {
                currentBestSeries++;
                bestSeries = Integer.max(bestSeries, currentBestSeries);
            } else {
                currentBestSeries = 0;
            }
        }

        return bestSeries;
    }
}