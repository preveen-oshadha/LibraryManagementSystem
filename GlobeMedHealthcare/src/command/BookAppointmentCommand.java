/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package command;

import models.Appointment;

/**
 *
 * @author Oshadha Preveen
 */
public class BookAppointmentCommand implements Command {

    private Appointment appointment;

    public BookAppointmentCommand(Appointment appointment) {
        this.appointment = appointment;
    }

    @Override
    public void execute() {
        System.out.println("Booking appointment: " + appointment.getDetails());
    }
}
