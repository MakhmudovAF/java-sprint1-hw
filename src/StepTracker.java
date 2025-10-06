import java.util.Scanner;

public class StepTracker {
    private Scanner scanner;
    private Converter converter;
    private MonthData[] monthToData = new MonthData[12];
    private int goalByStepsPerDay;

    public StepTracker(Scanner scanner) {
        this.converter = new Converter();
        this.scanner = scanner;
        this.goalByStepsPerDay = 10000;

        for (int i = 0; i < monthToData.length; i++) {
            monthToData[i] = new MonthData();
        }
    }

    public void addNewNumberStepsPerDay() {
        System.out.print("Введите номер месяца (от 1 до 12): ");
        int month = scanner.nextInt();

        System.out.print("Введите номер дня (от 1 до 30): ");
        int day = scanner.nextInt();

        System.out.print("Введите количество шагов: ");
        int steps = scanner.nextInt();

        if (month < 1 || month > 12) {
            System.out.println("Ошибка: номер месяца должен быть от 1 до 12");
            return;
        }

        if (day < 1 || day > 30) {
            System.out.println("Ошибка: номер дня должен быть от 1 до 30");
            return;
        }

        if (steps < 0) {
            System.out.println("Ошибка: количество шагов должно быть положительным числом");
            return;
        }

        MonthData monthData = monthToData[month - 1];
        monthData.setDay(day - 1, steps);

        System.out.println("Данные успешно сохранены!");
    }

    public void changeStepGoal() {
        System.out.print("Введите новую цель по количеству шагов в день: ");
        int newGoal = scanner.nextInt();

        if (newGoal <= 0) {
            System.out.println("Ошибка: цель должна быть положительным числом");
            return;
        }

        this.goalByStepsPerDay = newGoal;
        System.out.println("Цель успешно изменена на " + newGoal + " шагов в день!");
    }

    public void printStatistic() {
        System.out.print("Введите номер месяца (от 1 до 12): ");
        int month = scanner.nextInt();

        if (month < 1 || month > 12) {
            System.out.println("Ошибка: номер месяца должен быть от 1 до 12");
            return;
        }

        MonthData monthData = monthToData[month - 1];

        System.out.println("\n=== СТАТИСТИКА ЗА " + month + " МЕСЯЦ ===");

        System.out.println("Количество пройденных шагов по дням:");
        monthData.printDaysAndStepsFromMonth();

        int totalSteps = monthData.sumStepsFromMonth();
        System.out.println("\nОбщее количество шагов за месяц: " + totalSteps);

        int maxSteps = monthData.maxSteps();
        System.out.println("Максимальное пройденное количество шагов в месяце: " + maxSteps);

        double averageSteps = (double) totalSteps / monthData.getDays().length;
        System.out.println("Среднее количество шагов: " + String.format("%.1f", averageSteps));

        int distanceKm = converter.convertToKm(totalSteps);
        System.out.println("Пройденная дистанция: " + distanceKm + " км");

        int calories = converter.convertStepsToKilocalories(totalSteps);
        System.out.println("Сожжённые килокалории: " + calories + " ккал");

        int bestSeries = monthData.bestSeries(goalByStepsPerDay);
        System.out.println("Лучшая серия дней с выполнением цели (" + goalByStepsPerDay + " шагов): " + bestSeries + " дней");
    }
}