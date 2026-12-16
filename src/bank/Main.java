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
        Account zofiaStandartAccount = new Account(zofia, new BigDecimal("0"));

        Client marek = new Client("Marek Dolas", "82031504564", "Chrząszczyżewoszyce");
        Account marekStandardAccount = new Account(marek, new BigDecimal("2000"));

        Client kasia = new Client("Katarzyna Ostaszewska", "90072007898", "Warszawa");
        Account kasiaStandardAccount = new Account(kasia, new BigDecimal("500"));
        Account kasiaSavingAccount = new Account(kasia, new BigDecimal("0"));

        List<Client> clientList = new ArrayList<>(Arrays.asList(zofia, marek, kasia));

        zofiaStandartAccount.deposit(new BigDecimal("9500"));

        boolean zofiaPassedThreshold = false;

        for (int month = 1; month <= 12; month++) {
            System.out.println("-- Month: " + month + " --");
            zofiaStandartAccount.deposit(new BigDecimal("3200")); // emerytura
            zofiaStandartAccount.withdraw(new BigDecimal("2900")); // na życie

            marekStandardAccount.deposit(new BigDecimal("5000")); // zarobki
            marekStandardAccount.withdraw(new BigDecimal("5600")); // wydadki

            kasiaStandardAccount.deposit(new BigDecimal("6000")); // zarobki
            kasiaStandardAccount.withdraw(new BigDecimal("4000")); // wydadki
            if (!kasiaStandardAccount.transferTo(kasiaSavingAccount, new BigDecimal("1500"))) {
                System.out.println("Transfer failed in month: " + month);
            }

            if (month == 7) {
                if (!marekStandardAccount.withdraw(new BigDecimal("1500"))) {
                    System.out.println("Marek doesn't have enough money for TV in month: " + month);
                } else {
                    System.out.println("Marek bought a TV");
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



        }
    }
}
