public class DentalPatient {
    // Atributos
    private String name;
    private String id;
    private String phone;

    // Constructor
    public DentalPatient(String name, String id, String phone) {
        this.name = name;
        this.id = id;
        this.phone = phone;
    }

    // Getters
    public String getName() {
        return name;
    }

    public String getId() {
        return id;
    }

    public String getPhone() {
        return phone;
    }

    // Setters
    public void setName(String name) {
        this.name = name;
    }

    public void setId(String id) {
        this.id = id;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    // Método para mostrar información
    public void showInfo() {
        System.out.println("Paciente: " + name);
        System.out.println("Cédula: " + id);
        System.out.println("Teléfono: " + phone);
    }
}