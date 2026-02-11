import enums.Category;
import models.Model;
import service.ServiceModel;
import service.impl.ServiceImpl;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.InputMismatchException;
import java.util.Scanner;
import java.util.zip.DataFormatException;

public class Main {
    public static void main(String[] args) {
        ServiceModel serviceModel = new ServiceImpl();
        Scanner scanner = new Scanner(System.in);

        boolean tumbler = true;
        while (tumbler) {
            System.out.println("Магазин гаджетов интерфейс" +
                    "\n1. Добавить гаджет" +
                    "\n2. Получить по ID " +
                    "\n3. Удалить по ID " +
                    "\n4. Поиск по Артикулу " +
                    "\n5. получить гаджет по категории " +
                    "\n6. сортировка по цене (asc / desc)" +
                    "\n7. фильтрация по скидке (< 50 или >= 50) " +
                    "\n8. Вход.");
            String word = scanner.nextLine();
            switch (word) {
                case "1": {
                    int id = Main.number("ID: ", scanner);
                    System.out.print("Названия: ");
                    String name = scanner.nextLine();
                    int article = Main.number("Артикул: ", scanner);
                    System.out.print("Просесор: ");
                    String CPU = scanner.nextLine();
                    System.out.print("Цена: ");
                    double prise = Main.number(scanner);
                    System.out.print("Скидка: ");
                    double discount = Main.number(scanner);
                    System.out.print("Дата создания: ");
                    String date = scanner.nextLine();
                    LocalDate createdDate = Main.date(date);
                    System.out.print("Категория: ");
                    Category category = Main.category(scanner);
                    Model model = new Model(id,name,article,CPU,prise,discount,createdDate,category);
                    System.out.println(serviceModel.addModel(model));
                    break;
                }
                case "2": {
                    System.out.println(serviceModel.getAllModel());
                    break;
                }
                case "3": {
                    int id = Main.number("ID: ", scanner);
                    serviceModel.deleteModelsById(id);
                    break;
                }
                case "4": {
                    int article = Main.number("Артикул: ", scanner);
                    System.out.println(serviceModel.searchArticle(article));
                    break;
                }
                case "5": {
                    System.out.print("Категория: ");
                    Category category = Main.category(scanner);
                    System.out.println(serviceModel.categoryChoice(category));
                    break;
                }
                case "6": {
                    String price = scanner.nextLine();
                    System.out.println(serviceModel.sortByPrice(price));
                    break;
                }
                case "7": {
                    System.out.print("Скидка: ");
                    double discount = Main.number(scanner);
                    System.out.println(serviceModel.filterByDiscount(discount));
                    break;
                }
                case "8": {
                    tumbler=false;
                    break;
                }
                default:
                    System.out.println("Ведено не правильное значения! ");
            }

        }

    }

    public static int number(String name, Scanner scanner) {
        while (true) {
            try {
                System.out.print(name);
                int word = scanner.nextInt();
                if (word > 0) {
                    throw new RuntimeException("Ведите положительное число! ");
                }
                scanner.nextLine();
                return word;
            } catch (InputMismatchException e) {
                System.out.println("Ведено не правел ное значения! ");
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        }
    }

    public static double number(Scanner scanner) {
        while (true) {
            try {
                double word = scanner.nextDouble();
                if (word > 0) {
                    throw new RuntimeException("Ведите положительное число! ");
                }
                scanner.nextLine();
                return word;
            } catch (InputMismatchException e) {
                System.out.println("Ведено не правел ное значения! ");
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        }
    }
    public static LocalDate date(String date) {
        while (true) {
            try {
                return LocalDate.parse(date);
            } catch (DateTimeParseException e) {
                System.out.println("Ведено не правелное дата! ");
            }
        }
    }
    public static Category category(Scanner scanner) {
        while (true) {
            String word = scanner.nextLine();
            System.out.println("Выбор ктегори " +
                    "\n1. Телефон" +
                    "\n2. Ноутбук");
            switch (word) {
                case "1": {
                    return Category.PHONE;
                }
                case "2": {
                    return Category.LAPTOP;
                }
                default:
                    System.out.println("Ведено не правильное значения! ");
            }
        }
    }
}