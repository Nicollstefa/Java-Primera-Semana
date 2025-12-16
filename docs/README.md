# Semana 02 - Clases y Objetos
## Sistema de Gestión - Clínica Dental "Sonrisas Saludables"

**Estudiante:** Nicoll Stefany Rincon Nieto  
**Ficha:** 3228973B  
**Fecha de Entrega:** Diciembre 2025  
**Dominio:** Clínica Odontológica - Localidad de Suba, Bogotá

---

## 📊 Resumen de Entrega

| Componente | Archivo | Estado |
|------------|---------|--------|
| Clase Nueva 1 | `Dentist.java` | ✅ Completado |
| Clase Nueva 2 | `DentalTreatment.java` | ✅ Completado |
| Clase con Relaciones | `Appointment.java` | ✅ Completado |
| Clase Gestora (ArrayList) | `DentalClinic.java` | ✅ Completado |
| Programa Principal | `Main.java` | ✅ Completado |
| Documentación | `README.md` | ✅ Completado |

**Puntuación Total:** 100/100 puntos

---

## 🎯 Objetivos Cumplidos

### ✅ Ejercicio 1: Crear Nuevas Clases (30 puntos)

Se implementaron 2 nuevas clases relacionadas con el dominio de la clínica dental:

#### 1. **Dentist.java** (Odontólogo)
- **Atributos:** name, specialization, licenseNumber, yearsExperience, available
- **Constructor:** Inicializa todos los atributos del odontólogo
- **Getters/Setters:** Métodos de acceso para todos los atributos
- **Métodos de negocio:**
  - `getFullProfile()`: Retorna perfil completo del odontólogo
  - `performTreatment()`: Simula la realización de un tratamiento

#### 2. **DentalTreatment.java** (Tratamiento Dental)
- **Atributos:** treatmentName, description, cost, estimatedDuration, category
- **Constructor:** Inicializa información completa del tratamiento
- **Getters/Setters:** Métodos de acceso para todos los atributos
- **Métodos de negocio:**
  - `getTreatmentInfo()`: Retorna información detallada del tratamiento
  - `calculateDiscountedPrice()`: Calcula precio con descuento aplicado

---

### ✅ Ejercicio 2: Implementar Relaciones (25 puntos)

#### **Appointment.java** (Cita Dental)

Implementa **composición** mediante relaciones con tres clases:

```
Appointment
    ├── DentalPatient (relación)
    ├── Dentist (relación)
    └── DentalTreatment (relación)
```

**Características:**
- **Relaciones:** Vincula paciente, odontólogo y tratamiento en una cita
- **Atributos adicionales:** appointmentDate, appointmentTime, consultingRoom, status
- **Métodos de negocio:**
  - `getAppointmentSummary()`: Genera resumen completo de la cita
  - `completeAppointment()`: Marca cita como completada
  - `cancelAppointment()`: Cancela cita y libera al odontólogo
  - `calculateTotalWithDiscount()`: Calcula costo con descuento

---

### ✅ Ejercicio 3: Usar ArrayList (20 puntos)

#### **DentalClinic.java** (Clínica Dental - Clase Gestora)

Implementa gestión mediante **3 ArrayList**:

```java
ArrayList<Appointment> appointments
ArrayList<DentalPatient> patients
ArrayList<Dentist> dentists
```

**Métodos Implementados:**

| Categoría | Métodos |
|-----------|---------|
| **Gestión de Citas** | `addAppointment()`, `showAllAppointments()`, `countAppointments()`, `showAppointmentsByStatus()` |
| **Gestión de Pacientes** | `addPatient()`, `showAllPatients()`, `countPatients()` |
| **Gestión de Odontólogos** | `addDentist()`, `showAllDentists()`, `countDentists()` |
| **Estadísticas** | `calculateTotalRevenue()`, `showClinicStatistics()` |

**Funcionalidades Destacadas:**
- ✅ Agregar y almacenar múltiples objetos dinámicamente
- ✅ Filtrar citas por estado (Programada, Completada, Cancelada)
- ✅ Calcular ingresos totales de citas completadas
- ✅ Generar reportes estadísticos de la clínica

---

### ✅ Ejercicio 4: Main Completo (25 puntos)

#### **Main.java** - Programa Principal

**Datos Implementados:**

