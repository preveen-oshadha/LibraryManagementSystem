package claims;

import models.Claim;

public class InsuranceHandler extends ClaimHandler {

    @Override
    public void process(Claim claim) {
        System.out.println("Checking insurance for claim: " + claim.getClaimId());

        if (next != null) {
            next.process(claim);
        }
    }
}