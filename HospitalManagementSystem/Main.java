import java.util.Scanner;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        // Both constructor types are demonstrated for patients and doctors.
        Patient p1 = new Patient("Amina Sadykova", 28, "Migraine", 5000);
        Patient p2 = new Patient();
        p2.setName("Timur Bekov");
        p2.setAge(41);
        p2.setDiagnosis("Back pain");
        Patient p3 = new Patient("Dana Karim", 35, "Seasonal allergy", 1200);

        Doctor d1 = new Doctor("Dr. Arman Nurlan", 45, "Cardiology", 850000);
        Doctor d2 = new Doctor();
        d2.setName("Dr. Mira Ospan");
        d2.setAge(39);
        d2.setSpecialization("Neurology");
        d2.setSalary(780000);
        Doctor d3 = new Doctor("Dr. Alikhan Serik", 51, "Pediatrics", 920000);

        Patient[] patients = {p1, p2, p3};
        Doctor[] doctors = {d1, d2, d3};

        Department[] departments = {
                new Department("Cardiology", new Doctor[]{d1}),
                new Department("Specialist Care", new Doctor[]{d2, d3})
        };

        Appointment[] appointments = {
                new Appointment(p1, d1, "2027-01-05", "09:30", "Room 101"),
                new Appointment(p2, d2, "2027-01-05", "11:00", "Room 204"),
                new Appointment(p3, d3, "2027-01-06", "14:15", "Room 305")
        };

        // Polymorphism: overridden displayInfo() is selected at runtime.
        Person[] people = {p1, p2, p3, d1, d2, d3};
        System.out.println("=== Polymorphism demonstration ===");
        for (Person person : people) person.displayInfo();

        // Demonstrates that an appointment keeps the same Doctor reference.
        d1.setSpecialization("Interventional Cardiology");
        System.out.println("\\nUpdated specialization is visible in appointment 1:");
        appointments[0].displayInfo();

        runMenu(patients, doctors, departments, appointments);
    }

    private static void runMenu(Patient[] patients, Doctor[] doctors,
                                Department[] departments, Appointment[] appointments) {
        boolean running = true;
        while (running) {
            printMenu();
            System.out.print("Choose an option: ");

            if (!scanner.hasNextInt()) {
                scanner.next();
                System.out.println("Error: enter a number from the menu.");
                continue;
            }

            int choice = scanner.nextInt();
            switch (choice) {
                case 1 -> displayPatients(patients);
                case 2 -> displayDoctors(doctors);
                case 3 -> {
                    for (Department department : departments) {
                        department.displayInfo();
                        System.out.println();
                    }
                }
                case 4 -> {
                    for (Appointment appointment : appointments) {
                        appointment.displayInfo();
                        System.out.println();
                    }
                }
                case 5 -> findPerson(patients, doctors);
                case 6 -> processBill(patients, true);
                case 7 -> processBill(patients, false);
                case 8 -> updateDoctorSpecialization(doctors);
                case 0 -> {
                    System.out.println("Exiting Hospital Management System. Goodbye!");
                    running = false;
                }
                default -> System.out.println("Error: unknown menu option.");
            }
        }
    }

    private static void printMenu() {
        System.out.println("\\n===== HOSPITAL MANAGEMENT SYSTEM =====");
        System.out.println("1 - Display all patients");
        System.out.println("2 - Display all doctors");
        System.out.println("3 - Display departments and doctors");
        System.out.println("4 - Display appointments");
        System.out.println("5 - Find a person by ID");
        System.out.println("6 - Add a patient charge");
        System.out.println("7 - Pay a patient bill");
        System.out.println("8 - Update a doctor's specialization");
        System.out.println("0 - Exit");
    }

    private static void displayPatients(Patient[] patients) {
        for (Patient patient : patients) patient.displayInfo();
    }

    private static void displayDoctors(Doctor[] doctors) {
        for (Doctor doctor : doctors) doctor.displayInfo();
    }

    private static Person findById(Patient[] patients, Doctor[] doctors, int id) {
        for (Patient patient : patients) if (patient.getId() == id) return patient;
        for (Doctor doctor : doctors) if (doctor.getId() == id) return doctor;
        return null;
    }

    private static void findPerson(Patient[] patients, Doctor[] doctors) {
        System.out.print("Enter person ID: ");
        if (!scanner.hasNextInt()) {
            scanner.next();
            System.out.println("Error: ID must be an integer.");
            return;
        }
        int id = scanner.nextInt();
        Person person = findById(patients, doctors, id);
        if (person == null) System.out.println("Error: no person found with ID " + id + ".");
        else person.displayInfo();
    }

    private static Patient findPatient(Patient[] patients) {
        System.out.print("Enter patient ID: ");
        if (!scanner.hasNextInt()) {
            scanner.next();
            System.out.println("Error: ID must be an integer.");
            return null;
        }
        int id = scanner.nextInt();
        for (Patient patient : patients) {
            if (patient.getId() == id) return patient;
        }
        System.out.println("Error: patient not found.");
        return null;
    }

    private static void processBill(Patient[] patients, boolean charge) {
        Patient patient = findPatient(patients);
        if (patient == null) return;

        System.out.print("Enter amount: ");
        if (!scanner.hasNextDouble()) {
            scanner.next();
            System.out.println("Error: enter a valid numeric amount.");
            return;
        }
        double amount = scanner.nextDouble();
        boolean success = charge ? patient.addCharge(amount) : patient.payBill(amount);
        if (success) {
            System.out.println((charge ? "Charge added." : "Payment accepted.")
                    + " New balance: " + patient.getOutstandingBalance());
        } else {
            System.out.println("Error: operation rejected. Balance remains "
                    + patient.getOutstandingBalance());
        }
    }

    private static void updateDoctorSpecialization(Doctor[] doctors) {
        System.out.print("Enter doctor ID: ");
        if (!scanner.hasNextInt()) {
            scanner.next();
            System.out.println("Error: ID must be an integer.");
            return;
        }
        int id = scanner.nextInt();
        Doctor selected = null;
        for (Doctor doctor : doctors) {
            if (doctor.getId() == id) {
                selected = doctor;
                break;
            }
        }
        if (selected == null) {
            System.out.println("Error: doctor not found.");
            return;
        }

        scanner.nextLine(); // Consume the rest of the numeric input line.
        System.out.print("Enter new specialization: ");
        String specialization = scanner.nextLine();
        if (specialization.isBlank()) {
            System.out.println("Error: specialization cannot be blank.");
            return;
        }
        selected.setSpecialization(specialization);
        System.out.println("Specialization updated successfully.");
    }
}
