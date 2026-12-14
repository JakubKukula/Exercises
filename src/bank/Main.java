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
        System.out.println("=== 1. KLIENCI ===");
        Client jan = new Client("Jan Kowalski", "77031509121", "Warszawa");
        Client lukasz = new Client("Łukasz Żak", "65041203450", "Łódź");
        Client anna = new Client("Anna Nowak-Wiśniewska", "02310501239", "Kraków");
        Client ola = new Client("Ola Maria Kot", "95123104566", "Gdańsk");
        System.out.println(jan);                                         // POWINNO: Jan Kowalski Warszawa
        System.out.println(lukasz);                                      // POWINNO: Łukasz Żak Łódź
        System.out.println(anna);                                        // POWINNO: Anna Nowak-Wiśniewska Kraków
        System.out.println(ola.getFullName());                           // POWINNO: Ola Maria Kot
        System.out.println(jan.getPesel());                              // POWINNO: 770315*****
        System.out.println(jan.getPesel().length());                     // POWINNO: 11
        System.out.println(jan.getAccountList().isEmpty());              // POWINNO: true
        System.out.println(jan.findAccountWithNegativeBalance().size()); // POWINNO: 0 (bez wyjątku!)

        System.out.println("=== 2. KONTA I NUMERY ===");
        Account j1 = new Account(jan, new BigDecimal("500"));
        Account j2 = new Account(jan, new BigDecimal("0"));
        Account j3 = new Account(jan, new BigDecimal("1000"));
        System.out.println(jan.getAccountList().size());                 // POWINNO: 3
        System.out.println(j1.getAccountNumber());                       // POWINNO: ...0000 0001
        System.out.println(j3.maskAccountNumber());                      // POWINNO: ** **** ... 0003
        System.out.println(j1.getBalance());                             // POWINNO: 0 (albo 0.00)
        System.out.println(j1.getClient() == jan);                       // POWINNO: true

        System.out.println("=== 3. WPŁATY ===");
        j1.deposit(new BigDecimal("100"));
        j1.deposit(new BigDecimal("0.01"));
        j1.deposit(new BigDecimal("10.50000"));
        System.out.println(j1.getBalance());                             // POWINNO: 110.51  (u Ciebie wyjdzie 110.51000 — patrz niżej)
        System.out.println(j1.getTransactionCount());                    // POWINNO: 3

        System.out.println("=== 4. WYPŁATY I DEBET ===");
        System.out.println(j1.withdraw(new BigDecimal("110.51")));       // POWINNO: true
        System.out.println(j1.getBalance());                             // POWINNO: 0.00
        System.out.println(j1.withdraw(new BigDecimal("500")));          // POWINNO: true (dokładnie do limitu)
        System.out.println(j1.getBalance());                             // POWINNO: -500.00
        System.out.println(j1.withdraw(new BigDecimal("0.01")));         // POWINNO: false (grosz za dużo)
        System.out.println(j1.getBalance());                             // POWINNO: -500.00
        System.out.println(j1.getTransactionCount());                    // POWINNO: 5 (nieudana się nie liczy)
        System.out.println(j2.withdraw(new BigDecimal("0.01")));         // POWINNO: false (limit 0)
        System.out.println(j2.getTransactionCount());                    // POWINNO: 0

        System.out.println("=== 5. ODSETKI ===");
        j2.interestCalculation();
        System.out.println(j2.getBalance());                             // POWINNO: 0 (saldo 0 → nic)
        j3.deposit(new BigDecimal("10000"));
        j3.interestCalculation();
        System.out.println(j3.getBalance());                             // POWINNO: 10000 (dokładnie próg → bez odsetek)
        j3.deposit(new BigDecimal("0.01"));
        j3.interestCalculation();
        System.out.println(j3.getBalance());                             // POWINNO: 10025.01
        Account debt = new Account(lukasz, new BigDecimal("1000"));
        debt.withdraw(new BigDecimal("100"));
        debt.interestCalculation();
        System.out.println(debt.getBalance());                           // POWINNO: -101.21
        debt.interestCalculation();
        System.out.println(debt.getBalance());                           // POWINNO: -102.43 (odsetki od odsetek)
        System.out.println(debt.getTransactionCount());                  // POWINNO: 1 (odsetki to nie transakcja?)
        j1.interestCalculation();                                        // j1 stoi na -500 przy limicie 500
        System.out.println(j1.getBalance());                             // POWINNO: -506.04
        System.out.println(j1.getBalance().compareTo(j1.getDebtLimit().negate()) < 0); // przebił limit? TWOJA DECYZJA
        System.out.println(j1.withdraw(new BigDecimal("1")));            // POWINNO: false

        System.out.println("=== 6. WYSZUKIWANIE ===");
        System.out.println(jan.findRichestAccount().getAccountNumber());              // POWINNO: ...0003
        System.out.println(jan.findAccountWithMostTransactions().getAccountNumber()); // POWINNO: ...0001
        System.out.println(jan.findAccountWithNegativeBalance().size());              // POWINNO: 1
        System.out.println(lukasz.findAccountWithNegativeBalance().size());           // POWINNO: 1
        Account a1 = new Account(anna, new BigDecimal("0"));
        Account a2 = new Account(anna, new BigDecimal("0"));
        a1.deposit(new BigDecimal("100"));
        a2.deposit(new BigDecimal("100.00"));
        System.out.println(anna.findRichestAccount() == a1);              // POWINNO: true (remis → pierwsze)
        System.out.println(anna.findAccountWithMostTransactions() == a1); // POWINNO: true (remis → pierwsze)

        System.out.println("=== 7. HERMETYZACJA ===");
        jan.getAccountList().clear();
        System.out.println(jan.getAccountList().size());                 // POWINNO: 3 (clear na kopii!)
        BigDecimal b = j3.getBalance();
        b = b.add(new BigDecimal("1000000"));
        System.out.println(j3.getBalance());                             // POWINNO: 10025.01 (BigDecimal jest niemutowalny)

