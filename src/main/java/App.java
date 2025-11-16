import com.exteam.legacy.OldLegacyCode;
import com.exteam.modern.GetSafeData;
import com.exteam.modern.User;

/**
 * Hello world!
 */
public class App {
    public static void main(String[] args) {
        System.out.println("--------- start application ----------");
        exemple_call_all_null_methods_safe();

    }


    public static void exemple_call_all_null_methods_safe() {
        User user = new User("zied");
        GetSafeData getSafeCode = new GetSafeData();
        Integer data = getSafeCode.getSafeData("admin");
        user.findUser(data.toString());
        System.out.println("Longueur du nom: " + user.getNameLength());
    }


    public static void exemple_call_mix_null_methods_safe_unsafe() {


        User user = new User("zied");
        OldLegacyCode oldLegacyCode = new OldLegacyCode();
        Integer data = oldLegacyCode.getUnsafeData("admin");
        user.findUser(data.toString());
        System.out.println("Longueur du nom: " + user.getNameLength());
    }
}
