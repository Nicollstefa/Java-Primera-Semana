import java.util.ArrayList;

public class DentalClinic {
    // Atributos
    private String clinicName;
    private String location;
    private ArrayList<Appointment> appointments;
    private ArrayList<DentalPatient> patients;
    private ArrayList<Dentist> dentists;

    // Constructor
    public DentalClinic(String clinicName, String location) {
        this.clinicName = clinicName;
        this.location = location;
        this.appointments = new ArrayList<>();
        this.patients = new ArrayList<>();
        this.dentists = new ArrayList<>();
    }

    // Métodos para gestionar citas
    public void addAppointment(Appointment appointment) {
        appointments.add(appointment);
        System.out.println("Cita agregada exitosamente");
    }

    public void showAllAppointments() {
        System.out.println("\n╔════════════════════════════════════════╗");
        System.out.println("║  CITAS DE " + clinicName.toUpperCase() + "  ║");
        System.out.println("╚════════════════════════════════════════╝\n");

        if (appointments.isEmpty()) {
            System.out.println("No hay citas programadas.");
        } else {
            for (int i = 0; i < appointments.size(); i++) {
                System.out.println("Cita #" + (i + 1));
                System.out.println(appointments.get(i).getAppointmentSummary());
                System.out.println("----------------------------------------");
            }
        }
    }

    public int countAppointments() {
        return appointments.size();
    }

    public void showAppointmentsByStatus(String status) {
        System.out.println("\nCitas con estado: " + status);
        int count = 0;
        for (Appointment appointment : appointments) {
            if (appointment.getStatus().equalsIgnoreCase(status)) {
                System.out.println(appointment.getAppointmentSummary());
                System.out.println("----------------------------------------");
                count++;
            }
        }
        System.out.println("Total: " + count + " cita(s)");
    }

    // Métodos para gestionar pacientes
    public void addPatient(DentalPatient patient) {
        patients.add(patient);
        System.out.println("Paciente " + patient.getName() + " registrado exitosamente");
    }

    public void showAllPatients() {
        System.out.println("\n=== PACIENTES REGISTRADOS ===");
        for (DentalPatient patient : patients) {
            patient.showInfo();
            System.out.println("------------------------");
        }
    }

    public int countPatients() {
        return patients.size();
    }

    // Métodos para gestionar odontólogos
    public void addDentist(Dentist dentist) {
        dentists.add(dentist);
        System.out.println("Odontólogo " + dentist.getName() + " registrado exitosamente");
    }

    public void showAllDentists() {
        System.out.println("\n=== EQUIPO ODONTOLÓGICO ===");
        for (Dentist dentist : dentists) {
            System.out.println(dentist.getFullProfile());
            System.out.println("------------------------");
        }
    }

    public int countDentists() {
        return dentists.size();
    }

    // Métodos de estadísticas
    public double calculateTotalRevenue() {
        double total = 0;
        for (Appointment appointment : appointments) {
            if (appointment.getStatus().equalsIgnoreCase("Completada")) {
                total += appointment.getTreatment().getCost();
            }
        }
        return total;
    }

    public void showClinicStatistics() {
        System.out.println("\n╔════════════════════════════════════════╗");
        System.out.println("║     ESTADÍSTICAS DE LA CLÍNICA        ║");
        System.out.println("╚════════════════════════════════════════╝");
        System.out.println("Clínica: " + clinicName);
        System.out.println("Ubicación: " + location);
        System.out.println("Total Pacientes: " + countPatients());
        System.out.println("Total Odontólogos: " + countDentists());
        System.out.println("Total Citas: " + countAppointments());
        System.out.println("Ingresos Totales: $" + String.format("%.2f", calculateTotalRevenue()));
    }
}