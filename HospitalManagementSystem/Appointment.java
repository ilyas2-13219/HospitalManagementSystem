public class Appointment {
    private Patient patient;
    private Doctor doctor;
    private final AppointmentDetails details;

    public Appointment(Patient patient, Doctor doctor, String date, String time, String room) {
        this.patient = patient;
        this.doctor = doctor;
        this.details = new AppointmentDetails(date, time, room);
    }

    public Patient getPatient() { return patient; }
    public Doctor getDoctor() { return doctor; }
    public AppointmentDetails getDetails() { return details; }

    public void displayInfo() {
        System.out.println("Appointment");
        System.out.println("  Patient: " + (patient == null ? "Not assigned" : patient));
        System.out.println("  Doctor: " + (doctor == null ? "Not assigned" : doctor));
        System.out.println("  " + details);
    }
}
