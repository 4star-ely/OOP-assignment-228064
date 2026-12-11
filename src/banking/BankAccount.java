package banking;

public class BankAccount {
    private String accountNumber;
    private String accountHolder;
    private String accountType;
    private double balance;

    // 1. Default constructor
    public BankAccount() {
        this.accountNumber = "UNASSIGNED";
        this.accountHolder = "Unknown Holder";
        this.accountType = "Savings";
        this.balance = 0.0;
    }

    // 2. Parameterised constructor
    public BankAccount(String accountNumber, String accountHolder, String accountType, double initialBalance) {
        setAccountNumber(accountNumber);
        setAccountHolder(accountHolder);
        setAccountType(accountType);

        if (initialBalance >= 0) {
            this.balance = initialBalance;
        } else {
            System.out.println("Error: Initial balance cannot be negative. Setting balance to 0.0.");
            this.balance = 0.0;
        }
    }

    // 3. Getters
    public String getAccountNumber() {
        return accountNumber;
    }

    public String getAccountHolder() {
        return accountHolder;
    }

    public String getAccountType() {
        return accountType;
    }

    public double getBalance() {
        return balance;
    }

    // 4. Setters with validation (no setBalance() to protect account integrity)
    public void setAccountNumber(String accountNumber) {
        if (accountNumber != null && !accountNumber.trim().isEmpty()) {
            this.accountNumber = accountNumber.trim();
        } else {
            System.out.println("Error: Account number cannot be empty.");
            if (this.accountNumber == null) {
                this.accountNumber = "UNASSIGNED";
            }
        }
    }

    public void setAccountHolder(String accountHolder) {
        if (accountHolder != null && !accountHolder.trim().isEmpty()) {
            this.accountHolder = accountHolder.trim();
        } else {
            System.out.println("Error: Account holder name cannot be empty.");
            if (this.accountHolder == null) {
                this.accountHolder = "Unknown Holder";
            }
        }
    }

    public void setAccountType(String accountType) {
        if (accountType != null &&
                (accountType.equalsIgnoreCase("Savings") || accountType.equalsIgnoreCase("Current"))) {
            this.accountType = accountType.substring(0, 1).toUpperCase() + accountType.substring(1).toLowerCase();
        } else {
            System.out.println("Error: Account type must be 'Savings' or 'Current'. Defaulting to Savings.");
            if (this.accountType == null) {
                this.accountType = "Savings";
            }
        }
    }

    // 5. Deposit method
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.printf("Success: Deposited %.2f into account %s. New balance: %.2f%n",
                    amount, accountNumber, balance);
        } else {
            System.out.println("Transaction Failed: Deposit amount must be positive.");
        }
    }

    // 6. Withdraw method
    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Transaction Failed: Withdrawal amount must be positive.");
        } else if (amount > balance) {
            System.out.printf("Transaction Failed: Insufficient funds in %s (Requested: %.2f, Available: %.2f).%n",
                    accountNumber, amount, balance);
        } else {
            balance -= amount;
            System.out.printf("Success: Withdrew %.2f from account %s. Remaining balance: %.2f%n",
                    amount, accountNumber, balance);
        }
    }

    // 7. Display account details
    public void displayAccountDetails() {
        System.out.println("========================================");
        System.out.println("Account Number : " + accountNumber);
        System.out.println("Account Holder : " + accountHolder);
        System.out.println("Account Type   : " + accountType);
        System.out.printf("Balance        : %.2f%n", balance);
        System.out.println("========================================");
    }
}
