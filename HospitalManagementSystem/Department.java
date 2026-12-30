import java.util.Arrays;

public class Department {
    private String name;
    private Doctor[] doctors;

    public Department(String name, Doctor[] doctors) {
        this.name = name == null || name.isBlank() ? "Unnamed Department" : name.trim();
        this.doctors = doctors == null ? new Doctor[0] : Arrays.copyOf(doctors, doctors.length);
    }

    public String getName() { return name; }
    public Doctor[] getDoctors() { return Arrays.copyOf(doctors, doctors.length); }

    public void displayInfo() {
        System.out.println("Department: " + name);
        if (doctors.length == 0) {
            System.out.println("  No doctors assigned.");
            return;
        }
        for (Doctor doctor : doctors) {
            if (doctor != null) {
                // Calls the package-private Person helper from another class in this package.
                System.out.println("  " + doctor.personSummary()
                        + " | Specialization: " + doctor.getSpecialization());
            }
        }
    }
}
