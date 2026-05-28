# Análisis Técnico Completo
## Sistema de Gestión de Tareas y Recordatorios

**Proyecto:** ProyectoFinalGrupoT  
**Versión:** 1.0 - Entregable 2 (Con Patrones de Diseño y Concurrencia)  
**Fecha de Análisis:** 2026  
**Grupo Responsable:** Grupo T (Ingeniería de Software)

---

## Tabla de Contenidos

1. [Resumen General del Proyecto](#1-resumen-general-del-proyecto)
2. [Arquitectura del Proyecto](#2-arquitectura-del-proyecto)
3. [Patrones de Diseño Utilizados](#3-patrones-de-diseño-utilizados)
4. [Hilos, Concurrencia y Procesos](#4-hilos-concurrencia-y-procesos)
5. [Componentes Importantes](#5-explicación-de-componentes-importantes)
6. [Flujo Interno del Sistema](#6-flujo-interno-del-sistema)
7. [Tecnologías Utilizadas](#7-tecnologías-utilizadas)
8. [Buenas Prácticas y Calidad del Código](#8-buenas-prácticas-y-calidad-del-código)
9. [Posibles Problemas y Limitaciones](#9-posibles-problemas-y-limitaciones)
10. [Conclusión](#10-conclusión)

---

## 1. Resumen General del Proyecto

### ¿Qué hace el sistema?

El Sistema de Gestión de Tareas y Recordatorios es una aplicación Java orientada a objetos que permite a usuarios registrados crear, organizar, compartir y gestionar tareas y recordatorios. La aplicación implementa un modelo de dos tipos de usuarios con capacidades diferenciadas: usuarios clásicos con funcionalidades básicas y usuarios premium con características avanzadas de colaboración.

### Objetivo principal

Proporcionar una solución escalable de gestión colaborativa de tareas que demuestre la aplicación de principios sólidos de POO, patrones de diseño y programación concurrente mediante hilos (threads) en Java.

### Tipo de aplicación

Aplicación de consola (CLI) basada en datos quemados (hardcoded) en fase de prueba. Fue inicialmente concebida como un entregable educativo que progresará hacia una interfaz gráfica (JavaFX) en entregables posteriores.

### Flujo general de funcionamiento

1. **Creación de usuarios** (clásicos o premium)
2. **Autenticación de usuarios** mediante credenciales
3. **Creación de tareas y recordatorios** por los usuarios
4. **Gestión del estado de tareas** (pendiente → en progreso → completada)
5. **Compartición de tareas** entre usuarios (según tipo)
6. **Ejecución paralela de procesos** mediante hilos:
   - Procesamiento de tareas
   - Notificaciones de cambios de estado
   - Verificación de recordatorios
   - Ordenamiento automático de tareas
7. **Generación de reportes** y listados ordenados

---

## 2. Arquitectura del Proyecto

### Estructura organizacional

El proyecto sigue una arquitectura de capas basada en paquetes temáticos que separan responsabilidades según su propósito:

#### Paquetes Principales:

```
org.example.models      - Clases modelo (entidades del dominio)
org.example.catalog     - Enumeraciones (Estados y Prioridades)
org.example.patterns    - Implementaciones de patrones de diseño
org.example.services    - Gestores y servicios de negocio
org.example.threads     - Implementaciones concurrentes (Runnable)
org.example.ui          - Presentación y entrada de datos
```

### Estructura de carpetas

```
ProyectoFinalGrupoT/
├── src/main/java/org/example/
│   ├── models/
│   │   ├── Autenticable.java          (interfaz)
│   │   ├── Elemento.java              (clase abstracta)
│   │   ├── Usuario.java               (clase abstracta)
│   │   ├── UsuarioClasico.java        (hereda Usuario)
│   │   ├── UsuarioPremium.java        (hereda Usuario)
│   │   ├── Tarea.java                 (hereda Elemento)
│   │   └── Recordatorio.java          (hereda Elemento)
│   ├── catalog/
│   │   ├── Estado.java
│   │   └── Prioridad.java
│   ├── patterns/
│   │   ├── factory/
│   │   │   ├── usuario/
│   │   │   │   ├── UsuarioFactory.java
│   │   │   │   ├── UsuarioClasicoFactory.java
│   │   │   │   └── UsuarioPremiumFactory.java
│   │   │   └── elemento/
│   │   │       ├── TareaFactory.java
│   │   │       └── RecordatorioFactory.java
│   │   └── strategy/ordenamiento/
│   │       ├── EstrategiaOrdenamiento.java
│   │       ├── GestorOrdenamiento.java
│   │       ├── OrdenarPorPrioridad.java
│   │       ├── OrdenarPorEstado.java
│   │       └── OrdenarPorFecha.java
│   ├── services/
│   │   ├── GestorTareas.java
│   │   ├── GestorRecordatorios.java
│   │   └── GestorElementos.java
│   ├── threads/
│   │   ├── ProcesadorTareaRunnable.java
│   │   ├── NotificacionCambioEstado.java
│   │   ├── VerificacionRecordatorios.java
│   │   ├── OrdenamientoAutomatico.java
│   │   └── EjecucionTarea.java
│   ├── ui/
│   │   ├── DatosQuemados.java
│   │   └── EntradaDatos.java
│   └── Main.java
├── build.gradle
└── README.md
```

### Responsabilidad de cada módulo

| Módulo | Responsabilidad | Componentes Principales |
|--------|-----------------|------------------------|
| **models** | Define la estructura de datos del dominio | Usuario, Tarea, Recordatorio, Elemento |
| **catalog** | Proporciona catálogos de valores controlados | Estado, Prioridad |
| **patterns** | Implementa patrones de diseño | Factory, Strategy |
| **services** | Gestiona operaciones de negocio | Gestores de tareas y recordatorios |
| **threads** | Ejecuta procesos concurrentes | Procesadores, Notificadores |
| **ui** | Interfaz de usuario | DatosQuemados, EntradaDatos |

### Cómo se comunican las partes del sistema

**Flujo de Comunicación:**

```
Main → DatosQuemados → Factories → Models → Services → Threads
```

1. El `Main` inicia la aplicación llamando a `DatosQuemados.cargarDatos()`
2. `DatosQuemados` utiliza **Factories** para crear usuarios y elementos
3. Las **Factories** construyen instancias de **Models** (Usuario, Tarea, Recordatorio)
4. Los usuarios crean elementos mediante métodos que internamente usan factories
5. Los **Services** (Gestores) reciben y almacenan elementos en memoria
6. Los **Threads** se lanzan para procesar operaciones de forma concurrente
7. Se utilizan métodos `.join()` para sincronizar y esperar a que todos los hilos terminen

---

## 3. Patrones de Diseño Utilizados

### 1. Patrón Factory Method

#### ¿Qué hace?
Define una interfaz para crear objetos, pero permite que las subclases decidan qué clase instanciar. Encapsula la lógica de creación de objetos.

#### ¿Dónde se usa?
- Creación de usuarios: `UsuarioClasicoFactory` y `UsuarioPremiumFactory`
- Creación de elementos: `TareaFactory` y `RecordatorioFactory`

#### ¿Por qué se usa?
Desacopla la creación de objetos del código cliente. Permite cambiar la lógica de creación sin modificar el código que la utiliza.

#### ¿Qué problema resuelve?
Evita dispersar la lógica de instanciación por toda la aplicación. Si posteriormente se necesita agregar validaciones complejas o inicializaciones especiales, solo se modifica la factory.

#### Implementación
```java
// Clase abstracta factory
public abstract class UsuarioFactory {
    public abstract Usuario crearUsuario(String nombreUsuario, 
                                        String contrasena,
                                        String email, 
                                        String nombreCompleto);
}

// Implementación concreta
public class UsuarioClasicoFactory extends UsuarioFactory {
    @Override
    public Usuario crearUsuario(String nombreUsuario, 
                               String contrasena,
                               String email, 
                               String nombreCompleto) {
        return new UsuarioClasico(nombreUsuario, contrasena, 
                                 email, nombreCompleto);
    }
}
```

### 2. Patrón Strategy

#### ¿Qué hace?
Define una familia de algoritmos, encapsula cada uno y los hace intercambiables. Permite que el algoritmo varíe según el cliente.

#### ¿Dónde se usa?
- Ordenamiento de tareas: `OrdenarPorPrioridad`, `OrdenarPorEstado`, `OrdenarPorFecha`
- Gestión de estrategias: `GestorOrdenamiento` implementa el contexto

#### ¿Por qué se usa?
Permite cambiar el algoritmo de ordenamiento sin modificar el código del gestor. Facilita agregar nuevos ordenamientos sin alterar el código existente.

#### Implementación
```java
public interface EstrategiaOrdenamiento {
    List<Tarea> ordenar(List<Tarea> tareas);
}

public class OrdenarPorPrioridad implements EstrategiaOrdenamiento {
    @Override
    public List<Tarea> ordenar(List<Tarea> tareas) {
        tareas.sort((t1, t2) -> 
            Integer.compare(getPriorityOrder(t1), 
                          getPriorityOrder(t2)));
        return tareas;
    }
}
```

### 3. Patrón Template Method

Define el esqueleto de un algoritmo en una clase base, permitiendo que las subclases implementen pasos específicos.

**Ubicación:** Jerarquía de herencia de `Usuario` → `UsuarioClasico`/`UsuarioPremium`

### 4. Patrón Polymorphism (Polimorfismo)

Permite que objetos de diferentes tipos sean tratados uniformemente a través de una interfaz común.

**Implementaciones:**
- `Autenticable` interface
- `EstrategiaOrdenamiento` interface
- `Runnable` interface

---

## 4. Hilos, Concurrencia y Procesos

### ¿Utiliza el proyecto concurrencia?

**SÍ.** El proyecto implementa extensivamente programación concurrente mediante threads (hilos) de Java.

### Tipos de concurrencia utilizados

| Tipo | Descripción | Implementación |
|------|-------------|-----------------|
| **Threads** | Ejecución paralela de múltiples tareas | `Thread` + `Runnable` |
| **Runnable** | Interfaz para definir tareas ejecutables | Implementada por múltiples clases |
| **Join** | Sincronización: esperar a que hilos terminen | `thread.join()` en Main |
| **Sleep** | Delays para simular procesamiento | `Thread.sleep(ms)` |

### Hilos Principales del Sistema

#### 1. ProcesadorTareaRunnable
- **Función:** Procesa una tarea a través de 4 estados secuenciales
- **Pasos:** Asignación → EN_PROGRESO → Ejecución → COMPLETADA
- **Cantidad:** 2 instancias paralelas
- **Riesgo:** Race condition si dos hilos modifican la misma tarea

#### 2. NotificacionCambioEstado
- **Función:** Notifica al creador y usuarios compartidos
- **Proceso:** Itera sobre usuarios y simula notificaciones
- **Cantidad:** 1 instancia

#### 3. VerificacionRecordatorios
- **Función:** Verifica recordatorios y genera alertas
- **Lógica:** Comprueba próximos y vencidos, marca notificados
- **Cantidad:** 1 instancia

#### 4. OrdenamientoAutomatico
- **Función:** Ordena automáticamente tareas
- **Ventaja:** El ordenamiento se ejecuta sin bloquear

### Riesgos potenciales de concurrencia

| Riesgo | Probabilidad | Descripción |
|--------|--------------|-------------|
| **Race Condition** | BAJA | Cada hilo procesa tarea distinta |
| **Deadlock** | MUY BAJA | No hay locks circulares, uso correcto de join() |
| **Data Corruption** | BAJA | ArrayList desde múltiples threads puede causar inconsistencias |

### Beneficios del enfoque

- Las notificaciones se envían sin bloquear el procesamiento
- La verificación de recordatorios ocurre en paralelo
- El ordenamiento se calcula sin interferir con otras operaciones
- Demuestra comprensión de multihilo y sincronización

---

## 5. Explicación de Componentes Importantes

### Clases del Modelo de Dominio

#### Elemento (Clase Abstracta Base)
- **Propósito:** Define la estructura base para Tareas y Recordatorios
- **Atributos:** id (UUID), titulo, descripcion, usuarioCreador, fechas
- **Métodos abstractos:** getTipo(), getInfoAdicional()
- **Validaciones:** Título y descripción no pueden estar vacíos

#### Usuario (Clase Abstracta)
- **Implementa:** `Autenticable`
- **Métodos abstractos:** getTipoUsuario(), getLimiteTareasActivas(), etc.
- **Métodos importantes:** autenticar(), crearTarea(), crearRecordatorio()

#### UsuarioClasico vs UsuarioPremium

| Característica | Clásico | Premium |
|---|---|---|
| Límite de tareas | 10 | Ilimitado |
| Compartir con múltiples | No | Sí |
| Recordatorios colaborativos | No | Sí |

#### Tarea
- **Hereda de:** Elemento
- **Atributos:** estado, prioridad, usuariosCompartidos
- **Operaciones:** cambiarEstado(), compartirConUsuario(), estaActiva()

#### Recordatorio
- **Hereda de:** Elemento
- **Atributos:** fechaHora, notificado, colaborativo
- **Métodos:** estaProximo(), estaVencido(), marcarComoNotificado()

### Servicios y Gestores

#### GestorTareas
- Gestiona la colección en memoria de tareas
- Implementa patrón Strategy para ordenamiento
- Métodos: guardarTarea(), setEstrategia(), ordenar()

#### GestorRecordatorios
- Similar a GestorTareas pero para recordatorios
- Sin estrategia de ordenamiento

---

## 6. Flujo Interno del Sistema

### Inicio de la aplicación paso a paso

1. **Main.main()** ejecuta
2. **DatosQuemados.cargarDatos()** inicializa todo
3. **Autenticación** de usuarios
4. **Creación** de tareas y recordatorios (usando factories)
5. **Guardado** en gestores
6. **Compartición** de tareas entre usuarios
7. **Cambio de estados** (PENDIENTE → EN_PROGRESO → COMPLETADA)
8. **Strategy Pattern** - Ordenamiento de tareas
9. **Lanzamiento de threads** (start())
10. **Sincronización** con join()
11. **Reporte final** de estados

### Viaje de una solicitud de ordenamiento

```
usuario.guardarTarea(gestor, tarea)
    ↓
new GestorOrdenamiento(new OrdenarPorPrioridad())
    ↓
gestorOrdenamiento.ordenar(tareas)
    ↓
EstrategiaOrdenamiento.ordenar(tareas)
    ↓
tareas.sort((t1, t2) → comparar prioridades)
    ↓
En paralelo: OrdenamientoAutomatico thread
```

---

## 7. Tecnologías Utilizadas

### Lenguajes
- **Java 17+** - Lenguaje principal

### Frameworks y Herramientas
- **Gradle 8.x** - Sistema de construcción
- **JUnit 5** - Framework de testing (declarado pero no utilizado en Entregable 2)

### Librerías de Java

| Librería | Uso |
|----------|-----|
| `java.lang` | Thread, Runnable, String |
| `java.time` | LocalDateTime, DateTimeFormatter |
| `java.util` | UUID, List, ArrayList, HashMap |
| `java.util.stream` | Lambdas para sort() |

### Patrones Arquitectónicos
- Programación Orientada a Objetos (POO)
- Factory Pattern
- Strategy Pattern
- Template Method Pattern
- SOLID Principles

---

## 8. Buenas Prácticas y Calidad del Código

### Organización ✓
- Código bien estructurado en paquetes
- Separación clara de responsabilidades
- Nombres descriptivos en español
- Uso de enumeraciones para valores controlados

### Escalabilidad ✓
- Patrones de diseño facilitan extensión
- Sistema de threads es extensible
- Abstracción clara permite migración a BD

### Mantenibilidad ✓
- Responsabilidades bien delegadas
- Interfaces claras
- Métodos cortos y enfocados
- Validación de datos en constructores

### Modularidad ✓
- Desacoplamiento mediante interfaces
- Bajo acoplamiento entre componentes
- Reutilización de código

### Legibilidad ✓
- Nombres de variables significativos
- Métodos con comportamiento claro
- Debug output informativo

### Separación de Responsabilidades

| Componente | Responsabilidad | Cumple SRP? |
|---|---|---|
| Usuario | Autenticación y gestión de elementos | ✓ Sí |
| Tarea | Representa tarea con estado y prioridad | ✓ Sí |
| GestorTareas | Mantener colección centralizada | ✓ Sí |
| Factory | Crear objetos de forma controlada | ✓ Sí |
| ProcesadorTareaRunnable | Procesar tarea en thread | ✓ Sí |
| DatosQuemados | Cargar datos de prueba | ~ Parcial |

### Validación de Entrada ✓
- Constructores validan null y strings vacíos
- Métodos lanzan excepciones específicas
- Validaciones de transición de estado

---

## 9. Posibles Problemas y Limitaciones

### Cuellos de Botella

| Cuello de Botella | Descripción | Solución |
|---|---|---|
| **ArrayList en Memoria** | Datos en RAM sin persistencia | Implementar BD SQL Server |
| **O(n) Search** | Búsquedas iteran listas | Usar HashMap con índices |
| **DatosQuemados Monolítico** | Todo en una clase | Separar en configuración |
| **I/O en Threads** | System.out puede interleave | Usar Logger sincronizado |

### Riesgos de Concurrencia

- **Race Condition:** BAJA - Cada hilo procesa tarea distinta
- **Deadlock:** MUY BAJA - Sin locks circulares
- **Data Corruption:** BAJA - Sin sincronización en ArrayList

### Problemas de Arquitectura Actual

- ❌ No hay persistencia de datos
- ❌ No hay API REST
- ❌ No hay autenticación real (contraseñas en texto plano)
- ❌ No hay autorización
- ❌ No hay validación de email
- ❌ No hay auditoria
- ❌ No hay paginación

### Mejoras Técnicas Propuestas

**Corto Plazo (Entregable 3):**
- Interfaz gráfica con JavaFX
- Persistencia en SQL Server
- Prepared statements

**Mediano Plazo:**
- REST API con Spring Boot
- Autenticación JWT
- Logging con SLF4J
- Caché con Redis
- Tests unitarios

**Largo Plazo:**
- Microservicios
- Event sourcing
- ElasticSearch
- WebSockets en tiempo real
- Mobile app

---

## 10. Conclusión

### Resumen Técnico Final

El Sistema de Gestión de Tareas y Recordatorios del Grupo T es un **proyecto educativo bien estructurado** que demuestra la aplicación efectiva de principios de POO, patrones de diseño y concurrencia en Java.

### Nivel de Complejidad

**Complejidad Media-Alta** para un entregable académico:
- Jerarquías de herencia profundas
- Múltiples patrones de diseño
- Programación multihilo con sincronización
- Manejo de colecciones y estados complejos

### Calidad de Arquitectura

**Puntuación: 7.5/10**

**Fortalezas:**
- Código organizado
- Patrones bien aplicados
- Buena separación de responsabilidades

**Áreas de mejora:**
- Sin persistencia
- Datos quemados
- Falta de logging centralizado

### Escalabilidad

**Evaluación: Buena (con limitaciones)**

- El uso de patrones facilita nuevas funcionalidades
- La arquitectura de hilos es escalable
- El cuello de botella es el almacenamiento en memoria
- Con BD e índices, sería altamente escalable

### Estructura y Coherencia

**Evaluación: Excelente**

- Código bien organizado
- Patrones aplicados consistentemente
- Nomenclatura clara
- Constructores con validación
- Transiciones de estado controladas

### Lecciones Demostrables

1. **POO Avanzada** - Herencia, polimorfismo, interfaces
2. **Patrones de Diseño** - Factory, Strategy, Template Method
3. **Concurrencia** - Threads, Runnable, Join, sincronización
4. **Colecciones** - ArrayList, HashMap, iteración
5. **Validación de Datos** - Excepciones y validaciones
6. **Enumeraciones** - Catálogos de valores controlados
7. **Programación Funcional** - Lambdas en sort()

### Viabilidad para Producción

- **Actual: 20%** - Prototipo educativo
- **Con Entregable 3: 50%** - Funcional pero sin seguridad
- **Potencial: 95%** - Con API REST, JWT, logging

### Evaluación General

**Calificación: 8.5/10**

**Justificación:**
- ✓ Código de calidad
- ✓ Patrones bien aplicados
- ✓ Concurrencia implementada
- ✓ Validaciones presentes
- -0.5 Falta persistencia
- -0.5 DatosQuemados poco flexible
- -0.5 Sin suite de tests

### Recomendaciones Finales

1. Implementar persistencia en SQL Server (Entregable 3)
2. Migrar a Spring Boot para REST API
3. Implementar autenticación JWT
4. Agregar logging con SLF4J
5. Implementar caché con Redis
6. Agregar tests unitarios

### Conclusión Final

El Sistema de Gestión de Tareas y Recordatorios es un **excelente proyecto educativo** que demuestra dominio de conceptos clave de ingeniería de software. La arquitectura es sólida, escalable y bien pensada. El grupo ha demostrado **competencia en diseño orientado a objetos, patrones de diseño y programación concurrente**.

---

**Análisis Técnico Completo | Proyecto: ProyectoFinalGrupoT | Versión 1.0 | 2026**