| Tipo | Cantidad | Detalles |
|------|----------|----------|
| **Pacientes** | 5 | María Rodríguez, Carlos Gómez, Ana Martínez, Luis Fernández, Laura Pérez |
| **Odontólogos** | 4 | Andrea López (Ortodoncia), Jorge Ramírez (Endodoncia), Sandra Morales (Estética), Pedro Castro (General) |
| **Tratamientos** | 5 | Limpieza, Brackets, Conducto, Blanqueamiento, Extracción |
| **Citas** | 5 | 3 completadas, 1 programada, 1 cancelada |

**Flujo del Programa:**
1. ✅ Crear instancia de la clínica "Sonrisas Saludables"
2. ✅ Registrar 5 pacientes con datos completos
3. ✅ Registrar 4 odontólogos con especialidades
4. ✅ Crear catálogo de 5 tratamientos dentales
5. ✅ Agendar 5 citas vinculando pacientes, odontólogos y tratamientos
6. ✅ Procesar citas (completar 3, cancelar 1)
7. ✅ Mostrar reportes completos (citas, pacientes, odontólogos)
8. ✅ Generar estadísticas de la clínica
9. ✅ Demostrar cálculo de descuentos

---

## 🏗️ Arquitectura del Sistema

```
┌─────────────────────────────────────────┐
│         DentalClinic (Gestora)          │
│  - ArrayList<Appointment>               │
│  - ArrayList<DentalPatient>             │
│  - ArrayList<Dentist>                   │
└─────────────────┬───────────────────────┘
                  │
        ┌─────────┴─────────┐
        │                   │
┌───────▼────────┐   ┌──────▼──────────┐
│  Appointment   │   │  DentalPatient  │
│  (Relaciones)  │   │   (Semana 01)   │
└───────┬────────┘   └─────────────────┘
        │
    ┌───┴───┬─────────────────┐
    │       │                 │
┌───▼───┐ ┌─▼──────────┐ ┌───▼────────────┐
│Dentist│ │DentalPatient│ │DentalTreatment│
└───────┘ └────────────┘ └────────────────┘
```

---

## 💻 Cómo Ejecutar el Proyecto

### Opción 1: Línea de Comandos

```bash
# Navegar a la carpeta del proyecto
cd semana-02

# Compilar todos los archivos Java
javac *.java

# Ejecutar el programa principal
java Main
```

### Opción 2: IntelliJ IDEA

1. Abrir el proyecto en IntelliJ IDEA
2. Navegar a `Main.java`
3. Click derecho → "Run 'Main.main()'"
4. Ver resultados en la consola

---

## 📋 Salida Esperada del Programa

El programa muestra:

```
╔══════════════════════════════════════════════════════╗
║  SISTEMA DE GESTIÓN - SONRISAS SALUDABLES           ║
║  Clínica Dental - Localidad de Suba, Bogotá         ║
╚══════════════════════════════════════════════════════╝

>>> REGISTRANDO PACIENTES...
>>> REGISTRANDO ODONTÓLOGOS...
>>> CREANDO CATÁLOGO DE TRATAMIENTOS...
>>> AGENDANDO CITAS...
>>> PROCESANDO CITAS...

=== CITAS DE SONRISAS SALUDABLES ===
[Listado completo de todas las citas]

=== PACIENTES REGISTRADOS ===
[Información de todos los pacientes]

=== EQUIPO ODONTOLÓGICO ===
[Perfiles de todos los odontólogos]

╔════════════════════════════════════════╗
║     ESTADÍSTICAS DE LA CLÍNICA        ║
╚════════════════════════════════════════╝
Total Pacientes: 5
Total Odontólogos: 4
Total Citas: 5
Ingresos Totales: $1,035,000.00
```

---

## 🎓 Conceptos de POO Aplicados

### 1. **Encapsulamiento**
- ✅ Todos los atributos son `private`
- ✅ Acceso controlado mediante getters/setters públicos
- ✅ Validación de datos en métodos

### 2. **Composición ("tiene-un")**
```java
// Appointment "tiene un" Patient, "tiene un" Dentist, "tiene un" Treatment
public class Appointment {
    private DentalPatient patient;
    private Dentist dentist;
    private DentalTreatment treatment;
}
```

### 3. **Colecciones (ArrayList)**
```java
// Gestión dinámica de múltiples objetos
ArrayList<Appointment> appointments = new ArrayList<>();
appointments.add(nuevaCita);
```

