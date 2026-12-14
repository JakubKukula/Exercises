package bank;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.regex.Pattern;

public class Client {

    private static final int[] WEIGHT_PESEL = {1, 3, 7, 9, 1, 3, 7, 9, 1, 3};

    private String fullName;
    private final String pesel;
    private String address;

    private List<Account> accountList = new ArrayList<>();
    private static final Set<String> pesels = new HashSet<>();

    public Client(String fullName, String pesel, String address) {
        setFullName(fullName);
        if (!isPeselValid(pesel) || !pesels.add(pesel)) {
            throw new IllegalArgumentException("Wrong pesel");
        }
        this.pesel = pesel;
        if (address == null || address.isBlank()){
            throw new IllegalArgumentException("Address cannot be null or empty");
        }
        this.address = address;
    }

    void addAccount(Account account) {
        if (account == null) {
            throw new IllegalArgumentException("Account cannot be null");
        }
        if (account.getClient() != this) {
            throw new IllegalArgumentException("This account belong to another client");
        }
        if (accountList.contains(account)) {
            return;
        }
        accountList.add(account);
    }

    public Account findRichestAccount() {
        if (accountList.isEmpty()) {
            throw new IllegalStateException("You don't have any accounts");
        }
        Account result = accountList.getFirst();
        for (Account account : accountList) {
            if (result.getBalance().compareTo(account.getBalance()) < 0) {
                result = account;
            }
        }
        return result;
    }

    public Account findAccountWithMostTransactions() {
        if (accountList.isEmpty()) {
            throw new IllegalStateException("You don't have any accounts");
        }
        Account result = accountList.getFirst();
        for (Account account : accountList) {
            if (result.getTransactionCount() < account.getTransactionCount()) {
                result = account;
            }
        }
        return result;
    }

    public List<Account> findAccountWithNegativeBalance() {
        List<Account> result = new ArrayList<>();
        for (Account account : accountList) {
            if (account.getBalance().signum() < 0) {
                result.add(account);
            }
        }
        return result;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        if (fullName == null || fullName.isBlank()){
            throw new IllegalArgumentException("Full name cannot be null or empty");
        }
        Pattern pattern = Pattern.compile("\\p{Lu}\\p{Ll}+ \\p{Lu}\\p{Ll}+(( |-)\\p{Lu}\\p{Ll}+)?");
        if (!pattern.matcher(fullName).matches()) {
            throw new IllegalArgumentException("Wrong name entered");
        }
        this.fullName = fullName;
    }

    public String getPesel() {
        return pesel.substring(0, 6) + "*".repeat(5);
    }

    public boolean isPeselValid(String pesel) {
        if (pesel == null || !pesel.matches("\\d{2}\\d{2}(0[1-9]|[12]\\d|3[01])\\d{5}")) {
            return false;
        }
        int sum = 0;
        for (int i = 0; i < WEIGHT_PESEL.length; i++) {
            int number = pesel.charAt(i) - '0';
            sum += WEIGHT_PESEL[i] * number;
        }
        int controlNumber = (10 - (sum % 10)) % 10;
        int lastDigit = pesel.charAt(10) - '0';
        return controlNumber == lastDigit;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public List<Account> getAccountList() {
        return new ArrayList<>(accountList);
    }

    @Override
    public String toString() {
        return fullName + " " + address;
    }
}
