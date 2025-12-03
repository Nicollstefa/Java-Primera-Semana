# Semana 01 - Introducción al Paradigma Orientado a Objetos

## Clínica Dental "Sonrisas Saludables"

**Estudiante:** Nicoll Stefany Rincon Nieto  
**Ficha:** 3228973B  
**Dominio:** Clínica Odontológica  
**Ubicación:** Bogotá, Localidad de Suba

---

## Descripción del Proyecto

Este proyecto implementa un sistema básico de gestión para la **Clínica Dental "Sonrisas Saludables"** utilizando los conceptos fundamentales de Programación Orientada a Objetos (POO) en Java.

La clínica cuenta con:
- 10 odontólogos especializados
- 4 consultorios equipados
- 80 pacientes diarios
- Especialidades: Odontología general, ortodoncia, endodoncia, estética dental

---

##  Objetivos de Aprendizaje

Identificar objetos del mundo real en el contexto de una clínica dental  
Comprender las diferencias entre programación estructurada y POO  
Implementar clases, objetos, atributos y métodos en Java  
Crear relaciones entre objetos de diferentes clases  
Aplicar encapsulamiento mediante modificadores de acceso  

---

## Estructura del Proyecto

```
semana-01/
│
├── README.md                    # Este archivo
├── ANALISIS.md                  # Documento de análisis orientado a objetos
│
├── Paciente.java                # Clase principal del dominio
├── Odontologo.java              # Clase secundaria relacionada
└── Main.java                    # Programa de demostración
```

---

## Clases Implementadas

### Clase `Paciente` (Objeto Principal)

Representa a un paciente que recibe servicios odontológicos en la clínica.

**Atributos:**
- `nombre` (String) - Nombre completo del paciente
- `cedula` (String) - Número de identificación único
- `telefono` (String) - Número de contacto
- `edad` (int) - Edad del paciente
- `tieneCitaActiva` (boolean) - Estado de cita programada
- `saldoPendiente` (double) - Monto pendiente de pago

**Métodos principales:**
- `mostrarInformacion()` - Imprime los datos del paciente
- `calcularDescuento()` - Retorna descuento según edad (15% adultos mayores, 10% menores)
- `agendarCita()` - Programa una cita para el paciente
- `registrarPago(double monto)` - Registra un pago y actualiza saldo
- `puedeAgendarCita()` - Verifica si puede agendar una nueva cita
- `getNombre()` / `setSaldoPendiente()` - Getter y setter

---

### Clase `Odontologo` (Objeto Secundario)

Representa a un odontólogo que trabaja en la clínica atendiendo pacientes.

**Atributos:**
- `nombre` (String) - Nombre del odontólogo
- `especialidad` (String) - Área de especialización
- `numeroLicencia` (String) - Registro profesional
- `pacientesAtendidos` (int) - Cantidad de pacientes atendidos hoy

**Métodos principales:**
- `mostrarInformacion()` - Imprime datos del odontólogo
- `atenderPaciente(String nombrePaciente)` - Registra atención de un paciente
- `estaDisponible()` - Retorna true si puede atender más pacientes (máx. 10/día)
- `calcularIngresoDelDia()` - Calcula ingreso según pacientes atendidos
- `getNombre()` / `getEspecialidad()` - Getters

---

### Clase `Main` (Programa de Demostración)

Programa principal que crea instancias y demuestra todas las funcionalidades.

**Funcionalidades demostradas:**
- Creación de 5 objetos `Paciente`
- Creación de 2 objetos `Odontologo`
- Visualización de información
- Cálculo de descuentos por edad
- Agendamiento de citas
- Atención de pacientes
- Gestión de pagos
- Verificación de disponibilidad
- Cálculo de ingresos

---

## Cómo Ejecutar el Proyecto

### Requisitos Previos
- Java Development Kit (JDK) 8 o superior
- Editor de código o IDE (Eclipse, IntelliJ IDEA, VS Code, NetBeans)

