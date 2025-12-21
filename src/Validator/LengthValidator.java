package Validator;

public class LengthValidator implements Validator {
    @Override
    public boolean isValid(String password) {
        return password.length() >= 8;
    }

    @Override
    public String getErrorMessage() {
        return "Your password is too short. Must contain minimum 8 symbols.";
    }
}
