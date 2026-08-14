package fundamentos.loops;

public class AnalizadorVentas {

    public static void main(String[] args) {
        int[] ventas = {150, 320, 0, 480, 275, 0, 610};
        int totalVentas = 0;
        int diasConVentas = 0;
        int maximoVentas = ventas[0];
        int indiceMaximo = 0;
        int diasSinVentas = 0;

        for (int i = 0; i < ventas.length; i++) {
            totalVentas += ventas[i];

            if (ventas[i] != 0) {
                diasConVentas++;
            }

            if (ventas[i] > maximoVentas) {
                maximoVentas = ventas[i];
                indiceMaximo = i;
            }

            if (ventas[i] == 0) {
                diasSinVentas++;
            }
        }

        int i = ventas.length - 1;
        while (i >= 0) {
            System.out.println(ventas[i]);
            i--;
        }

        System.out.println("Total de ventas: " + totalVentas);
        System.out.println("Promedio (días con venta): " + (totalVentas / diasConVentas));
        System.out.println("Mayor venta: " + maximoVentas + " en el día " + (indiceMaximo + 1));
        System.out.println("Días sin ventas: " + diasSinVentas);

    }
}
