//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.

import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        defineLeapYearOrNot(2026);
        defineApplicationVersionForUser(0, 2026);
        System.out.println("Потребуется дней: " + getDeliveryDays(95));
    }

    public static void defineLeapYearOrNot(int year) {
        System.out.println("1задание - Реализуйте метод, который получает в качестве параметра год, проверяет, является ли он високосным, и выводит результат в консоль.");
        if (year >= 1584 && ((year % 4 == 0 && year % 100 != 0) || (year % 400 == 0))) {
            System.out.println(year + " високосный год");
        } else {
            System.out.println(year + " не високосный год");
        }
    }

    public static void defineApplicationVersionForUser(int clientOS, int clientDeviceYear) {
        System.out.println("2задание - Вывести в консоль сообщение, какую версию приложения (обычную или облегченную) и для какой ОС (Android или iOS) установить пользователю");
        int currentYear = LocalDate.now().getYear();;
        if (clientDeviceYear > currentYear && clientOS == 0) {
            System.out.println("Установите  облегченную версию приложения для iOS по ссылке");
        } else if (clientDeviceYear <= currentYear && clientOS == 0) {
            System.out.println("Установите версию приложения для iOS по ссылке");
        } else if (clientDeviceYear > currentYear && clientOS == 1) {
            System.out.println("Установите облегченную версию приложения для Android по ссылке");
        } else {
            System.out.println("Установите версию приложения для Android по ссылке");
        }
    }

    public static int getDeliveryDays(int deliveryDistance) {
        System.out.println("3задание - Написать метод, который на вход принимает дистанцию и возвращает итоговое количество дней доставки");
        int deliveryDays = 1;
        if (deliveryDistance > 100)
            return 0;

        if (deliveryDistance >= 60 && deliveryDistance <= 100) {
            (deliveryDays) += 2;
        } else if (deliveryDistance >= 20 && deliveryDistance < 60) {
            (deliveryDays) += 1;
        }
        return deliveryDays;
    }

}
