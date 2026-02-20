package lab_10;
import java.util.ArrayList;

public class Customer2 {
    private String firstName;
    private String lastName;
    private ArrayList<Account> acct;

    public Customer2() {
        acct = new ArrayList<>();
    }

    public Customer2(String firstName, String lastName) {
        this.firstName = firstName;
        this.lastName = lastName;
        acct = new ArrayList<>();
    }

    public void addAccount(Account acct) {
        this.acct.add(acct);
    }

    public Account getAccount(int index) {
        return acct.get(index);
    }

    public int getNumOfAccount() {
        return acct.size();
    }

    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }

    @Override
    public String toString() {
        return firstName + " " + lastName + " has " + acct.size() + " accounts.";
    }
}