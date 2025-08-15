package ciclos;

import java.util.Scanner;

public class Ejercicio4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        //Menu
        int n;
        
        do {
            System.out.println("Selecciona una opcion: 1-Actualizar 2-Eliminar, 3-Crear, 4-Listar, 5-Salir");
            n = sc.nextInt();
            //if(n <= 5 && n >= 1)
            switch (n) {
                case 1 -> System.out.println("\nUsuario actualizado correctamente");
                case 2 -> System.out.println("\nUsuario eliminado correctamente");
                case 3 -> System.out.println("\nUsuario creado correctamente");
                case 4 -> System.out.println("\nUsuario listado correctamente");
                
                    
                    
            
                //default -> System.out.println("\nentrada no valida");
                    
            }
        } while (n != 5);
        System.out.println("\nHaz salido con exito");
    }
}
