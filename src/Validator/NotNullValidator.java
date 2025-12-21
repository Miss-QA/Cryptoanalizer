package Validator;

public class NotNullValidator implements Validator {
    @Override
    public boolean isValid(String password) {
        if (password == null) {
            return false;
        }
        return true;
    }
    @Override
    public String getErrorMessage() {
        return "Password can't be empty.";
    }
}
