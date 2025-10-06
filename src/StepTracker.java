import java.util.Scanner;

public class StepTracker {
    private Scanner scanner;
    private MonthData[] monthToData = new MonthData[12];

    public StepTracker(Scanner scanner) {
        this.scanner = scanner;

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
}