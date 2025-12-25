package LIB;

import org.mindrot.jbcrypt.BCrypt;

public class PasswordLib {
    public static boolean check(String pass, String pass2) {
        return BCrypt.checkpw(pass, pass2);
    }

    public static String hashWithBCrypt(String password) {
        return BCrypt.hashpw(password, BCrypt.gensalt(12));
    }
}
