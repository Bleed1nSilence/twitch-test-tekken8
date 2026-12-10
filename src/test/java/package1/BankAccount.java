package package1;

public class BankAccount {
    private String ownerName;
    private double balance;

    public String getOwnerName() {
        return ownerName;
    }

    public void setOwnerName(String ownerName) {
        this.ownerName = ownerName;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        if (balance < 0) {
            System.out.println("Баланс не может быть отрицательным");
            return;
        }
        this.balance = balance;
    }

    public static void main(String[] args) {
        BankAccount account = new BankAccount();
        account.setOwnerName("Иван");
        account.setBalance(1000);
        System.out.println("Баланс после установки 1000: " + account.getBalance());

        account.setBalance(-500);
        System.out.println("Итоговый баланс: " + account.getBalance());
    }
}
