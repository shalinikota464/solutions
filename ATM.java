

class ATM {

    private int accountNumber;
    private int pin;
    private double balance;

    ATM(int accountNumber, int pin, double balance) {
        this.accountNumber = accountNumber;
        this.pin = pin;
        this.balance = balance;
    }

    boolean verifyPIN(int enteredPIN) {
        return pin == enteredPIN;
    }

    void withdraw(int enteredPIN, double amount) {

        if (!verifyPIN(enteredPIN)) {
            System.out.println("Invalid PIN");
        } else if (amount <= 0) {
            System.out.println("Invalid withdrawal amount");
        } else if (amount > balance) {
            System.out.println("Insufficient balance");
        } else {
            balance -= amount;
            System.out.println("Withdrawal successful");
            System.out.println("Withdrawn Amount: " + amount);
        }
    }

    void balanceEnquiry(int enteredPIN) {

        if (verifyPIN(enteredPIN)) {
            System.out.println("Account Number: " + accountNumber);
            System.out.println("Available Balance: " + balance);
        } else {
            System.out.println("Invalid PIN");
        }
    }

    public static void main(String[] args) {

        ATM atm = new ATM(101, 1234, 20000);

        atm.withdraw(1234, 5000);
        atm.balanceEnquiry(1234);

        atm.withdraw(1111, 1000);
        atm.balanceEnquiry(1234);
    }
}