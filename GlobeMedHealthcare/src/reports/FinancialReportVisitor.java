package reports;

import models.Patient;
import models.Treatment;
import models.BillingRecord;

public class FinancialReportVisitor implements ReportVisitor {

    @Override
    public void visit(Patient patient) {
        // Not needed for financial report
    }

    @Override
    public void visit(Treatment treatment) {
        System.out.println("Treatment cost: " + treatment.getCost());
    }

    @Override
    public void visit(BillingRecord billing) {
        System.out.println("Billing amount: " + billing.getAmount());
    }
}