package Validator;

public class RuLetterValidator implements Validator{
    @Override
    public boolean isValid(String password){
        for(int i=0; i<password.length(); i++){
            char ch = password.charAt(i);
            Character.UnicodeBlock block = Character.UnicodeBlock.of(ch);
            if(block== Character.UnicodeBlock.CYRILLIC){
                return false;
            }
        }return true;
    }
    @Override
    public String getErrorMessage(){
        return "ONLY latin letters are allowed.";
    }
}
