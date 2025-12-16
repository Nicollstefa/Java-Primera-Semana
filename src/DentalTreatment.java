public class DentalTreatment {
    // Atributos
    private String treatmentName;
    private String description;
    private double cost;
    private int estimatedDuration; // en minutos
    private String category;

    // Constructor
    public DentalTreatment(String treatmentName, String description, double cost,
                           int estimatedDuration, String category) {
        this.treatmentName = treatmentName;
        this.description = description;
        this.cost = cost;
        this.estimatedDuration = estimatedDuration;
        this.category = category;
    }

    // Getters y Setters
    public String getTreatmentName() {
        return treatmentName;
    }

    public void setTreatmentName(String treatmentName) {
        this.treatmentName = treatmentName;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public double getCost() {
        return cost;
    }

    public void setCost(double cost) {
        this.cost = cost;
    }

    public int getEstimatedDuration() {
        return estimatedDuration;
    }

    public void setEstimatedDuration(int estimatedDuration) {
        this.estimatedDuration = estimatedDuration;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    // Métodos de negocio
    public String getTreatmentInfo() {
        return "Tratamiento: " + treatmentName +
                "\nCategoría: " + category +
                "\nDescripción: " + description +
                "\nCosto: $" + String.format("%.2f", cost) +
                "\nDuración estimada: " + estimatedDuration + " minutos";
    }

    public double calculateDiscountedPrice(double discountPercentage) {
        return cost - (cost * discountPercentage / 100);
    }
}