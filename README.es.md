# Sistema de Reservas de Canchas (Consola)

Proyecto simple en Java para gestionar usuarios, clubes, canchas y reservas desde consola.

## Requisitos
- JDK 17 o superior
- Terminal en macOS, Linux o Windows

## Estructura
- `src/`: código fuente en Java
- `bin/`: clases compiladas (no se suben a GitHub)
- `.gitignore`: archivos a ignorar
- `README.es.md`: documentación
- `README.md`: documentación en ingles

## Compilación y ejecución
1. Crear carpeta de clases compiladas:
   mkdir -p bin
2. Compilar todas las clases:
   javac -d bin src/*.java
3. Ejecutar el programa:
   java -cp bin Main

## Funcionamiento
- Crear usuarios y clubes
- Crear canchas asociadas a clubes
- Registrar reservas evitando solapamientos
- Listar reservas en consola

## Notas adicionales
- Los archivos `.class` se generan en la carpeta `bin/` para mantener limpio el proyecto.
- Se recomienda usar VS Code con extensión de Java para facilitar la edición y compilación.
- La validación de reservas asegura que no se puedan crear reservas solapadas en la misma cancha.
