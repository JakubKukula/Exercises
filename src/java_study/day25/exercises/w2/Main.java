package java_study.day25.exercises.w2;

import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Main {
    public static void main(String[] args) {

        List<String> lines = List.of(
                "2026-11-29 INFO Start",
                "2026-11-29 ERROR Brak pliku",
                "zła linia",
                "2026-11-29 WARN Mało pamięci",
                "2026-11-30 ERROR Timeout",
                "2026-11-30 DEBUG Test",
                "2026-11-30 info małe litery");

        System.out.println(countByLevel(lines).get("ERROR"));   // 2
        System.out.println(countByLevel(lines).get("INFO"));    // 1
        System.out.println(countByLevel(lines).get("DEBUG"));   // null
        System.out.println(countInvalid(lines));                // 3
        System.out.println(firstError(lines));                  //
        System.out.println(firstError(List.of("2026-11-29 INFO Ok")));   // ?
    }

    public static boolean isValid(String line) {
        return line.matches("\\d{4}-\\d{2}-\\d{2} (INFO|ERROR|WARN) .+");
    }

    public static Map<String, Integer> countByLevel(List<String> lines) {
        Map<String, Integer> result = new TreeMap<>();
        for (String line : lines) {
            if (isValid(line)) {
                String[] split = line.split(" ");
                String level = split[1];
                result.put(level, result.getOrDefault(level, 0) + 1);
            }
        }
        return result;
    }

    public static int countInvalid(List<String> lines) {
        int count = 0;
        for (String line : lines) {
            if (!isValid(line)) {
                count++;
            }
        }
        return count;
    }

    public static String firstError(List<String> lines) {
        for (String line : lines) {
            String[] split = line.split(" ");
            if (split[1].equals("ERROR")) {
                String result = "";
                for (int i = 2; i < split.length; i++) {
                    result += split[i] + " ";
                }
                return result.trim();
            }
        }
        return null;
    }


}
