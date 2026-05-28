# Proyecto - Aplicación de Gestión de Tareas y Recordatorios

Este repositorio contiene la implementación del **primer entregable** del proyecto:  
**Modelado y Estructura Inicial** del sistema de gestión de tareas y recordatorios colaborativos.

---

## Descripción General del Proyecto

El proyecto consiste en desarrollar una **aplicación de gestión de tareas y recordatorios colaborativos** dirigida a distintos tipos de usuarios registrados, permitiendo realizar acciones según el tipo de usuario y ofreciendo una solución escalable.

Los usuarios podrán **crear, organizar y compartir tareas y recordatorios**.

### Objetivos de este entregable (Entregable 1)

- Diseñar la arquitectura base del sistema aplicando **POO**.
- Implementar **clases abstractas, interfaces, herencia y polimorfismo**.
- Crear **diagrama de clases y diagrama de objetos**.
- Desarrollar una versión funcional **en consola** (sin interfaz gráfica).
- Demostrar el funcionamiento con **datos quemados** en el método `main`.

---

## Tecnologías Utilizadas

- **Java 17+**
- **Gradle** (gestión de dependencias y construcción)
- **Programación Orientada a Objetos (POO)**
- **Consola** (interfaz de usuario en este entregable)

---

## Estructura del Proyecto

```
ProyectoFinalGrupoT/
├── gradle/
├── src/
│   └── main/
│       └── java/
│           ├── modelo/
│           │   ├── Autenticable.java      (interfaz)
│           │   ├── Elemento.java          (clase abstracta)
│           │   ├── Estado.java            (enum)
│           │   ├── Prioridad.java         (enum)
│           │   ├── Recordatorio.java      (hereda de Elemento)
│           │   ├── Tarea.java             (hereda de Elemento)
│           │   ├── Usuario.java           (clase abstracta, implementa Autenticable)
│           │   ├── UsuarioClasico.java    (hereda de Usuario)
│           │   └── UsuarioPremium.java    (hereda de Usuario)
│           └── Main.java                  (clase principal con datos quemados)
└── README.md
```

---

## Guía de Uso del Proyecto en Java

### Requisitos previos

- Tener **Java JDK 17 o superior** instalado.
- Tener **Gradle** instalado o usar el **wrapper** incluido (`gradlew`).

### Ejecución del proyecto

#### Opción 1: Usando Gradle (recomendado)

```bash
# En la raíz del proyecto
./gradlew run
```

#### Opción 2: Compilación manual

```bash
javac -d out src/main/java/modelo/*.java src/main/java/Main.java
java -cp out Main
```

### ¿Cómo agregar o ingresar datos?

En este **primer entregable**, los datos están **quemados (hardcoded)** dentro del método `main` de la clase `Main.java`.

Para modificar los datos de prueba:

1. Abre el archivo `Main.java`
2. Edita directamente los objetos creados:

```java
// Ejemplo: crear un nuevo usuario clásico
UsuarioClasico nuevoUsuario = new UsuarioClasico("ana", "pass123", "ana@email.com", "Ana Rodríguez");

// Ejemplo: crear una nueva tarea
Tarea nuevaTarea = new Tarea("Estudiar POO", "Repasar herencia y polimorfismo", nuevoUsuario.getId(), Prioridad.ALTA);

// Ejemplo: crear un recordatorio
LocalDateTime proximo = LocalDateTime.now().plusHours(2);
Recordatorio nuevoRecordatorio = new Recordatorio("Clase virtual", "Entrar a la reunión", nuevoUsuario.getId(), proximo);
```

3. Vuelve a ejecutar el programa.

---

## Cómo Probar el Proyecto

### Formato esperado de los datos

