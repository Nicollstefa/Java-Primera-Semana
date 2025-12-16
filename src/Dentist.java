public class Dentist {
    // Atributos
    private String name;
    private String specialization;
    private String licenseNumber;
    private int yearsExperience;
    private boolean available;

    // Constructor
    public Dentist(String name, String specialization, String licenseNumber, int yearsExperience) {
        this.name = name;
        this.specialization = specialization;
        this.licenseNumber = licenseNumber;
        this.yearsExperience = yearsExperience;
        this.available = true;
    }

    // Getters y Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSpecialization() {
        return specialization;
    }

    public void setSpecialization(String specialization) {
        this.specialization = specialization;
    }

    public String getLicenseNumber() {
        return licenseNumber;
    }

    public void setLicenseNumber(String licenseNumber) {
        this.licenseNumber = licenseNumber;
    }

    public int getYearsExperience() {
        return yearsExperience;
    }

    public void setYearsExperience(int yearsExperience) {
        this.yearsExperience = yearsExperience;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    // Método de negocio
    public String getFullProfile() {
        return "Dr(a). " + name + " - " + specialization +
                "\nLicencia: " + licenseNumber +
                "\nExperiencia: " + yearsExperience + " años" +
                "\nDisponible: " + (available ? "Sí" : "No");
    }

    public void performTreatment(String treatment) {
        System.out.println("Dr(a). " + name + " realizando tratamiento: " + treatment);
    }
}
