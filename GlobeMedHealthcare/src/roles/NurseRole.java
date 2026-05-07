
package roles;

/**
 *
 * @author Oshadha Preveen
 */
public class NurseRole implements Role {

    @Override
    public void access() {
        System.out.println("Nurse: Can assist doctors and view patient data");
    }
}
