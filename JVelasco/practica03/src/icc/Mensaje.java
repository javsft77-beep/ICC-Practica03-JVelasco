/**
 * Clase que modela un mensaje de voz para una contestadora telefónica.
 * Almacena el texto del mensaje y si ya fue escuchado o no.
 *
 * @author Velasco González Javier Emanuel
 * @version 1.0
 */

public class Mensaje {

    // 1. ATRIBUTOS (Encapsulamiento)
    private String contenido;
    private boolean escuchado;

    // 2. CONSTRUCTORES (Sobrecarga)
    /**
     * Constructor por omisión. Crea un mensaje vacío y no escuchado.
     */
    public Mensaje() {
        this.contenido = "";
        this.escuchado = false;
    }

    /**
     * Constructor principal. Recibe el texto del mensaje e inicializa su estado como no escuchado (false).
     *
     * @param contenido El texto o cuerpo del mensaje.
     */
    public Mensaje(String contenido) {
        this.contenido = contenido;
        this.escuchado = false;
    }

    /**
     * Constructor sobrecargado. Permite definir tanto el texto como el estado inicial del mensaje.
     *
     * @param contenido El texto del mensaje.
     * @param escuchado Estado inicial (true si ya se escuchó, false si no).
     */
    public Mensaje(String contenido, boolean escuchado) {
        this.contenido = contenido;
        this.escuchado = escuchado;
    }

    // 3. MÉTODOS DE ACCESO / INSPECTORES
    /**
     * Obtiene el texto guardado en el mensaje.
     *
     * @return El contenido del mensaje.
     */
    public String getContenido() {
        return this.contenido;
    }

    /**
     * Consulta si el mensaje ya fue escuchado.
     *
     * @return true si ya fue escuchado, false en caso contrario.
     */
    public boolean fueEscuchado() {
        return this.escuchado;
    }

    // 4. MÉTODOS MODIFICADORES
    /**
     * Modifica el texto del mensaje.
     *
     * @param contenido El nuevo texto para el mensaje.
     */
    public void setContenido(String contenido) {
        this.contenido = contenido;
    }

    /**
     * Modifica el estado de lectura del mensaje.
     *
     * @param escuchado El nuevo estado (true o false).
     */
    public void setEscuchado(boolean escuchado) {
        this.escuchado = escuchado;
    }

    // 5. MÉTODOS DE COMPORTAMIENTO 
    /**
     * Simula escuchar el mensaje: marca el mensaje como escuchado (true) y devuelve su contenido.
     *
     * @return El cuerpo del mensaje. 
     */
    public String escuchar() {
        this.escuchado = true;
        return this.contenido;
    }
}
