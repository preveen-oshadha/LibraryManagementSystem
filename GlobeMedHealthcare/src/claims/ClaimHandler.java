
package claims;

import models.Claim;

/**
 *
 * @author Oshadha Preveen
 */
public abstract class ClaimHandler {

    protected ClaimHandler next;

    public void setNext(ClaimHandler next) {
        this.next = next;
    }

    public abstract void process(Claim claim);
}
