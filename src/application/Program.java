package application;

import model.entities.Appointment;
import model.services.BrazillianAppointment;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

public class Program {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        BrazillianAppointment brazillianAppointment = new BrazillianAppointment();

        List<Appointment> appointmentList = new ArrayList<>();

        System.out.println("--- Appointment Data ----");

        System.out.print("Client's name: ");
        String clientName = sc.nextLine();

        System.out.print("Choose the date of appointment (Please, follow this pattern (dd/MM/yyyy HH:mm): ");
        String chooseDate = sc.nextLine();
        LocalDateTime appointmentDate = LocalDateTime.parse(chooseDate, brazillianAppointment.countryDateFormatter(chooseDate));

        Appointment appointment = new Appointment(clientName, appointmentDate, brazillianAppointment);

        appointmentList.add(appointment);

        System.out.println("Your appointment is booked. Day: " + appointmentDate.getDayOfMonth() + " - Month: " + appointmentDate.getMonth() + " - Hours: " + appointmentDate.getHour() + ":" + appointmentDate.getMinute());
        System.out.println("You have " + appointment.getAppointmentServices().calculateTimeUntilAppointment(appointmentDate) + " days until your appointment. See you!");


        sc.close();

    }
}
