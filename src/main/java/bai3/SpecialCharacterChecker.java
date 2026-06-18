package bai3;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class SpecialCharacterChecker {
    /**
     * Kiểm tra chuỗi có chứa ký tự đặc biệt hay không
     *
     * Chỉ cho phép:
     * - Chữ cái a-z, A-Z
     * - Chữ số 0-9
     * - Khoảng trắng
     *
     * Nếu xuất hiện ký tự khác => trả về true
     */
    public static boolean hasSpecialCharacter(String input) {

        if (input == null || input.isEmpty()) {
            return false;
        }

        Pattern pattern = Pattern.compile("[^a-zA-Z0-9\\s]");
        Matcher matcher = pattern.matcher(input);

        return matcher.find();
    }

    public static void main(String[] args) {
        System.out.println(
                hasSpecialCharacter("Hello World")
        );

        System.out.println(
                hasSpecialCharacter("Hello@World")
        );

        System.out.println(
                hasSpecialCharacter("Java#2025")
        );
    }
}