
package roles;

/**
 *
 * @author Oshadha Preveen
 */
public class AdminRole implements Role {

    @Override
    public void access() {
        System.out.println("Admin: Full system access");
    }
}
