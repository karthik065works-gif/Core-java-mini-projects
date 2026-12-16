package MiniProjects;

class bankAccount{
    private int accountNumber;
    private String holderName;
    private String accountType;
    private double balance;

    public bankAccount(int accountNumber, String holderName) {
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.accountType = "SAVINGS";
        this.balance = 1000.00;
    }

    public bankAccount(int accountNumber, String holderName, String accountType, double balance) {
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.accountType = accountType;
        this.balance = balance;
    }

    public int getAccountNumber() {
        return accountNumber;
    }

    public String getHolderName() {
        return holderName;
    }

    public String getAccountType() {
        return accountType;
    }

    public double getBalance() {
        return balance;
    }

    public void setHolderName(String holderName) {
        if(holderName.equals(" ")){
            System.out.println("Please enter Valid Names!!");
        }
        this.holderName = holderName;
    }
    public boolean deposit(double amt){
        if(amt < 0 || amt > 10000){
            return false;
        }else{
            amt += this.balance;
            return true;
        }
    }
    public boolean withdrawal(double amt){
        if(amt < 0 || amt > this.balance){
            return false;
        }else{
            this.balance -= amt;
            return true;
        }
    }

    public void setAccountType(String accountType) {
        this.accountType = accountType;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }
}
public class bankSim {
    public static void main(String[] args) {
        bankAccount b1 = new bankAccount(90119818,"KARTHIK S");
        bankAccount b2 = new bankAccount(90119819,"Google","CURRENT",1000000.00);
        bankAccount b3 = new bankAccount(90118911,"Santhoshkumar");
        b1.getBalance();
        boolean depositStatus = b1.deposit(200);
        if(depositStatus){
            System.out.println("Deposit successfull");
            System.out.println("Available funds:" + b1.getBalance());
        }else{
            System.out.println("Deposit failed retry");
        }
        boolean withdrawal = b1.withdrawal(30000);
        if(withdrawal){
            System.out.println("Withdrawal Suceess");
            System.out.println("Available Funds:" + b1.getBalance());
        }else{
            System.out.println("Withdrawal failed retry");
        }

    }

}
