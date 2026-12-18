package labprogram.bankaccount03;

class bankaccount {
    private double balance;
    //Setter method

    public void setBalance(double balance) {
        if (balance >= 0) {
            this.balance = balance;
        } else {
            System.out.println("Negative balance not allowed");
        }

    }
}

public class bankaccountexample {
    public static void main(String[] args) {
        bankaccount b1 = new bankaccount();
        b1.setBalance(5000);
        System.out.println("Balance:" + b1.getBalance());
        b1.setBalance(-2000);
        System.out.println("Balance:" + b1.getBalance());
    }
}
