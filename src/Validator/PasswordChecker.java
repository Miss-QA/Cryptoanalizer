package Validator;

import java.util.ArrayList;
import java.util.List;

public class PasswordChecker {

    private List<Validator> validators = new ArrayList<>();

    public void add(Validator v) {
        validators.add(v);
    }

    public void remove(Validator v) {
        validators.remove(v);
    }

    public void validate(String password) throws ValidatorException {
        List<String> detectedErrors = new ArrayList<>();
        for (Validator v : validators) {
            if (!v.isValid(password)) {
                detectedErrors.add(v.getErrorMessage());
            }
        }
        if (!detectedErrors.isEmpty()) {
            throw new ValidatorException(detectedErrors);
        }
    }
}