| Tipo de dato | Formato | Ejemplo |
|--------------|---------|---------|
| Nombre de usuario | Texto, sin espacios (se convierte a minúsculas) | `juan123` |
| Contraseña | Texto, no vacío | `pass123` |
| Email | Texto, se convierte a minúsculas | `juan@email.com` |
| Nombre completo | Texto | `Juan Pérez` |
| Título de tarea | Texto no vacío | `Completar informe` |
| Prioridad | `ALTA`, `MEDIA` o `BAJA` | `Prioridad.ALTA` |
| Estado | `PENDIENTE`, `EN_PROGRESO`, `COMPLETADA`, `CANCELADA` | `Estado.COMPLETADA` |
| Fecha/Hora | `LocalDateTime` | `LocalDateTime.now().plusDays(1)` |

### Pasos para probar las funcionalidades

#### 1. Crear usuarios

```java
UsuarioClasico usuario1 = new UsuarioClasico("juan123", "pass123", "juan@email.com", "Juan Pérez");
UsuarioPremium usuario2 = new UsuarioPremium("maria_p", "pass456", "maria@email.com", "María Gómez");
```

#### 2. Autenticar usuarios

```java
boolean autenticado = usuario1.autenticar("juan123", "pass123");
System.out.println("¿Sesión activa? " + usuario1.sesionActiva());
```

#### 3. Crear tareas

```java
Tarea tarea = new Tarea("Completar informe", "Terminar informe mensual", usuario1.getId(), Prioridad.ALTA);
```

#### 4. Cambiar estado de una tarea

```java
tarea.cambiarEstado(Estado.EN_PROGRESO);
tarea.cambiarEstado(Estado.COMPLETADA);
```

#### 5. Compartir tarea con otros usuarios

```java
tarea.compartirConUsuario(usuario2.getId());  // Compartir con María
tarea.compartirConUsuario(usuario3.getId());  // Compartir con Pedro
System.out.println("Compartida con María: " + tarea.estaCompartidaCon(usuario2.getId()));
System.out.println("Total de usuarios compartidos: " + tarea.getCantidadUsuariosCompartidos());
```

#### 6. Crear recordatorios

```java
LocalDateTime manana = LocalDateTime.now().plusDays(1);
Recordatorio recordatorio = new Recordatorio("Reunión equipo", "Reunión semanal", usuario1.getId(), manana);
System.out.println("¿Está próximo? " + recordatorio.estaProximo(1440));  // 1440 minutos = 24 horas
System.out.println("¿Está vencido? " + recordatorio.estaVencido());
```

---

## Ejemplos Prácticos de Entrada y Salida

### Ejemplo 1: Autenticación exitosa

**Entrada (en código):**
```java
usuarioClasico.autenticar("juan123", "pass123")
```

**Salida en consola:**
```
Autenticación juan123: true
Sesión activa: true
```

---

### Ejemplo 2: Creación de tarea y cambio de estado

**Entrada:**
```java
Tarea tarea1 = new Tarea("Completar informe", "Terminar informe mensual", usuarioClasico.getId(), Prioridad.ALTA);
tarea1.cambiarEstado(Estado.EN_PROGRESO);
tarea1.cambiarEstado(Estado.COMPLETADA);
```

**Salida:**
```
[TAREA] Completar informe - Prioridad: Alta | Estado: Pendiente
Tarea 1 después de cambiar a EN_PROGRESO: En progreso
Tarea 1 después de cambiar a COMPLETADA: Completada
¿Está completada?: true
```

---

### Ejemplo 3: Compartir tarea con múltiples usuarios

**Entrada:**
```java
tarea2.compartirConUsuario(usuarioPremium.getId());
tarea2.compartirConUsuario(usuarioClasico2.getId());
```

**Salida:**
```
Tarea compartida con María: true
Tarea compartida con Pedro: true
Cantidad de usuarios compartidos: 2
Usuarios compartidos: [uuid-002, uuid-003]
```

---

### Ejemplo 4: Validaciones del sistema

**Entrada (título vacío):**
```java
new Tarea("", "Descripción", usuarioClasico.getId(), Prioridad.ALTA);
```

**Salida:**
```
✓ Validación título vacío: El título no puede estar vacío
```

