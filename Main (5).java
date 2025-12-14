class BankAccount {
    private int accountNumber;
    private String accountHolderName;
    private double balance;

    public void setAccountNumber(int accountNumber) {
        this.accountNumber = accountNumber;
    }

    public void setAccountHolderName(String accountHolderName) {
        this.accountHolderName = accountHolderName;
    }

    public void setBalance(double balance) {
        if (balance < 0) {
            System.out.println("Error: Balance cannot be negative.");
        } else {
            this.balance = balance;
        }
    }

    public int getAccountNumber() {
        return accountNumber;
    }

    public String getAccountHolderName() {
        return accountHolderName;
    }

    public double getBalance() {
        return balance;
    }
}

public class Main {
    public static void main(String[] args) {
        BankAccount acc1 = new BankAccount();
        BankAccount acc2 = new BankAccount();
        BankAccount acc3 = new BankAccount();

        acc1.setAccountNumber(101);
        acc1.setAccountHolderName("Rahim");
        acc1.setBalance(5000);

        acc2.setAccountNumber(102);
        acc2.setAccountHolderName("Karim");
        acc2.setBalance(8000);

        acc3.setAccountNumber(103);
        acc3.setAccountHolderName("Ayesha");
        acc3.setBalance(-2000);

        System.out.println(acc1.getAccountNumber() + " " + acc1.getAccountHolderName() + " " + acc1.getBalance());
        System.out.println(acc2.getAccountNumber() + " " + acc2.getAccountHolderName() + " " + acc2.getBalance());
        System.out.println(acc3.getAccountNumber() + " " + acc3.getAccountHolderName() + " " + acc3.getBalance());
    }
}