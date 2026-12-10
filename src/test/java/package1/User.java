package package1;

public class User {
    private String firstName;
    private String lastName;
    private Integer age;

    public User() {

    }

    public User(String firstName, String lastName, Integer age) {
        this.firstName = firstName.trim();
        this.lastName = lastName;
        this.age = age;
    }

    public static int randomNumber() {
        return (int) (Math.random() * (65 - 18 + 1)) + 18;
    }

    public void greet() {
        System.out.println("Меня зовут " + getFirstName() + " " + getLastName() + ", мой возраст: " + getAge());
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        if (firstName.length() >= 2 && firstName.length() <= 50) {
            this.firstName = firstName;
        } else {
            System.out.println("Ваше имя невалидно");
        }
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        if (age >= 18 && age <= 65) {
            this.age = age;
        } else {
            System.out.println("Ваш возраст не подходит для нашего сервиса");
        }
    }

    public static void main(String[] args) {
        // User user1 = new User();
        // user1.setFirstName("Иван");
        // user1.setLastName("Петров");
        // user1.setAge(26);
        // user1.greet();

        User user1 = new User("Иван", "Петров", 26);
        User user2 = new User("Мария", "Сидорова", 30);
        User user3 = new User("Алексей", "Козлов", 22);

        user1.greet();
        user2.greet();
        user3.greet();
    }
}
