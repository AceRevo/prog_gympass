public class Gimnasio {

    //Declaracion de variables, respectivas para codigo y nombre.

    /*
    Descriocion de la clase:
    -Gimnasio debe contener un nombre y codigo para cada socio, se realizara socio[]listaSocios para listar la cantidad de socios en el gimnasio
        al igual que sala para saber cuantos socios ocupan o estan en la sala "x".

    Variables de gimnasio:
     */
    public String codigo;
    public String nombre;

    //Variables del tipp Array
    private Socio[] listaSocios;
    private Sala[] listaSalas;
    private int responsableId;
    private boolean existeSocio = true;
    final int SOCIO[]CANTIDAD_SOCIOS = 12;

    //Contructor de Gimnasio.
    public Gimnasio(String codigo, String nombre) {


        this.codigo = codigo;
        this.nombre = nombre;

        //Inicializacion con valores sugeridos en la actividad:

        /*
        listaSocios = 12
        listaSalas = 6
        responsableId = -1
         */

        this.listaSocios = new Socio[12];
        this.listaSalas = new Sala[6];
        this.responsableId = -1;

    }

    public boolean registrarSocio(Socio s) {
        // Verificar si el número de socio ya existe
        if (existeSocio(s.getNumeroSocio())) {
            return false;
        }

        // Buscar primera posición libre
        for (int i = 0; i < listaSocios.length; i++) {
            if (listaSocios[i] == null) {
                listaSocios[i] = s;
                return true;
            }
        }
        return false;
    }

    //Metodo nuevo expulsarSocio recorrera la lista de socios para ver cual expulsar de la lista.
    public Socio expulsarSocio(int numero) {

        for (int i = 0; i < listaSocios.length; i++) {
            if (listaSocios[i] != null && listaSocios[i].getNumeroSocio() == numero) {
                Socio socioEliminado = listaSocios[i];
                listaSocios[i] = null;

                // Si el responsable es expulsado, resetear responsableId
                if (responsableId == numero) {
                    responsableId = -1;
                }

                return socioEliminado;
            }
        }
        return null;
    }

    //Metodo nuevo añadido para comprobar si xiste x socio en nuestra lista de socios
    public boolean existeSocio(int numero) {
        //Recorrido de la listaSocios
        for (Socio socio : listaSocios) {
            if (socio != null && socio.getNumeroSocio() == numero) {
                return true;
            }
        }
        return false;
    }

    //Metodo nuevo añadido para designar responsable en base al numero que tiene el socio.
    public boolean designarResponsable(int numeroSocio) {

        if (existeSocio(numeroSocio)) {
            responsableId = numeroSocio;
            return true;
        }
        return false;
    }
}
