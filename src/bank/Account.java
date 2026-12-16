package bank;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class Account {

    private static final BigDecimal INTEREST_RATE = new BigDecimal("0.145");
    private static final BigDecimal SAVINGS_RATE = new BigDecimal("0.03");
    private static final BigDecimal RICH_THRESHOLD = new BigDecimal("10000");
    private static final BigDecimal MONTHS = new BigDecimal("12");

    private final Client client;
    private BigDecimal balance;
    private final BigDecimal debtLimit;
    private final String accountNumber;
    private static int accountNumberCounter = 1;
    private int transactionCount;

    public Account(Client client, BigDecimal debtLimit) {
        if (client == null) {
            throw new IllegalArgumentException("Client not exist");
        }
        this.client = client;
        this.balance = new BigDecimal("0.00");
        if (debtLimit == null || debtLimit.signum() < 0) {
            throw new IllegalArgumentException("Debt limit cannot be null or enter with minus");
        }
        this.debtLimit = debtLimit;
        this.accountNumber = generateAccountNumber(accountNumberCounter);
        accountNumberCounter++;
        client.addAccount(this);
    }

    public void deposit(BigDecimal b) {
        validateAmount(b);
        balance = balance.add(b.setScale(2));
        transactionCount++;
    }

    public boolean withdraw(BigDecimal b) {
        validateAmount(b);
        BigDecimal amount = b.setScale(2);
        if (balance.subtract(amount).compareTo(debtLimit.negate()) >= 0) {
            balance = balance.subtract(amount);
            transactionCount++;
            return true;
        }
        return false;

    }

    public BigDecimal interestCalculation() {
        BigDecimal rate;
        if (balance.signum() < 0) {
            rate = INTEREST_RATE;
        } else if (balance.compareTo(RICH_THRESHOLD) > 0) {
            rate = SAVINGS_RATE;
        } else {
            return BigDecimal.ZERO;
        }
        BigDecimal interest = balance.multiply(rate).divide(MONTHS, 2, RoundingMode.HALF_UP);
        balance = balance.add(interest);
        return interest;
    }

    private void validateAmount(BigDecimal b) {
        if (b == null) {
            throw new IllegalArgumentException("Amount cannot be null");
        }
        if (b.signum() <= 0) {
            throw new IllegalArgumentException("Amount must be greater than 0. Entered: " + b);
        }
        if (b.stripTrailingZeros().scale() > 2) {
            throw new IllegalArgumentException("Max 2 decimal places. Entered: " + b);
        }
    }

    public boolean transferTo(Account account, BigDecimal amount) {
        if (account == null) {
            throw new IllegalArgumentException("Target account does not exist");
        }
        if (this == account) {
            throw new IllegalArgumentException("Source and target account cannot be the same");
        }
        if (withdraw(amount)) {
            account.deposit(amount);
            return true;
        }
        return false;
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

    private static String generateAccountNumber(int counter) {
        return "61 1090 1014 0000 0000 0000 %04d".formatted(counter);
    }

    public int getTransactionCount() {
        return transactionCount;
    }

    @Override
    public String toString() {
        return client + " " + balance + " " + maskAccountNumber();
    }
}
