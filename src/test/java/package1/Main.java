package package1;

public class Main {
    public static void main(String[] args) {
        Product apple = new Product("Яблоко", 50.0);
        Product bread = new Product("Хлеб", 40.0);
        Product milk = new Product("Молоко", 80.0);
        Product cheese = new Product("Сыр", 250.0);

        Cart2 cart2 = new Cart2();

        cart2.addProduct(apple, 3);
        cart2.addProduct(bread, 1);
        cart2.addProduct(milk, 2);
        cart2.addProduct(apple, 2);
        cart2.addProduct(cheese, 1);

        System.out.println("Общее количество товаров: " + cart2.getProductCount());
        System.out.println("Общая сумма: " + cart2.getTotalPrice());
    }
}
