# ✈️ AeroManager

Sistema de gestión de aerolíneas desarrollado como proyecto universitario para la materia de Tópicos Avanzados de Programación. AeroManager permite administrar vuelos, aeronaves y aeropuertos desde una interfaz de escritorio moderna y modular.

---

## Descripción
AeroManager es una aplicación de escritorio construida con JavaFX que facilita la gestión de operaciones básicas de una aerolínea:
- Registro y consulta de vuelos
- Administración de aeronaves
- Administración de aeropuertos
- Creación, edición y eliminación de entidades
- Visualización de información en tablas interactivas

El sistema está diseñado siguiendo principios de arquitectura limpia y buenas prácticas de ingeniería de software.

---

## Funcionalidades principales
- Gestión de vuelos: Alta, baja, modificación y consulta de vuelos.
- Gestión de aeronaves: Registro, edición y eliminación de aeronaves.
- Gestión de aeropuertos: Registro, edición y eliminación de aeropuertos.
- Interfaz gráfica moderna: UI con JavaFX, soporte para iconos (Ikonli) y componentes avanzados (ControlFX).
- Persistencia robusta: Uso de JPA (Hibernate) para almacenamiento en base de datos.
- Arquitectura modular: Separación clara entre dominio, lógica de negocio, infraestructura y presentación.
- Mapeo automático: Conversión entre entidades y DTOs usando MapStruct.
- Logging profesional: Seguimiento de eventos y errores con SLF4J.

---

## Tecnologías utilizadas
- Java 17
- JavaFX (UI de escritorio)
- JPA (Hibernate)
- Lombok (reducción de boilerplate)
- MapStruct (mapeo entidad-DTO)
- SLF4J (logging)
- Ikonli (iconos en UI)
- ControlFX (componentes UI avanzados)

---

## Arquitectura y estructura del proyecto
El proyecto sigue una estructura modular inspirada en Clean Architecture:

```
AeroManager/
├── src/
│   └── main/
│       ├── java/
│       │   └── com/svja/itc/aeromanager/
│       │       ├── core/           # Utilidades, configuración, excepciones
│       │       ├── modules/
│       │       │   ├── aircraft/   # Módulo de aeronaves
│       │       │   ├── airport/    # Módulo de aeropuertos
│       │       │   └── flight/     # Módulo de vuelos
│       │       └── presentation/   # Controladores JavaFX y MainController
│       └── resources/
│           ├── META-INF/           # persistence.xml (JPA)
│           └── presentation/       # Vistas FXML y estilos CSS
├── pom.xml                         # Dependencias y configuración Maven
└── README.md
```

### Capas principales
- domain: Entidades y contratos de repositorio
- application: Servicios y lógica de negocio
- infrastructure: Implementaciones JPA, mappers, persistencia
- presentation: Controladores JavaFX y vistas FXML

### Patrones y buenas prácticas
- Repository Pattern
- DTOs para transferencia de datos
- Mapper layer (MapStruct)
- Service layer para lógica de negocio
- Separación estricta entre UI y persistencia

---

## Cómo ejecutar el proyecto

1. **Requisitos previos:**
   - Java 17 instalado
   - Maven instalado
   - (Opcional) Base de datos configurada en `persistence.xml`

2. **Clonar el repositorio:**
   ```bash
   git clone <URL-del-repo>
   cd AeroManager
   ```

3. **Compilar el proyecto:**
   ```bash
   mvn clean compile
   ```

4. **Ejecutar la aplicación:**
   ```bash
   mvn javafx:run
   ```
   o ejecuta la clase principal `AeroOpsApplication` desde tu IDE.

---


## Autor y contexto académico
- Autor: Jaime Serrano (ITC - Universidad)
- Proyecto académico: Tópicos Avanzados de Programación
- Año: 2026


---
¡Gracias por revisar este proyecto! Si tienes sugerencias o encuentras algún bug, no dudes en abrir un issue o contactar al autor.
