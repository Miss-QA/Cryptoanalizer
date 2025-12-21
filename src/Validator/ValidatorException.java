package Validator;

import java.util.List;

public class ValidatorException extends Exception {
    private List<String> errorMessages;

    public ValidatorException(List<String> errors) {
        super("Password has new errors!");
        this.errorMessages=errors;
    }
    public List<String> getErrors(){
        return errorMessages;
    }
}
