// Q19. Class Bank using multiple threads for concurrent deposit and withdrawal.
//      synchronized methods keep the account balance consistent.
class Bank {
    private double balance;

    Bank(double balance) {
        this.balance = balance;
    }

    synchronized void deposit(double amount) {
        balance += amount;
        System.out.println(Thread.currentThread().getName() + " deposited " + amount
                + " | Balance: " + balance);
    }

    synchronized void withdraw(double amount) {
        if (amount <= balance) {
            balance -= amount;
            System.out.println(Thread.currentThread().getName() + " withdrew " + amount
                    + " | Balance: " + balance);
        } else {
            System.out.println(Thread.currentThread().getName() + " tried to withdraw " + amount
                    + " but insufficient balance. | Balance: " + balance);
        }
    }

    synchronized double getBalance() {
        return balance;
    }
}

class DepositTask extends Thread {
    private Bank bank;

    DepositTask(Bank bank, String name) {
        super(name);
        this.bank = bank;
    }

    public void run() {
        for (int i = 0; i < 5; i++) {
            bank.deposit(1000);
            try { Thread.sleep(50); } catch (InterruptedException e) { }
        }
    }
}

class WithdrawTask extends Thread {
    private Bank bank;

    WithdrawTask(Bank bank, String name) {
        super(name);
        this.bank = bank;
    }

    public void run() {
        for (int i = 0; i < 5; i++) {
            bank.withdraw(700);
            try { Thread.sleep(50); } catch (InterruptedException e) { }
        }
    }
}

public class Assignment19 {
    public static void main(String[] args) throws InterruptedException {
        Bank bank = new Bank(2000);

        Thread t1 = new DepositTask(bank, "Depositor-1");
        Thread t2 = new DepositTask(bank, "Depositor-2");
        Thread t3 = new WithdrawTask(bank, "Withdrawer-1");
        Thread t4 = new WithdrawTask(bank, "Withdrawer-2");

        t1.start();
        t2.start();
        t3.start();
        t4.start();

        t1.join();
        t2.join();
        t3.join();
        t4.join();

        System.out.println("\nFinal balance = " + bank.getBalance());
    }
}
