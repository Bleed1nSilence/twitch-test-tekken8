package package1;

public class Visitor {
    private static int totalVisitors = 0;

    public Visitor() {
        totalVisitors++;
    }

    public static int getTotalVisitors() {
        return totalVisitors;
    }

    public static void main(String[] args) {
        Visitor v1 = new Visitor();
        System.out.println("После 1-го посетителя: " + Visitor.getTotalVisitors());

        Visitor v2 = new Visitor();
        System.out.println("После 2-го посетителя: " + Visitor.getTotalVisitors());

        Visitor v3 = new Visitor();
        System.out.println("После 3-го посетителя: " + Visitor.getTotalVisitors());

        Visitor v4 = new Visitor();
        System.out.println("После 4-го посетителя: " + Visitor.getTotalVisitors());

        Visitor v5 = new Visitor();
        System.out.println("После 5-го посетителя: " + Visitor.getTotalVisitors());

        // Значение одинаковое при вызове через любой объект - потому что totalVisitors - это статичная переменная.
        // Она принадлежит не объекту, а всему классу Visitor. Все объекты видят одну и ту же переменную,
        // поэтому v1.getTotalVisitors(), v2.getTotalVisitors()
        // и Visitor.getTotalVisitors() возвращают одно и то же значение.

        System.out.println("Через v1: " + v1.getTotalVisitors());
        System.out.println("Через v5: " + v5.getTotalVisitors());
    }
}
