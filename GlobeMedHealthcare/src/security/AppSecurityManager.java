package security;

public class AppSecurityManager {

    private static AppSecurityManager instance;

    private AppSecurityManager() {}

    public static AppSecurityManager getInstance() {
        if (instance == null) {
            instance = new AppSecurityManager();
        }
        return instance;
    }

    public void showAccess() {
        System.out.println("Security Manager Active - Access Controlled");
    }
}