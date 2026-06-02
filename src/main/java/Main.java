

public class Main {
    public static void main(String[] args) {
        BankAccount account = new BankAccount("Alice", 100.00);

        System.out.println("Initial account: " + account);

        account.deposit(50.00);
        System.out.println("After deposit: " + account);

        account.withdraw(30.00);
        System.out.println("After withdrawal: " + account);

        try {
            account.withdraw(200.00);
        } catch (IllegalArgumentException ex) {
            System.out.println("Withdrawal failed: " + ex.getMessage());
        }

        System.out.printf("Final balance for %s: %.2f%n", account.getOwner(), account.getBalance());
    }
}
