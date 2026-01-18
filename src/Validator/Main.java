package Validator;

public class Main {
    public static void main(String[] args) {
        PasswordChecker checker = new PasswordChecker();
        checker.add(new LengthValidator());
        checker.add(new CaseValidator());
        checker.add(new DigitsValidator());
        checker.add(new NotNullValidator());
        checker.add(new RuLetterValidator());
        checker.add(new WhiteSpaceValidator());
        checker.add(new SpecialSymbolsValidator());

        try {
            checker.validate("Олlga123");
        } catch (ValidatorException e) {
            for (String error : e.getErrors()) {
                System.out.println(error);
            }
        }
    }
}
