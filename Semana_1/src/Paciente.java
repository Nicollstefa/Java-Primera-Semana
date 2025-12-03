public class Paciente {
    private String nombre;           // Nombre completo del paciente
    private String cedula;           // Número de identificación
    private String telefono;         // Número de contacto
    private int edad;                // Edad del paciente
    private boolean tieneCitaActiva; // ¿Tiene una cita programada?
    private double saldoPendiente;   // Dinero que debe por tratamientos

    public Paciente(String nombre, String cedula, String telefono, int edad) {
        this.nombre = nombre;
        this.cedula = cedula;
        this.telefono = telefono;
        this.edad = edad;
        this.tieneCitaActiva = false;  // Al crear, no tiene citas
        this.saldoPendiente = 0.0;     // Inicia sin deudas
    }


    public void mostrarInformacion() {
        System.out.println("╔════════════════════════════════════════╗");
        System.out.println("║       INFORMACIÓN DEL PACIENTE         ║");
        System.out.println("╚════════════════════════════════════════╝");
        System.out.println(" Nombre: " + nombre);
        System.out.println(" Cédula: " + cedula);
        System.out.println(" Teléfono: " + telefono);
        System.out.println(" Edad: " + edad + " años");
        System.out.println(" Cita activa: " + (tieneCitaActiva ? "SÍ" : "NO"));
        System.out.println(" Saldo pendiente: $" + saldoPendiente);
        System.out.println("─────────────────────────────────────────\n");
    }

    public double calcularDescuento() {
        if (edad >= 60) {
            return 0.15; // 15% descuento adulto mayor
        } else if (edad < 18) {
            return 0.10; // 10% descuento menor de edad
        } else {
            return 0.0;  // Sin descuento
        }
    }

    public void registrarPago(double monto) {
        if (monto > 0) {
            saldoPendiente -= monto;
            System.out.println("Pago registrado: $" + monto);
            System.out.println("Nuevo saldo: $" + saldoPendiente);
        }
    }

    public void agendarCita() {
        if (!tieneCitaActiva) {
            tieneCitaActiva = true;
            System.out.println(" Cita agendada para " + nombre);
        } else {
            System.out.println(" " + nombre + " ya tiene una cita activa");
        }
    }

    public String getNombre() {
        return nombre;
    }

    public void setSaldoPendiente(double saldo) {
        this.saldoPendiente = saldo;
    }

    public boolean puedeAgendarCita() {
        return !tieneCitaActiva && saldoPendiente <= 500000;
    }
}