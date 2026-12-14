package regular.expression;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Main {
    static void main(String[] args) {

        System.out.println(typeValue("boolean"));
    }

    public static String typeValue(String type) {
        String typesValues = "(byte): -128 - 127,"
                + "(short): -32768 - 32767,"
                + "(int): -2147483648 - 2147483647,"
                + "(long): -9223372036854775808 - 9223372036854775807,"
                + "(float): -3.4028235E38 - 3.4028235E38,"
                + "(double): -1.7976931348623157E308 - 1.7976931348623157E308,"
                + "(char): 0 - 65535,"
                + "(boolean): true / false";

        Pattern pattern = Pattern.compile("\\((?<type>[a-z]{3,7})\\): (?<value>(-)?\\d+(\\.\\d+)? - \\d+(\\.\\d+)?"
                + "|(true / false)?)");
        Matcher matcher = pattern.matcher(typesValues);

        while (matcher.find()) {
            if (type.equals(matcher.group("type"))) {
                return matcher.group("value");
            }
        }
        throw new IllegalArgumentException("Type not found");
    }
}
