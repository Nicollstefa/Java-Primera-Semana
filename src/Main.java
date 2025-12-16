public class Main {
    public static void main(String[] args) {
        System.out.println("╔══════════════════════════════════════════════════════╗");
        System.out.println("║  SISTEMA DE GESTIÓN - SONRISAS SALUDABLES            ║");
        System.out.println("║  Clínica Dental - Localidad de Suba, Bogotá          ║");
        System.out.println("╚══════════════════════════════════════════════════════╝\n");

        // Crear la clínica
        DentalClinic clinica = new DentalClinic("Sonrisas Saludables", "Suba, Bogotá");

        // ========== CREAR PACIENTES ==========
        System.out.println("\n>>> REGISTRANDO PACIENTES...\n");

        DentalPatient paciente1 = new DentalPatient("María Rodríguez", "1015438920", "3102345678");
        DentalPatient paciente2 = new DentalPatient("Carlos Gómez", "79548321", "3156789012");
        DentalPatient paciente3 = new DentalPatient("Ana Martínez", "1023456789", "3187654321");
        DentalPatient paciente4 = new DentalPatient("Luis Fernández", "80123456", "3209876543");
        DentalPatient paciente5 = new DentalPatient("Laura Pérez", "1034567890", "3198765432");

        clinica.addPatient(paciente1);
        clinica.addPatient(paciente2);
        clinica.addPatient(paciente3);
        clinica.addPatient(paciente4);
        clinica.addPatient(paciente5);

        // ========== CREAR ODONTÓLOGOS ==========
        System.out.println("\n>>> REGISTRANDO ODONTÓLOGOS...\n");

        Dentist dentista1 = new Dentist("Andrea López", "Ortodoncia", "LIC-12345", 8);
        Dentist dentista2 = new Dentist("Jorge Ramírez", "Endodoncia", "LIC-23456", 12);
        Dentist dentista3 = new Dentist("Sandra Morales", "Estética Dental", "LIC-34567", 6);
        Dentist dentista4 = new Dentist("Pedro Castro", "Odontología General", "LIC-45678", 15);

        clinica.addDentist(dentista1);
        clinica.addDentist(dentista2);
        clinica.addDentist(dentista3);
        clinica.addDentist(dentista4);

        // ========== CREAR TRATAMIENTOS ==========
        System.out.println("\n>>> CREANDO CATÁLOGO DE TRATAMIENTOS...\n");

        DentalTreatment limpieza = new DentalTreatment(
                "Limpieza Dental",
                "Profilaxis dental completa con eliminación de sarro",
                85000,
                45,
                "Odontología General"
        );

        DentalTreatment brackets = new DentalTreatment(
                "Instalación de Brackets",
                "Ortodoncia con brackets metálicos",
                1500000,
                90,
                "Ortodoncia"
        );

        DentalTreatment conducto = new DentalTreatment(
                "Tratamiento de Conducto",
                "Endodoncia con limpieza y sellado de conductos",
                450000,
                120,
                "Endodoncia"
        );

        DentalTreatment blanqueamiento = new DentalTreatment(
                "Blanqueamiento Dental",
                "Blanqueamiento profesional con luz LED",
                380000,
                60,
                "Estética Dental"
        );

        DentalTreatment extraccion = new DentalTreatment(
                "Extracción Dental",
                "Extracción simple de pieza dental",
                120000,
                30,
                "Odontología General"
        );

        System.out.println("✓ 5 tratamientos creados en el catálogo");

        // ========== CREAR CITAS ==========
        System.out.println("\n>>> AGENDANDO CITAS...\n");

        Appointment cita1 = new Appointment(
                paciente1, dentista4, limpieza,
                "2025-12-18", "09:00 AM", "Consultorio 1"
        );

        Appointment cita2 = new Appointment(
                paciente2, dentista1, brackets,
                "2025-12-18", "10:30 AM", "Consultorio 2"
        );

        Appointment cita3 = new Appointment(
                paciente3, dentista2, conducto,
                "2025-12-19", "08:00 AM", "Consultorio 3"
        );

        Appointment cita4 = new Appointment(
                paciente4, dentista3, blanqueamiento,
                "2025-12-19", "14:00 PM", "Consultorio 4"
        );

        Appointment cita5 = new Appointment(
                paciente5, dentista4, extraccion,
                "2025-12-20", "11:00 AM", "Consultorio 1"
        );

        clinica.addAppointment(cita1);
        clinica.addAppointment(cita2);
        clinica.addAppointment(cita3);
        clinica.addAppointment(cita4);
        clinica.addAppointment(cita5);

        // ========== COMPLETAR ALGUNAS CITAS ==========
        System.out.println("\n>>> PROCESANDO CITAS...\n");

        cita1.completeAppointment();
        cita2.completeAppointment();
        cita3.completeAppointment();

        System.out.println("\n>>> CANCELANDO UNA CITA...\n");
        cita5.cancelAppointment();

        // ========== MOSTRAR INFORMACIÓN ==========
        System.out.println("\n");
        System.out.println("═".repeat(60));
        clinica.showAllAppointments();

        System.out.println("\n");
        System.out.println("═".repeat(60));
        clinica.showAppointmentsByStatus("Completada");

        System.out.println("\n");
        System.out.println("═".repeat(60));
        clinica.showAllPatients();

        System.out.println("\n");
        System.out.println("═".repeat(60));
        clinica.showAllDentists();

        // ========== ESTADÍSTICAS FINALES ==========
        System.out.println("\n");
        System.out.println("═".repeat(60));
        clinica.showClinicStatistics();

        // ========== EJEMPLO DE DESCUENTO ==========
        System.out.println("\n");
        System.out.println("═".repeat(60));
        System.out.println("\n>>> EJEMPLO DE DESCUENTO EN TRATAMIENTO");
        System.out.println("\nTratamiento: " + blanqueamiento.getTreatmentName());
        System.out.println("Precio normal: $" + String.format("%.2f", blanqueamiento.getCost()));
        System.out.println("Precio con 15% descuento: $" +
                String.format("%.2f", blanqueamiento.calculateDiscountedPrice(15)));

        System.out.println("\n");
        System.out.println("╔══════════════════════════════════════════════════════╗");
        System.out.println("║           SISTEMA FINALIZADO EXITOSAMENTE            ║");
        System.out.println("╚══════════════════════════════════════════════════════╝");
    }
}