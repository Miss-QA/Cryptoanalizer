package Validator;

public class SpecialSymbolsValidator implements Validator{
    @Override
    public boolean isValid(String password) {
        String specialSymbols = "!@#$%^&*()-_=+";
        for (int i = 0; i < password.length(); i++) {
            char ch = password.charAt(i);
            if (specialSymbols.contains(String.valueOf(ch)))
            {
                return true;
            }
        }
        return false;
    }
    @Override
    public String getErrorMessage(){
        return "Add at leas one special symbol.";
    }
}
