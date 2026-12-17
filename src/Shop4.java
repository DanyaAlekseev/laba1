import java.util.Scanner;

public class Shop4 {
    public static void main(String[] args) {
        String[] products = {"iphone 18 pro max burgundi", "ipad", "macbook"};
        double[] prices = {1199.0, 899.0, 1999.0};
        int[] stock = {10, 5, 2};
        double balance = 3000.0;
        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.println("\n1. Список товаров");
            System.out.println("2. Купить товар");
            System.out.println("3. Показать баланс");
            System.out.println("4. Пополнить баланс");
            System.out.println("0. Выход");
            System.out.print("Выберите пункт: ");
            if (!scanner.hasNextInt()) {
                scanner.next();
                System.out.println("Введите число.");
                continue;
            }
            int choice = scanner.nextInt();
            switch (choice) {
                case 1: {
                    for (int i = 0; i < products.length; i++) {
                        if (stock[i] == 0) {
                            continue;
                        }
                        System.out.println((i + 1) + ". " + products[i]
                                + " - " + prices[i] + " $, остаток: " + stock[i]);
                    }
                    break;
                }
                case 2: {
                    System.out.print("Номер товара: ");
                    if (!scanner.hasNextInt()) {
                        scanner.next();
                        System.out.println("Введите число.");
                        break;
                    }
                    int index = scanner.nextInt() - 1;
                    if (index < 0 || index >= products.length) {
                        System.out.println("Такого товара нет");
                    } else if (stock[index] == 0) {
                        System.out.println("Товара нет в наличии");
                    } else if (balance < prices[index]) {
                        System.out.println("Недостаточно долларов");
                    } else {
                        stock[index]--;
                        balance -= prices[index];
                        System.out.println("Куплено: " + products[index]);
                    }
                    break;
                }
                case 3: {
                    System.out.println("Баланс: " + balance + " $");
                    break;
                }
                case 4: {
                    int again;
                    do {
                        balance += 500;
                        System.out.println("Пополнено на 500$. Баланс: " + balance + " $");
                        System.out.print("Пополнить еще? 1 - да, 0 - нет: ");
                        again = scanner.nextInt();
                    } while (again == 1);
                    break;
                }
                case 0: {
                    System.out.println("пока");
                    scanner.close();
                    return;
                }
                default: {
                    System.out.println("Нет такого пункта");
                }
            }
        }
    }
}