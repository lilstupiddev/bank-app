package ua.university;

public class Main {
    public static void main(String[] args) {

        BankAccount account = new BankAccount("31231312321", -100);

        System.out.println("Поточний баланс: " + account.getBalance());

        // Коректне поповнення
        account.deposit(-200);
        System.out.println("Баланс після поповнення: " + account.getBalance());

        account.withdraw(200);
        System.out.println("Баланс після зняття: " + account.getBalance());




//        int[] masiv = [1,2,3,4,5];
//        System.out.println("Мінімум: " + ArrayStat.findMin(masiv));
//        System.out.println("Максимум: " + ArrayStat.findMax(masiv));
//        System.out.println("Середнє: " + ArrayStat.calculateAvg(masiv));


    }
}
