package models;

import reports.ReportElement;
import reports.ReportVisitor;

public class BillingRecord implements ReportElement {

    private double amount;

    public BillingRecord(double amount) {
        this.amount = amount;
    }

    public double getAmount() { return amount; }

    @Override
    public void accept(ReportVisitor visitor) {
        visitor.visit(this);
    }
}