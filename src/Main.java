public class Main {
    public static void main(String[] args) {
        //pendiente
        /*
        Paso 1: Creacion de socios para prueba y error.
        Paso 2: Creacion de las sala correspondientes.

        Prueba 1: Simulacion minimalista del programa sin arrays:
         */

        // Crear 2 socios
        Socio socio1 = new Socio(101, "Ana García");
        Socio socio2 = new Socio(102, "Carlos López");

        // Crear 2 salas
        Sala sala1 = new Sala(1, "Sala de musculación");
        Sala sala2 = new Sala(2, "Sala de spinning");

        // Mostrar información
        System.out.println("LISTA DE SOCIOS:");
        System.out.println(socio1);
        System.out.println(socio2);

        System.out.println("\nNUMERO DE SALAS:");
        System.out.println(sala1);
        System.out.println(sala2);




    }
}