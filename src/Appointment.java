public class Appointment {
    // Atributos - Relaciones con otras clases
    private DentalPatient patient;
    private Dentist dentist;
    private DentalTreatment treatment;
    private String appointmentDate;
    private String appointmentTime;
    private String consultingRoom;
    private String status; // "Programada", "Completada", "Cancelada"

    // Constructor
    public Appointment(DentalPatient patient, Dentist dentist, DentalTreatment treatment,
                       String appointmentDate, String appointmentTime, String consultingRoom) {
        this.patient = patient;
        this.dentist = dentist;
        this.treatment = treatment;
        this.appointmentDate = appointmentDate;
        this.appointmentTime = appointmentTime;
        this.consultingRoom = consultingRoom;
        this.status = "Programada";
    }

    // Getters y Setters
    public DentalPatient getPatient() {
        return patient;
    }

    public void setPatient(DentalPatient patient) {
        this.patient = patient;
    }

    public Dentist getDentist() {
        return dentist;
    }

    public void setDentist(Dentist dentist) {
        this.dentist = dentist;
    }

    public DentalTreatment getTreatment() {
        return treatment;
    }

    public void setTreatment(DentalTreatment treatment) {
        this.treatment = treatment;
    }

    public String getAppointmentDate() {
        return appointmentDate;
    }

    public void setAppointmentDate(String appointmentDate) {
        this.appointmentDate = appointmentDate;
    }

    public String getAppointmentTime() {
        return appointmentTime;
    }

    public void setAppointmentTime(String appointmentTime) {
        this.appointmentTime = appointmentTime;
    }

    public String getConsultingRoom() {
        return consultingRoom;
    }

    public void setConsultingRoom(String consultingRoom) {
        this.consultingRoom = consultingRoom;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    // Métodos de negocio
    public String getAppointmentSummary() {
        return "=== CITA DENTAL ===" +
                "\nPaciente: " + patient.getName() +
                "\nOdontólogo: " + dentist.getName() +
                "\nTratamiento: " + treatment.getTreatmentName() +
                "\nFecha: " + appointmentDate + " a las " + appointmentTime +
                "\nConsultorio: " + consultingRoom +
                "\nCosto: $" + String.format("%.2f", treatment.getCost()) +
                "\nEstado: " + status;
    }

    public void completeAppointment() {
        this.status = "Completada";
        System.out.println("Cita completada exitosamente para " + patient.getName());
    }

    public void cancelAppointment() {
        this.status = "Cancelada";
        dentist.setAvailable(true);
        System.out.println("Cita cancelada para " + patient.getName());
    }

    public double calculateTotalWithDiscount(double discountPercentage) {
        return treatment.calculateDiscountedPrice(discountPercentage);
    }
}