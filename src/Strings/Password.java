package Strings;

public class Password {
    public static void main(String[] args) {
        String password = "Ollga705#";
        System.out.println("Password '" + password + "': " + checkPassword(password));
    }

    public static boolean checkPassword(String password) {
        if (password == null)
            return false;
        if (password.length() < 8) {
            System.out.println("Password is too short. 8 symbols are required.");
            return false;
        }
        boolean hasDigits = false;
        boolean hasUpperCase = false;


        for (int i = 0; i < password.length(); i++) {
            char ch = password.charAt(i);
            if (Character.isDigit(ch)) {
                hasDigits = true;
            }
            if (Character.isUpperCase(ch)) {
                hasUpperCase = true;
            }
            if (hasDigits && hasUpperCase)
                break;
        }
            if (!hasDigits) {
                System.out.println("Your password does not contain digits (at least one)");
            }
            if (!hasUpperCase) {
                System.out.println("Your password does not contain upper case.");
            }
        return hasUpperCase && hasDigits;
    }
}