
package command;

import models.Appointment;

/**
 *
 * @author Oshadha Preveen
 */
public class CancelAppointmentCommand implements Command {

    private Appointment appointment;

    public CancelAppointmentCommand(Appointment appointment) {
        this.appointment = appointment;
    }

    @Override
    public void execute() {
        System.out.println("Cancelling appointment: " + appointment.getDetails());
    }
}