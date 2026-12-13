public class Encapsulation {
    public static void main(String[] args) {

        Account acc = new Account();
        acc.setPassword("mySecret123");
        acc.setPin(1234);
        acc.setAccountNumber(987654321);
        acc.depositeMoney(1000);
        
        System.out.println("Account Number: " + acc.getAccountNumber());
        System.out.println("Password: " + acc.getPassword());
        System.out.println("PIN: " + acc.getPin());
        acc.displayBalance();
        
        acc.withdrawMoney(200);
        acc.displayBalance();
}
}
class Account{
     String name;
    private String password;
    private int  AccountNumber;  
    private int pin;
    private int balance;

    void setPassword(String password) {
        this.password = password;
    }
    String getPassword() {
        return password;    
    }
    void setPin(int pin) {
        this.pin = pin;
    }
    int getPin() {
        return pin; 
    }

    void depositeMoney(int amount) {
        balance += amount;
    }
    void withdrawMoney(int amount) {
        if(amount > balance) {
            System.out.println("Insufficient balance");
        } else {    
        balance -= amount;
        }
    }
    void displayBalance() {
        System.out.println("Balance: " + balance);
    }   
    void setAccountNumber(int accountNumber) {
        this.AccountNumber = accountNumber;
    }
    int getAccountNumber() { 
        return AccountNumber;
    }   
}