package course.java.pl.big.numbers.bank;

import java.math.BigDecimal;

public class Account {

    private static final BigDecimal INTEREST_RATE = new BigDecimal("0.145");

    private final Client client;
    private BigDecimal balance;
    private BigDecimal debtLimit;
    private final String accountNumber;
    private static int accountNumberCounter;
    private int transactionCount;

    public Account(Client client, String debtLimit) {
        if (client == null) {
            throw new IllegalArgumentException("Client not exist");
        }
        this.client = client;
        this.balance = new BigDecimal("0");
        this.debtLimit = new BigDecimal(debtLimit);
        this.accountNumber = setAccountNumber(accountNumberCounter);
        accountNumberCounter++;
        client.addAccount(this);
    }

    public void deposit(BigDecimal b) {
        if (isValidAmount(b)) {
            balance = balance.add(b);
            transactionCount++;
            System.out.println("Deposit success");
        }
    }

    public void withdraw(BigDecimal b) {
        if (isValidAmount(b) && balance.subtract(b).compareTo(debtLimit.negate()) >= 0) {
            balance = balance.subtract(b);
            transactionCount++;
            System.out.println("Withdraw success");
        } else {
            System.out.println("Not enough money in your account");
        }
    }

    public void interestCalculation() {
        BigDecimal interest = balance.multiply(INTEREST_RATE);
        balance = balance.subtract(interest);
    }

    public boolean isValidAmount(BigDecimal b) {
        if (b == null) {
            throw new IllegalArgumentException("Amount cannot be null");
        }
        if (b.signum() <= 0) {
            throw new IllegalArgumentException("Amount must be greater than 0. Entered: " + b);
        }
        return true;
    }

    public Client getClient() {
        return client;
    }

    public BigDecimal getBalance() {
        return balance;
    }

    public BigDecimal getDebtLimit() {
        return debtLimit;
    }

    public String maskAccountNumber() {
        return "** **** **** **** **** **** " + accountNumber.substring(accountNumber.length() - 4);
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public String setAccountNumber(int counter) {
        return "61 1090 1014 0000 0000 0000 %04d".formatted(counter);
    }

    public int getTransactionCount() {
        return transactionCount;
    }

    @Override
    public String toString() {
        return client + " " + balance;
    }
}
