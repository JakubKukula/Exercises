package java_study.day25.exercises.w3;

public class Main {
    public static void main(String[] args) {

        Library lib = new Library();
        Book lalka = new Book("Lalka");
        Magazine wprost = new Magazine("Wprost");
        Film matrix = new Film("Matrix");
        Book potop = new Book("Potop");
        Member ala = new Member("Ala");
        Member bo = new Member("Bartek");
        lib.addItem(lalka);
        lib.addItem(wprost);
        lib.addItem(matrix);
        lib.addItem(potop);
        lib.addMember(ala);
        lib.addMember(bo);

        System.out.println(lalka.getUniqueNumber() + " " + potop.getUniqueNumber());   // 1 4
        System.out.println(lib.addMember(ala));                  // ?   flase
        System.out.println(lib.rentItem(lalka, ala));            // ?   true
        System.out.println(lib.rentItem(lalka, bo));             // ?   false
        System.out.println(lib.rentItem(wprost, ala));           // ?   true
        System.out.println(lib.rentItem(matrix, ala));           // ?   true
        System.out.println(lib.rentItem(potop, ala));            // ?   false
        System.out.println(ala.getItemList().size());            // ?   3
        System.out.println(lib.availableItem());                 // ?   [Potop 4]
        System.out.println(lib.whoRentSomething());              // ?   [Ala 1]
        System.out.println(lib.calculatePenaltyLate(ala, 5));    // ?   13.5
        System.out.println(lib.calculatePenaltyLate(ala, 15));   // ?   30.5
        System.out.println(wprost.penaltyLate(3));               // ?   0.6000000000000001
        System.out.println(lib.returnItem(matrix, bo));          // ?   false
        System.out.println(lib.returnItem(matrix, ala));         // ?   true
        System.out.println(lib.rentItem(potop, ala));            // ?   true
        System.out.println(lib.availableItem());                 // ?   [Matrix 3]

        Book outside = new Book("Spoza biblioteki");
        System.out.println(lib.rentItem(outside, bo));           // ?   false

 //po poprawce 2:
 System.out.println(lalka.getMember());                //→ Ala 1
 System.out.println(potop.isAvailable());              //→ false
 //lalka.setAvailable(true);                             //→ czy to się jeszcze skompiluje? nie
 new Member(" ");                                     // → wyjątek

    }
}
