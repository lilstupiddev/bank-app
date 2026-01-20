package ua.university;

public class BankAccount { // 1


    // 2
    private double balance;
    private final String accountNumber;

    // 3
    public BankAccount(String accountNumber, double initialBalance){
        if (initialBalance < 0) {
            System.out.println("Неправильно заданий баланс");
            initialBalance = 100; // нехай він буде сто
        }
        this.accountNumber = accountNumber;
        this.balance = initialBalance;
    }



    //4

    public void deposit(double amount) {
        if (amount < 0) {
            System.out.println("Неправильно заданий депозит");
            amount = 0;
        }
        balance = balance + amount;
    }

    public void withdraw(double amount) {
        if (amount < 0 ||  amount > balance) {
            System.out.println("Неправильно задана сума (від'ємна або більша за баланс)");
            amount = 0;
        }

        balance = balance - amount;
    }

    public double getBalance() {
        return balance;
    }




}
