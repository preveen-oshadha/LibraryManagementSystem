
package adapter;

import models.Patient;

/**
 *
 * @author Oshadha Preveen
 */
public class PatientDataAdapter {

    private ExternalPatientSystem externalSystem;

    public PatientDataAdapter(ExternalPatientSystem externalSystem) {
        this.externalSystem = externalSystem;
    }

    // Convert external data → Patient object
    public Patient getPatient() {
        String data = externalSystem.getPatientData();

        String[] parts = data.split(",");

        String id = parts[0];
        String name = parts[1];
        String history = parts[2];

        return new Patient(id, name, history);
    }
}