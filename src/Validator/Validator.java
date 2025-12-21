package Validator;

public interface Validator {
    boolean isValid(String password);
    String getErrorMessage();
}
