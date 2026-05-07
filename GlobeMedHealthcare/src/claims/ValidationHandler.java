
package claims;

import models.Claim;

/**
 *
 * @author Oshadha Preveen
 */
public class ValidationHandler extends ClaimHandler {

    @Override
    public void process(Claim claim) {
        System.out.println("Validating claim: " + claim.getClaimId());

        if (next != null) {
            next.process(claim);
        }
    }
}