
package claims;

import models.Claim;

/**
 *
 * @author Oshadha Preveen
 */
public class PaymentHandler extends ClaimHandler {

    @Override
    public void process(Claim claim) {
        System.out.println("Processing payment for claim: " + claim.getClaimId());
    }
}
