package reports;

import models.Patient;
import models.Treatment;
import models.BillingRecord;

public interface ReportVisitor {

    void visit(Patient patient);

    void visit(Treatment treatment);

    void visit(BillingRecord billing);
}