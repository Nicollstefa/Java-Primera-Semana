# Análisis Orientado a Objetos - Clínica Dental "Sonrisas Saludables"

## 1. Identificación del Dominio

**Nombre del negocio:** Sonrisas Saludables  
**Tipo:** Clínica Odontológica  
**Ubicación:** Bogotá, Localidad de Suba  
**Descripción:** Clínica dental moderna que ofrece servicios integrales de salud oral. Cuenta con 10 odontólogos especializados, 4 consultorios equipados y atiende aproximadamente 80 pacientes diarios. Especializada en odontología general, ortodoncia, endodoncia y estética dental.

---

## 2. Objetos Identificados

### Objeto Principal: Paciente

**¿Qué es?:** Una persona que recibe servicios odontológicos en la clínica. Es el actor principal del sistema ya que toda la operación de la clínica gira en torno a la atención de pacientes.

**Atributos identificados:**
- `nombre`: String - Nombre completo del paciente para identificación
- `cedula`: String - Número de identificación único del paciente
- `telefono`: String - Número de contacto para comunicación y recordatorios
- `edad`: int - Edad del paciente, importante para descuentos y tratamientos específicos
- `tieneCitaActiva`: boolean - Indica si el paciente tiene una cita programada
- `saldoPendiente`: double - Dinero que el paciente debe por tratamientos realizados

**Métodos identificados:**
- `mostrarInformacion()`: Imprime en pantalla todos los datos del paciente de forma organizada
- `calcularDescuento()`: Retorna el porcentaje de descuento según la edad (adultos mayores 15%, menores 10%)
- `agendarCita()`: Programa una nueva cita para el paciente si no tiene una activa
- `registrarPago(double monto)`: Registra un pago y actualiza el saldo pendiente del paciente
- `getNombre()`: Getter que retorna el nombre del paciente
- `setSaldoPendiente(double saldo)`: Setter que permite actualizar el saldo del paciente
- `puedeAgendarCita()`: Verifica si el paciente cumple condiciones para agendar (sin cita activa y saldo <= $500,000)

---

### Objeto Secundario: Odontologo

**¿Qué es?:** Un profesional de la salud oral que trabaja en la clínica atendiendo pacientes. Es el personal médico que realiza los tratamientos dentales.

**Atributos identificados:**
- `nombre`: String - Nombre del odontólogo para identificación
- `especialidad`: String - Área de especialización (Ortodoncia, Endodoncia, Estética, etc.)
- `numeroLicencia`: String - Registro profesional que valida su ejercicio legal
- `pacientesAtendidos`: int - Contador de pacientes atendidos en el día actual

**Métodos identificados:**
- `mostrarInformacion()`: Imprime en pantalla los datos profesionales del odontólogo
- `atenderPaciente(String nombrePaciente)`: Registra la atención de un paciente e incrementa el contador
- `estaDisponible()`: Retorna true si puede atender más pacientes (máximo 10 por día)
- `calcularIngresoDelDia()`: Calcula el ingreso generado según pacientes atendidos ($80,000 por consulta)
- `getNombre()`: Getter que retorna el nombre del odontólogo
- `getEspecialidad()`: Getter que retorna la especialidad del odontólogo

---

## 3. Relación entre Objetos

**Tipo de relación:** Asociación (Uno a Muchos)

**Descripción:** Un Odontólogo puede atender a múltiples Pacientes, pero un Paciente es atendido por un Odontólogo en cada cita específica. En el contexto de la clínica:

- Cuando un Paciente agenda una cita, debe ser asignado a un Odontólogo disponible
- El Odontólogo necesita conocer información básica del Paciente (nombre) para registrar la atención
- El sistema verifica si el Odontólogo está disponible antes de asignarle un Paciente
- Cada atención genera un registro que incrementa el contador del Odontólogo y puede afectar el saldo del Paciente

**Ejemplo práctico:**
```
María Rodríguez (Paciente) → tiene cita con → Dra. Patricia Silva (Odontóloga)
Carlos Gómez (Paciente) → tiene cita con → Dra. Patricia Silva (Odontóloga)
Ana Martínez (Paciente) → tiene cita con → Dr. Roberto Vargas (Odontólogo)
```

---

## 4. Justificación del Diseño

### ¿Por qué elegí estos objetos?

Elegí **Paciente** y **Odontólogo** porque son los dos actores fundamentales en una clínica dental:

1. **Paciente**: Es el centro del negocio. Sin pacientes, no hay clínica. Representan la demanda de servicios.
2. **Odontólogo**: Es quien presta el servicio. Representan la oferta de atención profesional.

Estos dos objetos cubren la interacción básica del negocio: un profesional de salud oral atendiendo a personas que necesitan tratamientos dentales.

### ¿Por qué estos atributos son importantes?

**Para Paciente:**
- `nombre`, `cedula`, `telefono`: Identificación básica obligatoria por ley y contacto
- `edad`: Determina descuentos y tipo de tratamientos apropiados
- `tieneCitaActiva`: Evita duplicidad de citas y optimiza la agenda
- `saldoPendiente`: Control financiero, crucial para la sostenibilidad del negocio

