import java.math.BigDecimal;
import java.util.Scanner;

public class MainMoneda {
    public static void main(String[] args) {
        int opcion = 0;
        Scanner sc = new Scanner(System.in);

        System.out.println("Ingresa la tasa: ");
        BigDecimal tasa = leerTasa(sc);
        

        do{
            System.out.println("Selecciona una opción: ");
            System.out.println("1. Ingresar o cambiar la tasa");
            System.out.println("2. Convertir de origen a destino");
            System.out.println("3. Convertir de destino a origen");
            System.out.println("0. Salir");

            opcion = leerOpcion(sc);
            try{
                switch (opcion) {
                    case 0 -> System.out.println("Saliendo del programa...");
                    case 1 ->{
                        System.out.println("Ingresa la nueva tasa: ");
                        tasa = leerTasa(sc);
                        
                    }
                    case 2 ->{ 
                        System.out.println("Ingresa el valor en origen: ");
                        BigDecimal valorOrigen = leerBigDecimal(sc);
                        BigDecimal valorDestino = ConversorMoneda.convertirOrigenADestino(valorOrigen, tasa);
                        System.out.printf("Valor en destino: %.2f%n",  valorDestino);
                    }
                    case 3 ->{
                        System.out.println("Ingresa el valor en destino: ");
                        BigDecimal valorDestino = leerBigDecimal(sc);
                        BigDecimal valorOrigen = ConversorMoneda.convertirDestinoAOrigen(valorDestino, tasa);
                        System.out.printf("Valor en origen: %.2f%n",  valorOrigen);
                    }
                    default -> System.out.println("Opción inválida. Intenta de nuevo.");
                }
            }
            catch(IllegalArgumentException e){
                System.out.println("Error: " + e.getMessage());
            }
        }while(opcion != 0);
        sc.close();
    }

    public static BigDecimal leerBigDecimal(Scanner sc){        
        while(!sc.hasNextBigDecimal()){
            System.out.print("Valor inválido. Intenta de nuevo: ");
            sc.next();
        }
        
        BigDecimal valor = sc.nextBigDecimal();
        return valor;
    }

    public static int leerOpcion(Scanner sc){
        while(!sc.hasNextInt()){
            System.out.println("Error: datos no validos");
            sc.next();
        }
        return  sc.nextInt();
    }

    public static BigDecimal leerTasa(Scanner sc){
        BigDecimal tasa = leerBigDecimal(sc);
        while (tasa.compareTo(BigDecimal.ZERO) <= 0){
            System.out.println("Error: La tasa debe ser mayor a cero. Intenta de nuevo: ");
            tasa = leerBigDecimal(sc);
        }
        return tasa;
    }
}
