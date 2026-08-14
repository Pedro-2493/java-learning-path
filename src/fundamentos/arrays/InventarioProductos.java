package fundamentos.arrays;

public class InventarioProductos {

    public static void main(String[] args) {
        String[] nombres = {"Mouse", "Teclado", "Monitor", "Audífonos", "Cable USB"};
        double[] precios = {25000, 60000, 450000, 80000, 15000};

        //Buscar por nombre
        String nombreBuscado = "Monitor";
        boolean encontrado = false;
        for (int i = 0; i < precios.length; i++) {
            if (nombres[i].equals(nombreBuscado)) {
                System.out.println(precios[i]);
                encontrado = true;
            }
        }
        if (!encontrado) {
            System.out.println("No encontrado");
        }

        for (int i = 0; i < precios.length - 1; i++) {
            for (int j = 0; j < precios.length - 1; j++) {
                if (precios[j] > precios[j + 1]) {

                    double temp = precios[j];
                    precios[j] = precios[j + 1];
                    precios[j + 1] = temp;

                    String tempNombre = nombres[j];
                    nombres[j] = nombres[j + 1];
                    nombres[j + 1] = tempNombre;
                }
            }
        }

// Imprimir ordenado
        for (int i = 0; i < precios.length; i++) {
            System.out.println(nombres[i] + ": " + precios[i]);
        }

// El más barato queda en la posición 0
        System.out.println("Más barato: " + nombres[0] + " a " + precios[0]);

// El más caro queda en la última posición
        System.out.println("Más caro: " + nombres[precios.length - 1] + " a " + precios[precios.length - 1]);

    }
}
