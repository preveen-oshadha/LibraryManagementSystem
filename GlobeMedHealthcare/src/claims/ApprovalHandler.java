
package claims;

import models.Claim;

/**
 *
 * @author Oshadha Preveen
 */
public class ApprovalHandler extends ClaimHandler {

    @Override
    public void process(Claim claim) {
        System.out.println("Approving claim: " + claim.getClaimId());

        if (next != null) {
            next.process(claim);
        }
    }
}
