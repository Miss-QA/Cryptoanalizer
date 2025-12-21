package Validator;

public class WhiteSpaceValidator implements Validator{
    @Override
    public boolean isValid(String password){
        return !password.contains(" ");
    }
    @Override
    public String getErrorMessage(){
        return "No spaces are allowed!";
    }
}
