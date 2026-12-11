package banking;

public class Main {
    public static void main(String[] args) {
        // 1. Create first account using parameterised constructor
        BankAccount account1 = new BankAccount("ACC-1001", "Amina Mwangi", "Savings", 15000.00);

        // 2. Create second account using default constructor and populate via setters
        BankAccount account2 = new BankAccount();
        account2.setAccountNumber("ACC-1002");
        account2.setAccountHolder("Brian Ochieng");
        account2.setAccountType("Current");

        System.out.println("--- INITIAL ACCOUNT DETAILS ---");
        account1.displayAccountDetails();
        account2.displayAccountDetails();

        // 3. Access account information using getters
        System.out.println("--- ACCESSING DATA VIA GETTERS ---");
        System.out.println("Holder: " + account1.getAccountHolder()
                + " | Account No: " + account1.getAccountNumber()
                + " | Type: " + account1.getAccountType()
                + " | Balance: " + account1.getBalance());

        // 4. Demonstrate valid deposits and withdrawals
        System.out.println("\n--- VALID TRANSACTIONS ---");
        account1.deposit(5000.00);
        account1.withdraw(3200.00);

        account2.deposit(12000.00);
        account2.withdraw(4500.00);

        // 5. Demonstrate handling invalid transactions and invalid attribute updates
        System.out.println("\n--- INVALID TRANSACTIONS & VALIDATION TESTS ---");
        account1.deposit(-1000.00);        // Invalid: negative deposit
        account1.withdraw(0.00);           // Invalid: zero withdrawal
        account1.withdraw(50000.00);       // Invalid: exceeds available balance
        account2.setAccountHolder("");     // Invalid: empty account holder
        account2.setAccountNumber("   ");  // Invalid: blank account number

        System.out.println("\n--- FINAL ACCOUNT DETAILS ---");
        account1.displayAccountDetails();
        account2.displayAccountDetails();
    }
}