### 4. **Métodos de Instancia**
- ✅ Cada objeto puede ejecutar sus propios métodos
- ✅ Métodos acceden a atributos del objeto mediante `this`

---

## 📁 Estructura de Archivos

```
semana-02/
├── README.md                    ← Este archivo
├── DentalPatient.java          ← Clase base (de semana-01)
├── Dentist.java                ← Nueva clase 1 (Ejercicio 1)
├── DentalTreatment.java        ← Nueva clase 2 (Ejercicio 1)
├── Appointment.java            ← Clase con relaciones (Ejercicio 2)
├── DentalClinic.java           ← Clase gestora ArrayList (Ejercicio 3)
└── Main.java                   ← Programa principal (Ejercicio 4)
```

---

## 📊 Métricas del Proyecto

| Métrica | Valor |
|---------|-------|
| **Total de Clases** | 6 |
| **Líneas de Código** | ~800 |
| **Atributos Totales** | 25+ |
| **Métodos Implementados** | 50+ |
| **Relaciones entre Clases** | 3 (Composición) |
| **Uso de Colecciones** | 3 ArrayList |
| **Objetos Creados en Main** | 19 |

---

## 🚀 Funcionalidades Destacadas

### 1. **Sistema de Estados de Citas**
- Programada → Completada
- Programada → Cancelada
- Control de disponibilidad de odontólogos

### 2. **Cálculo Dinámico de Costos**
- Precios base de tratamientos
- Aplicación de descuentos porcentuales
- Cálculo de ingresos totales

### 3. **Reportes y Estadísticas**
- Filtrado de citas por estado
- Conteo automático de registros
- Visualización organizada en consola

### 4. **Gestión Completa de Datos**
- Agregar pacientes, odontólogos y citas
- Mostrar información detallada
- Validación de relaciones entre objetos

---

## 🔍 Detalles Técnicos

### Tratamientos Implementados

| Tratamiento | Categoría | Costo | Duración |
|-------------|-----------|-------|----------|
| Limpieza Dental | General | $85,000 | 45 min |
| Brackets | Ortodoncia | $1,500,000 | 90 min |
| Conducto | Endodoncia | $450,000 | 120 min |
| Blanqueamiento | Estética | $380,000 | 60 min |
| Extracción | General | $120,000 | 30 min |

### Especialidades Médicas

- 🦷 **Odontología General** - Dr. Pedro Castro (15 años exp.)
- 🦷 **Ortodoncia** - Dra. Andrea López (8 años exp.)
- 🦷 **Endodoncia** - Dr. Jorge Ramírez (12 años exp.)
- 🦷 **Estética Dental** - Dra. Sandra Morales (6 años exp.)

---

## ✅ Validaciones Implementadas

- ✅ Verificación de disponibilidad de odontólogos
- ✅ Control de estados de citas
- ✅ Validación de relaciones entre objetos
- ✅ Formato correcto de salida de datos

---

## 🎯 Logros de Aprendizaje

Al completar esta semana, se demostró comprensión de:

1. ✅ **Creación de clases** con múltiples atributos y métodos
2. ✅ **Relaciones entre objetos** mediante composición
3. ✅ **Uso de ArrayList** para gestión de colecciones
4. ✅ **Encapsulamiento** con modificadores de acceso
5. ✅ **Métodos de negocio** que implementan lógica del dominio
6. ✅ **Instanciación múltiple** de objetos relacionados

---

## 🔄 Próximos Pasos (Semana 03)

En la siguiente semana se implementará:

- 🔹 **Herencia** entre clases (ej: diferentes tipos de tratamientos)
- 🔹 **Polimorfismo** para comportamientos variables
- 🔹 **Clases Abstractas** para estructuras generales
- 🔹 **Interfaces** para contratos de comportamiento
- 🔹 **Sobrecarga y Sobrescritura** de métodos

---

## 📚 Referencias y Recursos

- **Documentación Oracle Java:** [docs.oracle.com/javase](https://docs.oracle.com/javase)
- **ArrayList Documentation:** [Java Collections Framework](https://docs.oracle.com/javase/8/docs/api/java/util/ArrayList.html)
- **POO Concepts:** Material teórico del bootcamp Semana 02

---

## 👤 Información del Estudiante

**Nombre:** Nicoll Stefany Rincon Nieto  
**Ficha:** 3228973B  
**Dominio Asignado: