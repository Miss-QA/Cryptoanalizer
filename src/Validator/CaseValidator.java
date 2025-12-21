package Validator;

public class CaseValidator implements Validator {
    @Override
    public boolean isValid(String password) {
        boolean hasUpper = false;
        boolean hasLower = false;
        for (int i = 0; i < password.length(); i++) {
            char ch = password.charAt(i);
            if (Character.isUpperCase(ch)) {
                hasUpper = true;
            } else if (Character.isLowerCase(ch)) {
                hasLower = true;

            }
            if (hasUpper && hasLower) {
                return true;
            }
        }
        return false;
    }
    @Override
    public String getErrorMessage(){
        return "At least one upper and one lower case letter.";
    }
}
