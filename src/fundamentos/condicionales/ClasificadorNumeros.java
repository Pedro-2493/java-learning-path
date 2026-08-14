package fundamentos.condicionales;

/**
 * ClasificadorNumeros
 */
public class ClasificadorNumeros {

    public static void main(String[] args) {

        int numero = 25;

        if (numero > 0) {
            System.out.println("El numero es positivo.");
        } else if (numero < 0) {
            System.out.println("El numero es negativo.");
        } else {
            System.out.println("el numero es cero.");
        }

    }

}