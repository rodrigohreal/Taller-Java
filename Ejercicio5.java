package ciclos;
import java.util.Scanner;

public class Ejercicio5 {
    public static void main(String[] args) {
        int opcion;
        double precio;
        double ventas = 0;
        Scanner sc = new Scanner(System.in);
        do {
            System.out.println("Selecciona una opcion: 1- Registrar un pedido 2- Mostrar el total de ventas 3-Salir del sistema");
            opcion = sc.nextInt();
            if (opcion == 1) {
                System.out.println("Ingresa el precio");
                precio = sc.nextDouble();
                if (precio > 0) {
                    ventas = ventas + precio;
                    
                }else{
                    System.out.println("El precio no puede ser negativo");
                }
                
            }else if(opcion == 2){
                System.out.println("Total de ventas $" + ventas);
            }else if(opcion !=1 || opcion != 2 || opcion != 3){
                System.out.println("opcion no valida");
            }
        } while (opcion != 3);
        System.out.println("Has salido con exito");
        sc.close();
    }
}
