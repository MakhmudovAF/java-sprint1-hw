import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        StepTracker stepTracker = new StepTracker(scanner);

        while (true) {
            printMenu();
            int command = scanner.nextInt();

            if (command == 1) {
                System.out.println("\nВыполняется команда 1 - Ввод количества шагов за день");
                stepTracker.addNewNumberStepsPerDay();
            } else if (command == 2) {
                System.out.println("\nВыполняется команда 2 - Изменение цели по шагам в день");
                stepTracker.changeStepGoal();
            } else if (command == 3) {
                System.out.println("\nВыполняется команда 3 - Печать статистики за месяц");
                stepTracker.printStatistic();
            } else if (command == 0) {
                System.out.println("\nВыход из приложения. До свидания!");
                scanner.close();
                return;
            } else {
                System.out.println("\nОшибка: пожалуйста, введите число от 0 до 3");
                scanner.nextLine();
            }
        }
    }

    private static void printMenu() {
        System.out.println("\n============== СЧЁТЧИК КАЛОРИЙ И ШАГОВ ==============");
        System.out.println("1 - Ввести количество шагов за определённый день");
        System.out.println("2 - Изменить цель по количеству шагов в день");
        System.out.println("3 - Напечатать статистику за определённый месяц");
        System.out.println("0 - Выйти из приложения");
        System.out.print("Выберите команду: ");
    }
}