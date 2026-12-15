

class yuvatarayala {
    private double balance;

    yuvatarayala(double balance) {
        this.balance = balance;
    }

    void deposit(double amount) {
        balance += amount;
        System.out.println(amount);
    }

    void withdraw(double amount) {
        if (amount <= balance) {
            balance -= amount;
            System.out.println(amount);
        } else {
            System.out.println("Insufficient balance");
        }
    }

    void showBalance() {
        System.out.println(balance);
    }

    public static void main(String[] args) {
        yuvatarayala acc = new yuvatarayala(5000);
        acc.deposit(2000);
        acc.withdraw(3000);
        acc.showBalance();
    }
}
