public class Socio {
    // Atributos privados
    private int numeroSocio;
    private String nombre;

    // Constructor
    public Socio(int numeroSocio, String nombre) {
        this.numeroSocio = numeroSocio;
        this.nombre = nombre;
    }

    // Getters
    public int getNumeroSocio() {
        return numeroSocio;
    }

    public String getNombre() {
        return nombre;
    }

    @Override
    public String toString() {
        return "[" + numeroSocio + "] " + nombre;
    }
}