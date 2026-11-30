import java.util.Scanner;

public class Platos {
    public static int platos(){

        Scanner scanner = new Scanner(System.in);

        System.out.println("""
=== Factura Restaurante ===
=PLATOS=
""");

        int valorPlato, cantidadPlatos;

        System.out.println("Ingrese la cantidad de platos");
        cantidadPlatos = scanner.nextInt();

        while (cantidadPlatos<1) {
            System.out.println("Ingrese una cantidad válida");
            cantidadPlatos = scanner.nextInt();
        }

        if (cantidadPlatos==1){
            System.out.println("Ingrese el valor del plato");
            valorPlato = scanner.nextInt();
        } else{
            System.out.println("Ingrese el valor de los " + cantidadPlatos + " platos");
            valorPlato = scanner.nextInt();
        }

        int totalPlatos = valorPlato * cantidadPlatos;
        menuRestaurante.factura += totalPlatos;
        
        return totalPlatos;
    }
}
