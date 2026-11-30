package java_study.day25.exercises.w1;

public class Main {
    public static void main(String[] args) {

        int[] grades = {5, 1, 4, 4, 1, 6, 3, 2};
        System.out.println(average(grades));                      // ?
        System.out.println(count(grades, 1));                     // ?
        System.out.println(count(grades, 5));                     // ?
        System.out.println(longestPassStreak(grades));            // ?
        System.out.println(average(new int[0]));                  // ?
        System.out.println(longestPassStreak(new int[]{1, 1}));   // ?
        System.out.println(longestPassStreak(new int[]{6}));      // ?
        average(new int[]{4, 7});                              // → ?
    }

    public static boolean isValid(int grade) {
        return grade > 0 && grade <= 6;
    }

    public static double average(int[] grades) {
        if (grades == null || grades.length == 0) {
            return 0;
        }
        double sum = 0;
        for (int grade : grades) {
            if (isValid(grade)) {
                sum += grade;
            }
        }
        return sum / grades.length;
    }

    public static int count(int[] grades, int grade) {
        if (grades == null || grades.length == 0) {
            return 0;
        }
        int count = 0;
        for (int value : grades) {
            if (isValid(value) && value == grade) {
                count++;
            }
        }
        return count;
    }

    public static int longestPassStreak(int[] grades) {
        if (grades == null || grades.length == 0) {
            return 0;
        }
        int longestLength = 0;
        int length = 0;
        for (int i = 0; i < grades.length; i++) {
            if (isValid(grades[i]) && grades[i] >= 2) {
                length++;
                if (length > longestLength) {
                    longestLength = length;
                }
            } else {
                length = 0;
            }
        }
        return longestLength;
    }
}
