
package roles;

/**
 *
 * @author Oshadha Preveen
 */
public class DoctorRole implements Role {

    @Override
    public void access() {
        System.out.println("Doctor: Can view patients and prescribe medicine");
    }
}