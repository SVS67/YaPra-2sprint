import java.util.Scanner;

public class StepTracker {
    Scanner scanner;
    MonthData[] monthToData = new MonthData[12];
    Converter converter = new Converter();
    int goalByStepsPerDay = 10000;

    public StepTracker(Scanner scanner) {
        this.scanner = scanner;

        for (int i = 0; i < monthToData.length; i++) {
            monthToData[i] = new MonthData();
        }
    }

    public void addNewNumberStepsPerDay() {
        System.out.println("Введите номер месяца");
        int month = scanner.nextInt();
        if (month < 1 || month > 12) {
            System.out.println("Месяц должен быть от 1 до 12. А у вас: " + month);
            return;

        }

        System.out.println("Введите день от 1 до 30 (включительно)");
        int day = scanner.nextInt();
        if (day < 1 || day > 30) {
            System.out.println("День должен быть в интервале от 1 до 30 (включительно). А у вас: " + day);
            return;
        }

        System.out.println("Введите количество шагов");
        int steps = scanner.nextInt();
        if (steps <= 0) {
            System.out.println("Количество шагов не может быть отрицательным. А у вас: " + steps);
            return;
        }

        MonthData monthData = monthToData[month - 1];

        monthData.days[day - 1] = steps;

        System.out.println("Данные сохранены. Месяц: " + month + ", День: " + day + " , Шаги: " + steps);

    }

    public void changeStepGoal() {
        System.out.println("Введите новую цель по количеству шагов");
        int stepsGoal = scanner.nextInt();
        if (stepsGoal <= 0) {
            System.out.println("Цель по количеству шагов не может быть меньше 0. А у вас: " + stepsGoal);
            return;
        }
        goalByStepsPerDay = stepsGoal;
        System.out.println("Цель по количеству шагов изменена. Новая цель: " + goalByStepsPerDay);
    }


    public void printStatistic() {
        System.out.println("Введите номер месяца: ");
        int monthDay = scanner.nextInt();
        if (monthDay < 0 || monthDay > 12) {
            System.out.println("Ошибка! Номер месяца должен быть в интервале от 1 до 12, а у вас: " + monthDay);
            return;
        }

        MonthData monthData = monthToData[monthDay - 1];
        int sumSteps = monthData.sumStepsFromMonth();
        int maxSteps = monthData.maxSteps();
        double distance = converter.convertToKm(sumSteps);// // получение суммы шагов за месяц
        double calories = converter.convertStepsToKilocalories(sumSteps);
        int bestSeries = monthData.bestSeries(goalByStepsPerDay);

        System.out.println("*** Общая статистика по дням: ");
        monthData.printDaysAndStepsFromMonth();// вывод общей статистики по дням
        System.out.println("*** Общее количество шагов за месяц: " + sumSteps);// вывод суммы шагов за месяц
        System.out.println("*** Максимальное пройденное количество шагов за месяц: " + maxSteps);// вывод максимального пройденного количества шагов за месяц
        System.out.println("*** Среднее количество шагов: " + sumSteps / 30);// вывод среднего пройденного количества шагов за месяц
        System.out.println("*** Пройденная дистанция (в км): " + distance);// вывод пройденной за месяц дистанции в километрах
        System.out.println("*** Количество сожжённых килокалорий: " + calories);// вывод количества сожжённых килокалорий за месяц
        System.out.println("*** Ваша лучшая серия за месяц: " + bestSeries);// вывод лучшей серии


    }
}
