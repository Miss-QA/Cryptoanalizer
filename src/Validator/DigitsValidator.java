package Validator;

public class DigitsValidator implements Validator {
    @Override
    public boolean isValid(String password) {
        for (int i = 0; i < password.length(); i++) {
            char ch = password.charAt(i);
            if (Character.isDigit(ch))
                return true;
        }
        return false;
    }

    @Override
    public String getErrorMessage() {
        return "Password must contain at least one digit.";
    }
}
