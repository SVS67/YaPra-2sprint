import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        StepTracker stepTracker = new StepTracker(scanner);


        while (true) {
            printMenu();

            int cmd = scanner.nextInt();
            switch (cmd) {
                case 1 -> stepTracker.addNewNumberStepsPerDay();
                case 2 -> stepTracker.changeStepGoal();
                case 3 -> stepTracker.printStatistic();
                case 4 -> {
                    System.out.println("Пока - пока");
                    return;
                }
                default -> System.out.println("Такой команды нет, попробуйте ещё раз.");

            }
            System.out.println();
            System.out.println("-".repeat(20));
            System.out.println();
        }
    }

    public static void printMenu() {
        System.out.println("Введите номер номер команды:");
        System.out.println("1. Ввести количество шагов за определенный день");
        System.out.println("2. Изменить цель по количеству шагов в день");
        System.out.println("3. Напечатать статистику за определенный месяц");
        System.out.println("4. Выйти из приложения");
    }

}