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
}