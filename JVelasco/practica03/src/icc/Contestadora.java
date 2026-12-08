import java.util.Scanner;

/**
 * Clase que simula el funcionamiento de una contestadora telefónica.
 * Administra un arreglo de objetos de tipo Mensaje permitiendo guardar,
 * escuchar el mensaje más reciente y escuchar todos los mensajes pendientes.
 *
 * @author Tu Nombre
 * @version 1.0
 */
public class Contestadora {

    // Arreglo que almacena las referencias a los objetos Mensaje
    private Mensaje[] mensajes;

    /**
     * Constructor por omisión. Crea una contestadora con capacidad para 10 mensajes.
     */
    public Contestadora() {
        this.mensajes = new Mensaje[10];
    }

    /**
     * Constructor parametrizado. Crea una contestadora con la capacidad indicada.
     *
     * @param capacidad Número máximo de mensajes que puede guardar la contestadora.
     */
    public Contestadora(int capacidad) {
        this.mensajes = new Mensaje[capacidad];
    }

    /**
     * Agrega un mensaje en la primera casilla disponible (nula o ya escuchada).
     * Si no hay espacio disponible, imprime un aviso en pantalla.
     *
     * @param mensaje El objeto Mensaje que se desea guardar.
     */
    public void agregarMensaje(Mensaje mensaje) {
        boolean agregado = false;

        for (int i = 0; i < this.mensajes.length; i++) {
            // Primero verificamos si es null para evitar errores al llamar fueEscuchado()
            if (this.mensajes[i] == null || this.mensajes[i].fueEscuchado()) {
                this.mensajes[i] = mensaje;
                agregado = true;
                break; // Salimos del ciclo para no guardar el mismo mensaje en varias casillas
            }
        }

        if (!agregado) {
            System.out.println("La Contestadora está llena!");
        }
    }

    /**
     * Muestra en pantalla el mensaje más reciente que aún no ha sido escuchado
     * y lo marca como escuchado. Si no hay mensajes nuevos, lo indica.
     */
    public void escucharMensaje() {
        boolean encontrado = false;

        // Recorremos el arreglo de atrás hacia adelante para encontrar el más reciente
        for (int i = this.mensajes.length - 1; i >= 0; i--) {
            if (this.mensajes[i] != null && !this.mensajes[i].fueEscuchado()) {
                System.out.println("Mensaje reciente: " + this.mensajes[i].escuchar());
                encontrado = true;
                break; // Solo queremos escuchar uno, así que detenemos el ciclo
            }
        }

        if (!encontrado) {
            System.out.println("No hay Mensajes");
        }
    }

    /**
     * Muestra todos los mensajes no nulos que no hayan sido escuchados,
     * en el orden en que se guardaron, e indica cuántos se escucharon.
     */
    public void escucharMensajes() {
        int contador = 0;

        for (int i = 0; i < this.mensajes.length; i++) {
            if (this.mensajes[i] != null && !this.mensajes[i].fueEscuchado()) {
                contador++;
                System.out.println("Mensaje " + contador + ": " + this.mensajes[i].escuchar());
            }
        }

        if (contador == 0) {
            System.out.println("No hay Mensajes");
        } else {
            System.out.println(contador + " mensaje(s) escuchados");
        }
    }

    /**
     * Método principal que ejecuta el menú interactivo de la contestadora.
     *
     * @param args Argumentos de la línea de comandos (no se utilizan).
     */
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        Contestadora contestadora = new Contestadora();
        int opcion;

        do {
            System.out.println("\nContestadora");
            System.out.println("1. Agregar mensaje");
            System.out.println("2. Revisar mensaje reciente");
            System.out.println("3. Revisar mensajes");
            System.out.println("4. Salir");
            System.out.print("Seleccione la opcion --> ");
            opcion = in.nextInt();
            in.nextLine(); // Limpia el salto de línea pendiente tras leer el número

            switch (opcion) {
                case 1:
                    System.out.print("Introduce Mensaje --> ");
                    String texto = in.nextLine();
                    Mensaje nuevoMensaje = new Mensaje(texto);
                    contestadora.agregarMensaje(nuevoMensaje);
                    break;

                case 2:
                    contestadora.escucharMensaje();
                    break;

                case 3:
                    contestadora.escucharMensajes();
                    break;

                case 4:
                    break;

                default:
                    System.out.println("Opción no válida. Intenta de nuevo.");
                    break;
            }
        } while (opcion != 4);
    }
}