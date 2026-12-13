# Sistema de gestión de transporte (Android)

Aplicación Android en Java para gestionar pasajeros, rutas y venta de boletos de una empresa de transporte. Nació como proyecto de consola de la materia de Programación Orientada a Objetos (ESPOL) y se migró a una app móvil.

## Funcionalidades

- **Inicio de sesión** con usuarios guardados en SQLite. Las contraseñas se almacenan como hash PBKDF2-HMAC-SHA256 con sal aleatoria; no hay usuarios ni contraseñas por defecto.
- **Pasajeros:** registro de pasajeros eventuales y frecuentes, con validación de cédula, teléfono y nombre, y control de duplicados.
- **Rutas:** registro y consulta de rutas y buses, con control de capacidad.
- **Boletos:** venta de boletos con control de duplicados y asientos disponibles.
- **Persistencia:** los datos de pasajeros, rutas y boletos se guardan en archivos de texto (`pasajeros.txt`, `rutas.txt`, `boletos.txt`) en el almacenamiento interno de la app.

## Diseño orientado a objetos

| Concepto | Dónde |
|---|---|
| Herencia y clases abstractas | `Persona` → `Pasajero` → `PasajeroEventual` / `PasajeroFrecuente` |
| Interfaces | `Pagable`, `Reservable` |
| Gestores (lógica de negocio) | `GestorPasajeros`, `GestorRutas`, `GestorBoletos` |
| Excepciones propias (8) | paquete `excepciones` (p. ej. `CapacidadExcedidaException`, `BoletoDuplicadoException`) |
| Validación con expresiones regulares | `ValidacionUtils` |
| Seguridad de contraseñas | `SeguridadUtils` (PBKDF2 + sal) |
| Persistencia | paquetes `datos` (archivos) y `basedatos` (SQLite) |

## Cómo ejecutarlo

1. Abrir el proyecto en Android Studio.
2. Dejar que Gradle sincronice (JDK 11 o superior, `minSdk` 26).
3. Ejecutar en un emulador o dispositivo.
4. En el primer arranque la app pide **crear el primer usuario** (usuario de al menos 4 caracteres y contraseña de al menos 8). Con ese usuario se inicia sesión.

## Seguridad

- Las consultas SQL son parametrizadas (no se concatena texto del usuario).
- Las contraseñas nunca se guardan en texto plano.
- Si se actualiza desde una versión anterior de la base de datos (v1, con contraseñas en texto plano y un usuario por defecto), la tabla de usuarios se recrea y hay que crear un usuario nuevo.

## Tecnologías

Java · Android SDK · SQLite · Gradle (Kotlin DSL)
