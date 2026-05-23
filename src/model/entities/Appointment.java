package model.entities;

import model.services.AppointmentServices;

import java.time.LocalDateTime;

public class Appointment {

    private String clientName;
    private LocalDateTime appointmentDate;
    private AppointmentServices appointmentServices;

    public Appointment() {
    }

    public Appointment(String clientName, LocalDateTime appointmentDate, AppointmentServices appointmentServices) {
        this.clientName = clientName;
        this.appointmentDate = appointmentDate;
        this.appointmentServices = appointmentServices;
    }

    public String getClientName() {
        return clientName;
    }

    public void setClientName(String clientName) {
        this.clientName = clientName;
    }

    public LocalDateTime getAppointmentDate() {
        return appointmentDate;
    }

    public void setAppointmentDate(LocalDateTime appointmentDate) {
        this.appointmentDate = appointmentDate;
    }

    public AppointmentServices getAppointmentServices() {
        return appointmentServices;
    }

    public void setAppointmentServices(AppointmentServices appointmentServices) {
        this.appointmentServices = appointmentServices;
    }
}
