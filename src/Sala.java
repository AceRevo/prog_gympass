/**
 * Representa una sala en el sistema de gestión de salas.
 * Cada sala tiene un código único y una descripción.
 * La clase también proporciona funcionalidad para gestionar una colección de salas.
 *
 * @author AceRevo
 * @version 1.0
 */
public class Sala {

    // Declaracion e inicializacion
    private int codigoSala;
    private String descripcion;
    private Sala[] listaSalas;

    /**
     * Constructor que inicializa una nueva sala con un código y descripción específicos.
     *
     * @param codigoSala El código único identificador de la sala. Debe ser un número entero positivo.
     * @param descripcion Breve descripción o nombre de la sala. No debe ser null.
     */
    public Sala(int codigoSala, String descripcion) {
        this.codigoSala = codigoSala;
        this.descripcion = descripcion;
    }

    /**
     * Incorpora una nueva sala al array de salas gestionado por esta instancia.
     * Verifica que el código de sala no exista previamente y que haya espacio disponible.
     *
     * @param sala El objeto Sala a incorporar en la colección. No debe ser null.
     * @return true si la sala se incorporó correctamente, false si:
     *         - Ya existe una sala con el mismo código en la colección
     *         - No hay espacio disponible en el array (todas las posiciones están ocupadas)
     */
    public boolean incorporarSala(Sala sala) {
        // Verificar si el código de sala ya existe
        for (Sala s : listaSalas) {
            if (s != null && s.getCodigoSala() == sala.getCodigoSala()) {
                return false;
            }
        }

        // Buscar primera posición libre
        for (int i = 0; i < listaSalas.length; i++) {
            if (listaSalas[i] == null) {
                listaSalas[i] = sala;
                return true;
            }
        }

        return false; // No hay espacio
    }

    /**
     * Obtiene el código único de la sala.
     *
     * @return El código de la sala como un entero.
     */
    public int getCodigoSala() {
        return codigoSala;
    }

    /**
     * Obtiene la descripción de la sala.
     *
     * @return La descripción de la sala como String.
     */
    public String getDescripcion() {
        return descripcion;
    }

    /**
     * Devuelve una representación en formato String del objeto Sala.
     * El formato es: "Sala [código]: [descripción]"
     *
     * @return Una cadena de texto que representa la sala.
     */
    @Override
    public String toString() {
        return "Sala " + codigoSala + ": " + descripcion;
    }
}