// ===== 8. WYJĄTKI — odkomentowuj PO JEDNEJ =====
 //new Client("Jan Nowak", "77031509121", "Poznań");         // duplikat PESEL → Wrong pesel
// new Client("Jan Nowak", "77031509122", "Poznań");         // zła suma kontrolna → Wrong pesel
// new Client("Jan Nowak", "99999999994", "Poznań");         // dzień 99 → Wrong pesel
// new Client("Jan Nowak", "7703150912", "Poznań");          // 10 cyfr → Wrong pesel
// new Client("jan nowak", "88080807894", "Poznań");         // mała litera → Wrong name entered
// new Client("Jan", "88080807894", "Poznań");               // jeden człon → Wrong name entered
// new Client("   ", "88080807894", "Poznań");               // pusty → Full name cannot be null or empty
// new Client(null, "88080807894", "Poznań");                // null → Full name cannot be null or empty
// new Account(null, new BigDecimal("100"));                 // Client not exist
 //new Account(jan, null);                                   // Twój komunikat, NIE NullPointerException
// new Account(jan, new BigDecimal("-100"));                 // Enter limit without minus
// j1.deposit(null);                                         // Amount cannot be null
// j1.deposit(new BigDecimal("0"));                          // Amount must be greater than 0
// j1.deposit(new BigDecimal("-5"));                         // Amount must be greater than 0
// j1.deposit(new BigDecimal("0.001"));                      // Max 2 decimal places
// j1.withdraw(new BigDecimal("1.005"));                     // Max 2 decimal places
// new Client("Jan Nowak", "88080807894", null);             // adres null → czy powinien przejść?
// j2.findRichestAccount();                                  // błąd KOMPILACJI — dlaczego?
    }
}