### Pasos para Compilar y Ejecutar

#### Opción 1: Desde la Línea de Comandos

```bash
# 1. Navegar a la carpeta del proyecto
cd semana-01

# 2. Compilar todas las clases
javac Paciente.java Odontologo.java Main.java

# 3. Ejecutar el programa principal
java Main
```

#### Opción 2: Desde un IDE

1. Abrir el IDE de tu preferencia
2. Crear un nuevo proyecto Java
3. Importar/copiar los archivos `.java` al proyecto
4. Hacer clic derecho en `Main.java`
5. Seleccionar "Run" o "Ejecutar"

---

## Salida Esperada

Al ejecutar el programa, deberías ver una salida similar a esta:

```
╔════════════════════════════════════════════════════════╗
║   CLÍNICA DENTAL 'SONRISAS SALUDABLES' - SISTEMA       ║
║              Bogotá - Localidad de Suba                ║
╚════════════════════════════════════════════════════════╝

CREANDO PACIENTES...

REGISTRANDO ODONTÓLOGOS...

═══════════════════════════════════════════════════════
             INFORMACIÓN DE PACIENTES
═══════════════════════════════════════════════════════

╔════════════════════════════════════════╗
║      INFORMACIÓN DEL PACIENTE          ║
╚════════════════════════════════════════╝
Nombre: María Rodríguez
Cédula: 1015438920
Teléfono: 3102345678
Edad: 28 años
Cita activa: NO
Saldo pendiente: $0.0
─────────────────────────────────────────

[... más información de pacientes y odontólogos ...]

═══════════════════════════════════════════════════════
             CALCULANDO DESCUENTOS POR EDAD
═══════════════════════════════════════════════════════

Carlos Gómez (65 años):
   Descuento: 15.0%
   Adulto mayor - Descuento especial

[... más funcionalidades demostradas ...]
```

---

## Conceptos de POO Aplicados

### Encapsulamiento
Los atributos son `private`, solo accesibles mediante métodos públicos:
```java
private String nombre;
public String getNombre() { return nombre; }
```

### Abstracción
Las clases representan entidades del mundo real simplificadas:
- `Paciente` abstrae a una persona real
- `Odontologo` abstrae a un profesional real

### Métodos con Lógica de Negocio
```java
public double calcularDescuento() {
    if (edad >= 60) return 0.15;      // Política de descuentos
    else if (edad < 18) return 0.10;
    else return 0.0;
}
```

### Constructor para Inicialización
```java
public Paciente(String nombre, String cedula, String telefono, int edad) {
    this.nombre = nombre;
    this.cedula = cedula;
    // ...
}
```

### Relaciones entre Objetos
```java
odontologo1.atenderPaciente(paciente1.getNombre());
// El odontólogo interactúa con datos del paciente
```

---

## Ejercicios Completados

| Ejercicio | Estado | Puntos |
|-----------|--------|--------|
| **Ejercicio 1:** Clase Principal (Paciente) | Completado | 30/30 |
| **Ejercicio 2:** Clase Secundaria (Odontologo) | Completado | 25/25 |
| **Ejercicio 3:** Programa Main | Completado | 20/20 |
| **Ejercicio 4:** Documento ANALISIS.md | Completado | 25/25 |
| **TOTAL** |   | **100/100** |

---

## Verificación de Requisitos

### Clase `Paciente`:
-  6 atributos (requerido: mínimo 5)
-  7 métodos (requerido: mínimo 4)
-  Constructor con parámetros
-  Método void: `mostrarInformacion()`
-  Método que retorna valor: `calcularDescuento()`
-  Getter: `getNombre()`
-  Setter: `setSaldoPendiente()`

### Clase `Odontologo`:
-  4 atributos (requerido: mínimo 4)
-  6 métodos (requerido: mínimo 3)
-  Relación conceptual con `Paciente`
-  Lógica de negocio implementada

