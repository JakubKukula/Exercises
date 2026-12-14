package bank;

import java.math.BigDecimal;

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

        // ===== CZĘŚĆ 1: działa bez wywalania programu =====
        Client jan = new Client("Jan Maria Kowalski", "90010112349", "Warszawa");
        Account a1 = new Account(jan, new BigDecimal("500"));
        Account a2 = new Account(jan, new BigDecimal("1000"));
        Account a3 = new Account(jan, new BigDecimal("0"));

        System.out.println(jan.getAccountList().size());          // POWINNO: 3
        System.out.println(a1.getAccountNumber());                // POWINNO: ...0000
        System.out.println(a1.maskAccountNumber());               // POWINNO: ** **** ... 0000

        a1.deposit(new BigDecimal("1000.00"));
        System.out.println(a1.getBalance());                      // POWINNO: 1000.00
        a1.withdraw(new BigDecimal("1500"));                      // dokładnie do limitu debetu
        System.out.println(a1.getBalance());                      // POWINNO: -500.00
        a1.withdraw(new BigDecimal("0.01"));                      // 1 grosz ponad limit
        System.out.println(a1.getBalance());                      // POWINNO: -500.00 (odmowa)
        System.out.println(a1.getTransactionCount());             // POWINNO: 2

        a2.deposit(new BigDecimal("2000"));
        a2.interestCalculation();
        System.out.println(a2.getBalance());                      // POWINNO: więcej niż 2000 (bogaty dostaje odsetki)
        a1.interestCalculation();
        System.out.println(a1.getBalance());                      // POWINNO: większy dług niż -500 (np. -572.50)

        //a3.deposit(new BigDecimal("0.001"));                      // pół grosza?
        System.out.println(a3.getBalance());                      // POWINNO: 0 (odmowa) albo zaokrąglone do 2 miejsc

        System.out.println(jan.findRichestAccount().getAccountNumber());              // POWINNO: ...0001
        System.out.println(jan.findAccountWithMostTransactions().getAccountNumber()); // POWINNO: ...0000
        System.out.println(jan.findAccountWithNegativeBalance().size());              // POWINNO: 1

        System.out.println(jan.getPesel());                       // POWINNO: 11 znaków
        System.out.println(jan.getPesel().length());              // POWINNO: 11
        System.out.println(jan);                                  // POWINNO: czytelnie, ze spacją
        System.out.println(a1);                                   // POWINNO: numer konta + saldo z 2 miejscami

        Client anna = new Client("Anna Maria Nowak", "85122405676", "Kraków");
        Account neg = new Account(anna, new BigDecimal("500"));                  // ujemny limit debetu?!
        neg.deposit(new BigDecimal("100"));
        neg.withdraw(new BigDecimal("10"));
        System.out.println(neg.getBalance());                     // POWINNO: 90 albo wyjątek już w konstruktorze

        System.out.println(new BigDecimal("100").equals(new BigDecimal("100.00")));    // przewidź, zanim uruchomisz!
        System.out.println(new BigDecimal("100").compareTo(new BigDecimal("100.00"))); // przewidź!

        Client ewa = new Client("Ewa Maria Lis", "99999999994", null); // miesiąc 99, adres null
        System.out.println(ewa);                                  // POWINNO: nie dać się utworzyć

// ===== CZĘŚĆ 2: wyjątki — odkomentowuj PO JEDNEJ linii (każda zatrzymuje program) =====
// new Client("Jan Kowalski", "02211507897", "Gdańsk");          // POWINNO: działać
// new Client("Łukasz Maria Żak", "02211507897", "Łódź");         // POWINNO: działać
// new Client("Jan Maria Kowalski", "90010112349", "Warszawa");   // POWINNO: wyjątek (duplikat PESEL)
// new Client(null, "77031509121", "Poznań");                     // POWINNO: IllegalArgumentException, nie NPE
// new Account(jan, "abc");                                       // POWINNO: Twój czytelny komunikat
// a1.withdraw(new BigDecimal("-5"));                             // POWINNO: wyjątek
// a1.deposit(null);                                              // POWINNO: wyjątek
// new Account(null, "100");                                      // POWINNO: wyjątek
    }
}
