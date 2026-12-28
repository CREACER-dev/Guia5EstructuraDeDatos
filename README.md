# Guía 5 · Personal de una universidad y lista de cantantes

Aplicación de escritorio en Java Swing con dos ejercicios del curso Estructura de Datos, tercer semestre de Ingeniería de Software, Universidad Manuela Beltrán (2025).

## Qué hace

**Universidad.** Registra personas de tres tipos (estudiante, docente y administrativo) y las muestra en una tabla de texto cuyas columnas se ajustan al dato más largo.

- `persona` es una clase abstracta; `estudiante`, `docente` y `administrativo` la extienden y definen su tipo y su atributo propio (la carrera o el área).
- `PersonaBuilder` aplica el patrón Builder: pide cada dato con un cuadro de diálogo, paso a paso, y construye el objeto que corresponde.
- `gestionUniversidad` guarda el personal en un `HashMap` cuya llave es el documento.
- El ancho de cada columna se calcula por reflexión (`services.mayorTamanio`).

**Cantantes.** Lista de cantantes con su disco más vendido y la cantidad de ventas.

- Agregar, modificar, eliminar y buscar por nombre.
- Ordenar por ventas, de mayor a menor o de menor a mayor, con un QuickSort escrito para el ejercicio (`common/ordenar.java`).

## Estructura

| Paquete | Contenido |
|---|---|
| `universidad` | `persona`, `estudiante`, `docente`, `administrativo`, `PersonaBuilder`, `gestionUniversidad` y `services`. |
| `cantantesFamosos` | `cantanteFamoso`, `ListaCantantesFamosos` y `services`. |
| `common` | `ordenar` (QuickSort), `solicitar`, `validar` y `mostrar`. |
| `front` | `front`: ventana principal con las secciones Home, Universidad y Cantantes. |

## Cómo ejecutarlo

Requiere JDK 23 o posterior y Maven.

```bash
mvn compile exec:java -Dexec.mainClass=front.front
```

## Pendiente

- En la sección Universidad funcionan agregar y listar; modificar, buscar y borrar tienen el botón, pero todavía no la lógica.
- El logo de la pantalla de inicio se carga desde una ruta fija del equipo donde se desarrolló, así que en otro equipo no aparece. La imagen está en `resources/logoUMB.png`.
