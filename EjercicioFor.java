package ciclos;
import java.util.Scanner;

public class EjercicioFor {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int numero1;
        int numero2;
        int numero1a;
        int numero2a;
        int resultado = 0;
        System.out.println("Ingresa el primer numero");
        numero1 = entrada.nextInt();
        System.out.println("Ingresa el segundo numero");
        numero2 = entrada.nextInt();
        
        if(numero1 < 0){
            numero1a = -numero1;
        }else{
            numero1a = numero1;
        }
        if(numero2 < 0){
            numero2a = -numero2;
        }else{
            numero2a = numero2;
        }

        for(int i = 0; i < numero2a; i++){
            resultado = resultado + numero1a;
        }

        if((numero1 < 0 && numero2 > 0) || (numero1 > 0 && numero2 < 0)){
            System.out.println("el resultado es -" + resultado);
        }else{
            System.out.println("el resultado es " + resultado);
        }
    }
}