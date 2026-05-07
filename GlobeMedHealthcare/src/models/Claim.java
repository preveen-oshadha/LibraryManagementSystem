
package models;

/**
 *
 * @author Oshadha Preveen
 */
public class Claim {
    private String claimId;
    private double amount;

    public Claim(String claimId, double amount) {
        this.claimId = claimId;
        this.amount = amount;
    }

    public String getClaimId() { return claimId; }
    public double getAmount() { return amount; }
}