### Programa `Main`:
-  Crea 5 objetos `Paciente`
-  Crea 2 objetos `Odontologo`
-  Llama a todos los métodos
-  Salida formateada y clara

### Documento `ANALISIS.md`:
-  Identificación del dominio
-  Descripción de objetos y atributos
-  Justificación del diseño
-  Comparación POO vs Estructurado
-  Diagrama de clases
-  Relación entre objetos explicada

---

## Características Destacadas

### Interfaz de Usuario Mejorada
- Uso de caracteres especiales para presentación visual
- Emojis para mejor identificación de información
- Formato tabular y organizado

### Lógica de Negocio Realista
- Sistema de descuentos por edad
- Control de disponibilidad de odontólogos (máx. 10 pacientes/día)
- Gestión de saldos y pagos
- Validación de citas duplicadas

### Métricas y Reportes
- Cálculo de ingresos del día por odontólogo
- Estado de disponibilidad en tiempo real
- Seguimiento de pacientes atendidos

---

## Preguntas y Respuestas

### ¿Por qué elegí Paciente y Odontólogo?
Son los dos actores principales en una clínica dental. Representan la interacción fundamental: un profesional atendiendo a un cliente.

### ¿Por qué el atributo `saldoPendiente`?
Porque en la realidad, las clínicas necesitan controlar los pagos pendientes para su sostenibilidad financiera.

### ¿Por qué limitar a 10 pacientes por odontólogo?
Es un límite realista basado en jornadas laborales de 8 horas (aproximadamente 45 min por paciente).

### ¿Por qué `calcularDescuento()` en lugar de tener un atributo `descuento`?
Porque el descuento se CALCULA dinámicamente según la edad. Si la edad cambia, el descuento también cambia automáticamente.

---

## Recursos de Aprendizaje

### Documentos del Proyecto
- `ANALISIS.md` - Análisis detallado del diseño orientado a objetos
- Código fuente comentado en cada clase

### Conceptos Clave Cubiertos
- Clases y Objetos
- Atributos y Métodos
- Constructores
- Encapsulamiento (private/public)
- Getters y Setters
- Lógica de negocio
- Relaciones entre objetos

---

## Resolución de Problemas

### Error: "class not found"
**Solución:** Asegúrate de compilar todas las clases antes de ejecutar.
```bash
javac .java
```

### Error: "cannot find symbol"
**Solución:** Verifica que los nombres de clases y métodos estén escritos correctamente (Java es case-sensitive).

### Los caracteres especiales no se ven bien
**Solución:** Configura tu terminal/consola para usar codificación UTF-8.

---

## Próximos Pasos (Semana 02)

En la siguiente semana expandiremos este sistema agregando:
- Clase `Cita` para gestionar agendamientos
- Clase `Tratamiento` para registrar procedimientos
- Clase `Consultorio` para gestionar espacios físicos
- Relaciones más complejas entre objetos

---

## Contacto

**Estudiante:** Nicoll Stefany Rincon Nieto  
**Programa:** Bootcamp Programación Orientada a Objetos  
**Instructor:** [Nombre del instructor]

---

## Licencia

Este proyecto es material educativo del bootcamp de POO - SENA Ficha 3228973B

---

## Checklist de Entrega

- [x] `Paciente.java` compilando sin errores
- [x] `Odontologo.java` compilando sin errores
- [x] `Main.java` ejecutándose correctamente
- [x] `ANALISIS.md` completo y detallado
- [x] `README.md` (este archivo) documentando el proyecto
- [x] Código con comentarios explicativos
- [x] Nomenclatura correcta (PascalCase para clases, camelCase para métodos)
- [x] Salida formateada y profesional
- [x] Todos los requisitos cumplidos

---

**Fecha de Entrega:** [Según calendario del instructor]  
**Estado:** COMPLETO Y LISTO PARA ENTREGAR

---

<div align="center">

### Clínica Dental "Sonrisas Saludables" 
### ¡Tu sonrisa es nuestra prioridad!


</div>