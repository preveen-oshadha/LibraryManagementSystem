
package roles;

/**
 *
 * @author Oshadha Preveen
 */
public class User {

    private Role role;

    public User(Role role) {
        this.role = role;
    }

    public void setRole(Role role) {
        this.role = role;
    }

    public void performAction() {
        role.access();
    }

    public Role getRole() {
        return role;
    }
}
