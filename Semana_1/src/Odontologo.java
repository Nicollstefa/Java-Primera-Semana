public class Odontologo {
    private String nombre;              // Nombre del odontólogo
    private String especialidad;        // Ej: Ortodoncia, Endodoncia, Estética
    private String numeroLicencia;      // Registro profesional
    private int pacientesAtendidos;     // Cantidad de pacientes atendidos hoy

    public Odontologo(String nombre, String especialidad, String numeroLicencia) {
        this.nombre = nombre;
        this.especialidad = especialidad;
        this.numeroLicencia = numeroLicencia;
        this.pacientesAtendidos = 0;
    }

    public void mostrarInformacion() {
        System.out.println("╔════════════════════════════════════════╗");
        System.out.println("║       INFORMACIÓN DEL ODONTÓLOGO       ║");
        System.out.println("╚════════════════════════════════════════╝");
        System.out.println("Nombre: Dr(a). " + nombre);
        System.out.println("Especialidad: " + especialidad);
        System.out.println("Licencia: " + numeroLicencia);
        System.out.println("Pacientes atendidos hoy: " + pacientesAtendidos);
        System.out.println("─────────────────────────────────────────\n");
    }

    public void atenderPaciente(String nombrePaciente) {
        pacientesAtendidos++;
        System.out.println("Dr(a). " + nombre + " está atendiendo a " + nombrePaciente);
        System.out.println("Total de pacientes atendidos hoy: " + pacientesAtendidos);
    }

    public boolean estaDisponible() {
        return pacientesAtendidos < 10;
    }

    public double calcularIngresoDelDia() {
        return pacientesAtendidos * 80000.0;
    }

    public String getNombre() {
        return nombre;
    }

    public String getEspecialidad() {
        return especialidad;
    }
}