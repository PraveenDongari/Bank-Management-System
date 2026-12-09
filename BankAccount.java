import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Random;

public class BankAccount {

    private long accountNo;
    private String accountHolder;
    private int balance;
    private int pin;
    private long phoneNo;

    BankAccount(long accountNo, String accountHolder, int balance, int pin,Long phoneNo) {

        Random ran = new Random();

        this.accountNo = ran.nextLong(1000000000000000L, 9999999999999999L);

        // Check wheather the accontNo exist or not to avoid overlapping of accounts.

        this.accountHolder = accountHolder;
        this.balance = balance;
        this.pin = pin;
        this.phoneNo=phoneNo;
    }

    public void changeAccountHolder(String accountHolder) {
        this.accountHolder = accountHolder;
    }

    public void setBalance(int balance) {
        this.balance = balance;
    }

    public void setPin(int pin) {
        this.pin = pin;
    }

    public long getAccountNo() {
        return accountNo;
    }

    public String getAccountHolder() {
        return accountHolder;
    }

    public int getBalance() {
        return balance;
    }

    public int getPin() {
        return pin;
    }



    public static boolean con(String URL, String UNAME, String PASSWORD) {

        try {
            Connection con = DriverManager.getConnection(URL, UNAME, PASSWORD);
            if (con != null) {
                System.out.println("Connection established Successfully !");
                return true;
            }
            System.out.println("Connection not established 💀");
            return false;
        } catch (SQLException e) {
            System.out.println("URL is null");
        }

        return false;
    }

    public static void main(String[] args) {

        System.out.println(isLoaded());

        System.out.println(con("jdbc:mysql://localhost:3306/Bank", "root", "root"));

    }

    public static boolean isLoaded() {

        try {
            Class.forName("com.mysql.jdbc.Driver");
            return true;
        } catch (ClassNotFoundException e) {
            System.out.println("If class not found");
        } catch (ExceptionInInitializerError e) {
            System.out.println("If initialization failed by this method fails");
        } catch (LinkageError e) {
            System.out.println("The linkage fails");
        }
        return false;
    }

    public void add() {

    }

    public int checkBalance() {
        return 0;
    }

    public int deposite(int amount) {
        return 0;
    }

    public int withdraw(int amount) {
        return 0;
    }

    public BankAccount getDetails() {
        return null;
    }

    public boolean changePin(int pin) {
        return false;
    }

    public boolean deleteAccount() {
        return false;
    }

    public String changeAccountHolder() {
        return null;
    }

}