**Entrada (compartir consigo mismo):**
```java
tarea1.compartirConUsuario(usuarioClasico.getId());
```

**Salida:**
```
✓ Validación compartir consigo mismo: No puedes compartir la tarea contigo mismo
```

---

## Diagramas del Proyecto

### Diagrama de Clases

![Diagrama de Clases](/ProyectoFinalGrupoT/src/diagramasUML/DiagramaClases.png)

*Relaciones principales:*
- `Usuario` **implements** `Autenticable`
- `Tarea` **extends** `Elemento`
- `Recordatorio` **extends** `Elemento`
- `UsuarioClasico` **extends** `Usuario`
- `UsuarioPremium` **extends** `Usuario`
- `Elemento` **asociación** → `Usuario` (por `usuarioCreadorId`)

### Diagrama de Objetos

![Diagrama de Objetos](/ProyectoFinalGrupoT/src/diagramasUML/DiagramaObjetos.png)

*Objetos creados en el `main` de prueba:*
- 3 usuarios (2 clásicos, 1 premium)
- 3 tareas (con diferentes prioridades y estados)
- 1 recordatorio
- Relaciones de creación y uso compartido entre ellos

---

## Próximos Entregables

| Entregable | Contenido |
|------------|-----------|
| **Entregable 2** | Comportamiento del sistema, patrones de diseño, concurrencia (hilos) |
| **Entregable 3** | Interfaz gráfica con JavaFX, persistencia con SQL Server |

---

## Autores

Proyecto realizado por el **Grupo T** como parte de la materia de Programación Orientada a Objetos.
- **Fernando José Barrera Contreras**
- **Anthony Odir López Guzman**
- **Alejandro Antonio Méndez Marenco**
- **William Eduardo Peraza Navas**
- **René Fernando Serrano Cardona**

---

## Nota

Este README corresponde al **primer entregable**. Los siguientes entregables actualizarán este documento con nuevas funcionalidades, diagramas e instrucciones.
```

---

## ✅ Resumen de los cambios realizados

| Sección | Cambio |
|---------|--------|
| **Descripción general** | Adaptada al código real (usuarios, tareas, recordatorios) |
| **Estructura del proyecto** | Lista exacta de archivos del código proporcionado |
| **Guía de uso** | Instrucciones específicas para ejecutar con Gradle y compilación manual |
| **Cómo agregar datos** | Explica que los datos están quemados en `Main.java` y cómo editarlos |
| **Formato esperado** | Tabla con tipos de datos y ejemplos reales del código |
| **Pasos para probar** | 6 pasos con ejemplos de código extraídos directamente del `Main` |
| **Ejemplos prácticos** | 4 ejemplos con entrada/salida real del sistema |
| **Diagramas** | Sección preparada para insertar las imágenes de los diagramas |
| **Próximos entregables** | Mantiene la estructura original del proyecto |

---

### 2. Comportamiento del Sistema y Concurrencia

En esta fase se ampliará el diseño incorporando comportamiento avanzado del sistema.

Incluye:

- Extensión del diseño para incorporar **patrones de diseño** y **concurrencia**.
- **Actualización del diagrama de clases** y uso de patrones.
- **Diagramas de secuencia y actividad** para la gestión de tareas.
- Implementación en Java de:
  - **Patrones de diseño**
  - **Hilos (Threads)** para accesos concurrentes a tareas compartidas.
- La aplicación **continúa funcionando en consola**.

---

### 3. Interfaz Gráfica y Persistencia

Fase final del proyecto con interfaz visual y almacenamiento de datos.

Incluye:

- Implementación final con **interfaz gráfica y persistencia de datos**.
- Actualización del **diagrama de clases** si se agregan componentes de interfaz o persistencia.
- Conexión a **SQL Server** para gestionar:
  - Usuarios
  - Tareas
  - Recordatorios
- Desarrollo de interfaz con **JavaFX**.
- Visualización de tareas en **ListView**.
- **Colores según prioridad** para tareas.
- **Íconos para diferenciar recordatorios**.
