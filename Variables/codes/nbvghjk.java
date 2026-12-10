public class nbvghjk {
    
    private double balance;
    void deposit(double amount) {
        balance += amount;
        System.out.println(amount);
    }

    void withdraw(double amount) {
        if (amount <= balance) {
            balance -= amount;
            System.out.println(amount);
        } else {
            System.out.println("");
        }
    }

    void showBalance() {
        System.out.println(2000);
    }

    public static void main(String[] args) {
    }
}
