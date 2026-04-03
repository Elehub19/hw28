import java.util.Arrays;
import java.util.Objects;

public class Main {
    public static void main(String[] args) {
        System.out.println("Товары: ");
        Product p1 = new Product (1, "Ноутбук", 50000, "Электроника");
        Product p2 = new Product (2, "Компьютер", 40000, "Электроника");
        Product p3 = new Product (1, "Планшет", 25000, "Гаджеты");

        System.out.println(p1);
        System.out.println(p2);
        System.out.println(p3);

        System.out.println("Сравнение товаров: ");
        System.out.println("p1.eguais(p2): " + p1.equals(p2));
        System.out.println("p1.eguais(p3): " + p1.equals(p3));
        System.out.println("p2.eguais(p3): " + p2.equals(p3));

//тестирование заказов
        System.out.println("Заказы: ");
        Product[] basket1 = {p1, p2};
        Product[] basket2 = {p1, p3};
        Product[] basket3 = {p2, p3};


        Order order1 = new Order("Александр Петров", basket1);
        Order order2 = new Order("Александр Петров", basket2);
        Order order3 = new Order("Мария Иванова", basket3);

        System.out.println(order1);
        System.out.println(order2);
        System.out.println(order3);

        System.out.println("Сравнение заказов: ");
        System.out.println("order1.equals(order2): " + order1.equals(order2));
        System.out.println("order1.equals(order3): " + order1.equals(order3));
        System.out.println("order1.equals(order2): " + order1.equals(order3));
    }
}
