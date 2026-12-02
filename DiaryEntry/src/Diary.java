import java.util.ArrayList;
import java.util.List;

public class Diary {
    private String username;
    private String password;
    private boolean isLocked;
    private List<Entry> entries;
    
    public Diary(String username, String passsword){
        this.username = username;
        this.password = password;
        this.isLocked = true;
        this.entries = new ArrayList<>();
    }
    
    public void unlockDiary(String password){
        if(this.password.equals(password)){
            isLocked = false;
        }
    }
    
    public void lockDiary(){
        isLocked = true;
    }
    
    public void isLocked(){
        return isLocked;
    }
}
