package bank;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Main {
    static void main(String[] args) {
         /*
        Stworz krotki system bankowy oparty na klasie BigDecimal.
        Stworz klase Klient i Konto. Klient moze miec wiele kont. Konto powinno miec metody
        deposit(BigDecimal b) i withdraw(BigDecimal b).
        Przeprowadz symulacje wplacania i wyplacania pieniedzy.
        Dodaj swoje metody pozwalajace na ciekawe operacje na koncie np.:
        - naliczenie odsetek gdy stan konta jest ujemny,
        - dodanie odsetek gdy ktos ma duzo pieniedzy itp

        - Znajdz konto ktore ma najwiecej hajsu
        - Znajdz konto ktore miało najwiecej transakcji
        - Znajdz znajdz wszystkie konta z ujemnym balansem
     */

        Client zofia = new Client("Zofia Nowak", "45010101239", "Kraków");
        Account zofiaStandardAccount = new Account(zofia, new BigDecimal("0"));

        Client marek = new Client("Marek Dolas", "82031504564", "Chrząszczyżewoszyce");
        Account marekStandardAccount = new Account(marek, new BigDecimal("2000"));

        Client kasia = new Client("Katarzyna Ostaszewska", "90072007898", "Warszawa");
        Account kasiaStandardAccount = new Account(kasia, new BigDecimal("500"));
        Account kasiaSavingAccount = new Account(kasia, new BigDecimal("0"));

        List<Client> clientList = new ArrayList<>(Arrays.asList(zofia, marek, kasia));

        zofiaStandardAccount.deposit(new BigDecimal("9500"));

        boolean zofiaPassedThreshold = false;

        for (int month = 1; month <= 12; month++) {
            System.out.println("-- Month: " + month + " --");
            zofiaStandardAccount.deposit(new BigDecimal("3200")); // emerytura
            withdrawOrReport(zofiaStandardAccount, new BigDecimal("2900")); // wydatki

            marekStandardAccount.deposit(new BigDecimal("5000")); // zarobki
            withdrawOrReport(marekStandardAccount, new BigDecimal("5600")); // wydatki

            kasiaStandardAccount.deposit(new BigDecimal("6000")); // zarobki
            withdrawOrReport(kasiaStandardAccount, new BigDecimal("4000")); // wydatki
            if (!kasiaStandardAccount.transferTo(kasiaSavingAccount, new BigDecimal("1500"))) {
                System.out.println("Transfer failed in month: " + month);
            }

            if (month == 7) {
                if (!marekStandardAccount.withdraw(new BigDecimal("1500"))) {
                    System.out.println("Marek doesn't have enough money for a TV in month: " + month);
                } else {
                    System.out.println("Marek bought a TV in month: " + month);
                }
            }

            for (Client client : clientList) {
                for (Account account : client.getAccountList()) {
                    BigDecimal interest = account.interestCalculation();
                    if (account.getClient() == zofia && interest.signum() > 0 && !zofiaPassedThreshold) {
                        System.out.println("Month " + month + ": Zofia passed the savings threshold, interest added: " +
                                interest);
                        zofiaPassedThreshold = true;
                    }
                    System.out.println(account);
                }
            }
            System.out.println();
        }

        Account richestAccount = null;
        for (Client client : clientList) {
            if (client.getAccountList().isEmpty()) {
                continue;
            }
            Account account = client.findRichestAccount();
            if (richestAccount == null || account.getBalance().compareTo(richestAccount.getBalance()) > 0) {
                richestAccount = account;
            }
        }
        System.out.println("Richest account: " + richestAccount);
        System.out.println();

        Account mostTransactions = null;
        for (Client client : clientList) {
            if (client.getAccountList().isEmpty()) {
                continue;
            }
            Account account = client.findAccountWithMostTransactions();
            if (mostTransactions == null || account.getTransactionCount() > mostTransactions.getTransactionCount()) {
                mostTransactions = account;
            }
        }
        System.out.println("Account with most transactions: " + mostTransactions);
        System.out.println();

        List<Account> accountsWithNegativeBalance = new ArrayList<>();
        for (Client client : clientList) {
            accountsWithNegativeBalance.addAll(client.findAccountWithNegativeBalance());
        }
        if (accountsWithNegativeBalance.isEmpty()){
            System.out.println("Is: " + accountsWithNegativeBalance.size() + " accounts with negative balance");
        }
        System.out.println(accountsWithNegativeBalance);

    }

    private static void withdrawOrReport(Account account, BigDecimal amount) {
        if (!account.withdraw(amount)) {
            System.out.println(account.getClient().getFullName() + ": does have enough money to withdraw");
        }
    }
}
