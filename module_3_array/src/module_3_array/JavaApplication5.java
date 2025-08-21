package module_3_array;

public interface JavaApplication5 {
public static void execution() {
        char digit = '0';
        char[] digits = new char[10];
        for (int i = 0; i < digits.length; i++) {
            digits[i] = digit;
            digit++;
        }
        for (int i = 0; i < digits.length; i++) {
            System.out.println(digits[i]);
        }
    }
}
