import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        checkLeapYear(2020);
        checkVersionOS((short) 0, 2024);
        System.out.println(countDeliveryDays(85));
    }

    // Task 1
    public static void checkLeapYear(int year) {
        if ((year > 1584) && ((year % 400 == 0) || (year % 4 == 0 && year % 100 != 0))) {
            System.out.println(year + " год - високосный год");
        } else {
            System.out.println(year + " год - невисокосный год");
        }
    }

    // Task 2
    public static void checkVersionOS(short clientOS, int clientDeviceYear) {
        int currentYear = LocalDate.now().getYear();

        if (clientDeviceYear < currentYear) {
            switch (clientOS) {
                case 0:
                    System.out.println("Установите облегченную версию приложения для iOS по ссылке");
                    break;
                case 1:
                    System.out.println("Установите облегченную версию приложения для Android по ссылке");
                    break;
            }
        } else {
            switch (clientOS) {
                case 0:
                    System.out.println("Установите версию приложения для iOS по ссылке");
                    break;
                case 1:
                    System.out.println("Установите версию приложения для Android по ссылке");
                    break;
            }
        }
    }

    // Task 3
    public static int countDeliveryDays(int deliveryDistance) {
        if (deliveryDistance > 100) {
            System.out.println("Доставки нет");
            return -1;
        } else {
            int deliveryDays = 1;
            if (deliveryDistance > 60) {
                deliveryDays += 2;
            }
            else if (deliveryDistance > 20) {
                deliveryDays += 1;
            }
            return deliveryDays;
        }
    }

}