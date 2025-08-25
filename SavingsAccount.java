public class SavingsAccount {
    public double balance;
    public double interestRate;
    public String name;

    public double calcInterest(){
        double interest = balance*interestRate/12;
        return interest;    
    }

    public void deposit(int x) {
        balance += x;
    }

    public void displayCustomer(){
        System.out.println("Customer: " + name);
        System.out.println("Balance: " + balance);
        System.out.println("Rate: " + interestRate);
    }
    

    public static void main(String[] args) {
        
        SavingsAccount sa0001 = new SavingsAccount();
        sa0001.balance = 1000;
        sa0001.name = "Damien";
        sa0001.interestRate = 0.02;

        SavingsAccount sa0002 = new SavingsAccount();
        sa0002.balance = 2000;
        sa0002.name = "Bill";
    }
}