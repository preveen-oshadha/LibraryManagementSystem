
package models;

/**
 *
 * @author Oshadha Preveen
 */
public class Appointment {
    private String patientName;
    private String doctorName;
    private String date;

    public Appointment(String patientName, String doctorName, String date) {
        this.patientName = patientName;
        this.doctorName = doctorName;
        this.date = date;
    }

    public String getDetails() {
        return patientName + " with " + doctorName + " on " + date;
    }
}
