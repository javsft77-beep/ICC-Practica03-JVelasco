# ICC-Practica03-JVelasco
# Introducción a Ciencias de la Computación - Práctica 3

Repositorio correspondiente a la **Práctica 3** de **Introducción a Ciencias de la Computación** (Facultad de Ciencias, UNAM), enfocada en el manejo de arreglos de objetos (`Mensaje[]`) y encapsulamiento en Java.

---

## Estructura y Contenido

Los archivos fuente se encuentran en `practica03/src/icc/`:

1. **`Mensaje.java`**
   * **Propósito:** Modela cada mensaje recibido en la contestadora (`contenido` y estado `escuchado`).
   * **Incluye:** Constructores sobrecargados, *getters* y *setters*, `fueEscuchado()` y `escuchar()` (devuelve el contenido y marca el mensaje como escuchado).
   * *Nota:* No contiene método `main`; es utilizado como clase de apoyo por `Contestadora`.

2. **`Contestadora.java`**
   * **Propósito:** Administra el arreglo de objetos `Mensaje` y provee el menú interactivo en consola.
   * **Incluye:** Constructores (capacidad por omisión de 10 y capacidad parametrizada), `agregarMensaje(Mensaje)`, `escucharMensaje()`, `escucharMensajes()` y el método `main` con el menú de 4 opciones.

---

##  Compilación y Ejecución

### Si los archivos incluyen `package icc;`
Ubícate en la carpeta `src/` y compila ambas clases:

```bash
javac icc/Mensaje.java icc/Contestadora.java
