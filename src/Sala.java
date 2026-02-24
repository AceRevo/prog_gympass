public class Sala {

    // Declaracion e inicializacion
    private int codigoSala;
    private String descripcion;

    // Constructor
    public Sala(int codigoSala, String descripcion) {
        this.codigoSala = codigoSala;
        this.descripcion = descripcion;
    }

    // Getters
    public int getCodigoSala() {
        return codigoSala;
    }

    public String getDescripcion() {
        return descripcion;
    }

    // toString
    @Override
    public String toString() {
        return "Sala " + codigoSala + ": " + descripcion;
    }
}