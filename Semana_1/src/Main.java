public class Main {
    public static void main(String[] args) {
        System.out.println("╔════════════════════════════════════════════════════════╗");
        System.out.println("║   CLÍNICA DENTAL 'SONRISAS SALUDABLES' - SISTEMA       ║");
        System.out.println("║              Bogotá - Localidad de Suba                ║");
        System.out.println("╚════════════════════════════════════════════════════════╝\n");

        System.out.println("CREANDO PACIENTES...\n");

        Paciente paciente1 = new Paciente("María Rodríguez", "1015438920", "3102345678", 28);
        Paciente paciente2 = new Paciente("Carlos Gómez", "79548321", "3156789012", 65);
        Paciente paciente3 = new Paciente("Ana Martínez", "1023456789", "3187654321", 15);
        Paciente paciente4 = new Paciente("Luis Fernández", "80123456", "3209876543", 42);
        Paciente paciente5 = new Paciente("Laura Pérez", "1034567890", "3198765432", 33);

        System.out.println("REGISTRANDO ODONTÓLOGOS...\n");

        Odontologo odontologo1 = new Odontologo("Patricia Silva", "Ortodoncia", "LIC-2018-4521");
        Odontologo odontologo2 = new Odontologo("Roberto Vargas", "Endodoncia", "LIC-2015-3890");


        System.out.println("\n═══════════════════════════════════════════════════════");
        System.out.println("             INFORMACIÓN DE PACIENTES");
        System.out.println("═══════════════════════════════════════════════════════\n");

        paciente1.mostrarInformacion();
        paciente2.mostrarInformacion();
        paciente3.mostrarInformacion();

        System.out.println("\n═══════════════════════════════════════════════════════");
        System.out.println("              INFORMACIÓN DE ODONTÓLOGOS");
        System.out.println("═══════════════════════════════════════════════════════\n");

        odontologo1.mostrarInformacion();
        odontologo2.mostrarInformacion();

        System.out.println("\n═══════════════════════════════════════════════════════");
        System.out.println("             CALCULANDO DESCUENTOS POR EDAD");
        System.out.println("═══════════════════════════════════════════════════════\n");

        System.out.println(" " + paciente1.getNombre() + " (28 años):");
        System.out.println("   Descuento: " + (paciente1.calcularDescuento() * 100) + "%\n");

        System.out.println(" " + paciente2.getNombre() + " (65 años):");
        System.out.println("   Descuento: " + (paciente2.calcularDescuento() * 100) + "%");
        System.out.println("   Adulto mayor - Descuento especial\n");

        System.out.println(" " + paciente3.getNombre() + " (15 años):");
        System.out.println("   Descuento: " + (paciente3.calcularDescuento() * 100) + "%");
        System.out.println("   Menor de edad - Descuento especial\n");

        System.out.println("\n═══════════════════════════════════════════════════════");
        System.out.println("             AGENDANDO CITAS");
        System.out.println("═══════════════════════════════════════════════════════\n");

        paciente1.agendarCita();
        paciente2.agendarCita();
        paciente1.agendarCita(); // Intenta agendar otra vez (ya tiene una)

        System.out.println("\n═══════════════════════════════════════════════════════");
        System.out.println("             ATENCIÓN DE PACIENTES");
        System.out.println("═══════════════════════════════════════════════════════\n");

        odontologo1.atenderPaciente(paciente1.getNombre());
        System.out.println();
        odontologo1.atenderPaciente(paciente2.getNombre());
        System.out.println();
        odontologo2.atenderPaciente(paciente3.getNombre());

        System.out.println("\n═══════════════════════════════════════════════════════");
        System.out.println("             GESTIÓN DE PAGOS");
        System.out.println("═══════════════════════════════════════════════════════\n");

        paciente4.setSaldoPendiente(350000);
        System.out.println("Paciente: " + paciente4.getNombre());
        System.out.println("Saldo inicial: $350,000");
        paciente4.registrarPago(150000);
        System.out.println();

        System.out.println("\n═══════════════════════════════════════════════════════");
        System.out.println("             DISPONIBILIDAD DE ODONTÓLOGOS");
        System.out.println("═══════════════════════════════════════════════════════\n");

        System.out.println("Dr(a). " + odontologo1.getNombre());
        System.out.println("   Estado: " + (odontologo1.estaDisponible() ? "DISPONIBLE" : "NO DISPONIBLE"));
        System.out.println("   Ingreso del día: $" + odontologo1.calcularIngresoDelDia());
        System.out.println();

        System.out.println("Dr(a). " + odontologo2.getNombre());
        System.out.println("   Estado: " + (odontologo2.estaDisponible() ? "DISPONIBLE" : "NO DISPONIBLE"));
        System.out.println("   Ingreso del día: $" + odontologo2.calcularIngresoDelDia());

        System.out.println("\n╔════════════════════════════════════════════════════════╗");
        System.out.println("║            FIN DE LA DEMOSTRACIÓN                      ║");
        System.out.println("╚════════════════════════════════════════════════════════╝");
    }
}