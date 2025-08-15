package ciclos;

import java.util.Scanner;

public class EjercicioFor2 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int n;
        int numero;
        int numero1;
        System.out.println("¿Cuántos numeros vas a comparar?");
        n = entrada.nextInt();
        if (n<10){
            System.out.println("no puedes comparar menos de 10 numeros");
        }else{
        System.out.println("ingresa el 1er numero");
        numero = entrada.nextInt();
        for(int i=2;i<=n;i++){
            System.out.println("Ingresa el " + i + "o numero");
            numero1 = entrada.nextInt();
            if(numero1 <= numero){
                numero = numero1;
            }
        }
        if(numero < 10){
            System.out.println("El numero " + numero + " es menor que 10");
        }else{
            System.out.println("el numero menor " + numero + " es igual o mayor que 10");
        }
    }

    }
}