**Para Odontólogo:**
- `nombre`, `numeroLicencia`: Identificación profesional legal
- `especialidad`: Permite asignar pacientes según el tipo de tratamiento requerido
- `pacientesAtendidos`: Control de carga laboral y productividad

### ¿Por qué estos métodos son necesarios?

**Lógica de negocio implementada:**

1. **Información y consulta**: `mostrarInformacion()` permite visualizar datos de forma clara para el personal administrativo
2. **Reglas de negocio**: `calcularDescuento()` implementa política de precios diferenciados
3. **Gestión de agenda**: `agendarCita()` y `puedeAgendarCita()` controlan el flujo de citas
4. **Control financiero**: `registrarPago()` y `setSaldoPendiente()` gestionan la contabilidad
5. **Control de capacidad**: `estaDisponible()` evita sobrecarga de trabajo
6. **Métricas**: `calcularIngresoDelDia()` permite evaluar productividad

---

## 5. Comparación: POO vs Programación Estructurada

### Sin POO (Estructurado):

En programación estructurada, tendríamos variables sueltas y funciones separadas:

```java
// Variables sueltas para cada paciente
String nombrePaciente1 = "María Rodríguez";
String cedulaPaciente1 = "1015438920";
int edadPaciente1 = 28;
double saldoPaciente1 = 0.0;

String nombrePaciente2 = "Carlos Gómez";
String cedulaPaciente2 = "79548321";
int edadPaciente2 = 65;
double saldoPaciente2 = 0.0;

// Funciones sueltas
void mostrarPaciente(String nombre, String cedula, int edad) {
    System.out.println(nombre + " - " + cedula);
}

double calcularDescuento(int edad) {
    if (edad >= 60) return 0.15;
    return 0.0;
}
```

**Problemas:**
- Código repetitivo para cada paciente
- Difícil mantener sincronizados los datos relacionados
- No hay encapsulamiento: cualquier parte del código puede modificar las variables
- Difícil escalar: agregar 100 pacientes sería un caos

### Con POO:

```java
Paciente paciente1 = new Paciente("María Rodríguez", "1015438920", "3102345678", 28);
Paciente paciente2 = new Paciente("Carlos Gómez", "79548321", "3156789012", 65);

paciente1.mostrarInformacion();
double descuento = paciente2.calcularDescuento();
```

**Ventajas:**
- Cada paciente es un objeto independiente con sus datos agrupados
- Los métodos están asociados a los datos que manipulan
- Encapsulamiento: atributos privados protegen la información
- Fácil crear múltiples pacientes sin repetir código
- El código refleja mejor el mundo real

### Ventajas específicas en mi dominio:

1. **Organización natural**: Un objeto Paciente agrupa toda la información médica, administrativa y financiera de una persona real
2. **Escalabilidad**: La clínica atiende 80 pacientes diarios. Con POO, crear 80 objetos es simple. Sin POO, serían 480+ variables sueltas (6 datos × 80 pacientes)
3. **Reutilización**: Los métodos como `calcularDescuento()` se pueden usar para cualquier paciente sin duplicar código
4. **Mantenimiento**: Si cambio la política de descuentos, solo modifico un método, no 80 funciones diferentes
5. **Relaciones claras**: La interacción entre Paciente y Odontólogo es evidente: `odontologo.atenderPaciente(paciente.getNombre())`

---

## 6. Diagrama de Clases

```
┌─────────────────────────┐          ┌─────────────────────────┐
│       Paciente          │          │      Odontologo         │
├─────────────────────────┤          ├─────────────────────────┤
│ - nombre: String        │          │ - nombre: String        │
│ - cedula: String        │          │ - especialidad: String  │
│ - telefono: String      │◆────────>│ - numeroLicencia: String│
│ - edad: int             │  atendido│ - pacientesAtendidos:int│
│ - tieneCitaActiva: bool │    por   │                         │
│ - saldoPendiente: double│          │                         │
├─────────────────────────┤          ├─────────────────────────┤
│ + mostrarInformacion()  │          │ + mostrarInformacion()  │
│ + calcularDescuento()   │          │ + atenderPaciente()     │
│ + agendarCita()         │          │ + estaDisponible()      │
│ + registrarPago()       │          │ + calcularIngresoDelDia()│
│ + puedeAgendarCita()    │          │ + getNombre()           │
│ + getNombre()           │          │ + getEspecialidad()     │
│ + setSaldoPendiente()   │          │                         │
└─────────────────────────┘          └─────────────────────────┘

Relación: Un Odontólogo atiende a múltiples Pacientes (1:N)
```

---

## 7. Conclusiones

Este diseño orientado a objetos para la Clínica Dental "Sonrisas Saludables" demuestra cómo POO permite:

Modelar el mundo real de forma intuitiva  
Agrupar datos y comportamientos relacionados  
Crear código más organizado, mantenible y escalable  
Implementar reglas de negocio específicas del dominio  
Facilitar la comprensión del sistema para nuevos desarrolladores  

La clínica puede expandirse fácilmente agregando más clases (Cita, Tratamiento, Consultorio) sin modificar el código existente, demostrando la flexibilidad de POO.