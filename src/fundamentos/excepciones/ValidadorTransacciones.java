package fundamentos.excepciones;

public class ValidadorTransacciones {

    public static  void validarMonto(double monto) throws MontoInvalidoException{
        if(monto <= 0){
            throw new MontoInvalidoException("Ingrese un monto valido.");
        }

        if(monto > 10000000){
            throw new MontoInvalidoException("Ingrese un monto valido.");
        }
        System.out.println("Su transaccion se realizo con exito. $"+ monto);
    }
    public static void main(String[] args) {
        double[] transacciones = {150000, -500, 3000000, 0, 7000000, 250000};

        double totalProcesado = 0;
        int transaccionesRechazadas = 0;



        for (int i = 0; i < transacciones.length; i++) {
             try {
                validarMonto(transacciones[i]);
               totalProcesado += transacciones[i];
            } catch (MontoInvalidoException e) {
              System.out.println("Error: " + e.getMessage());
              transaccionesRechazadas++;
            }
 
            }

           System.out.println("Transacciones realizadas: " + totalProcesado + " y las transacciones rechazadas: " + transaccionesRechazadas);
        }

    }

