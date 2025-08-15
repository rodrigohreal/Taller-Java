package ciclos;

import java.util.Scanner;

public class Ejercicio3 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        double nota;
        double promaprobadas = 0;
        int numa = 0;
        double promreprobadas = 0;
        int numr = 0;
        int unos = 0;
        double promtotal = 0;

        
        for(int i = 1; i <= 20; i++){
            System.out.println("Ingrese la " + i + "o nota");
            nota = entrada.nextDouble();
            if(nota >=1 && nota <=10){
            promtotal = promtotal + nota;
            if(nota>=6){
                promaprobadas = promaprobadas + nota;
                numa++;
            } else if (nota > 1 && nota < 6){
                promreprobadas = promreprobadas + nota;
                numr++;
            }else{
                unos++;
            }
            }else{
                System.out.println("===========ERROR============");
                return;
            }
        
        }
        System.out.println("Promedio aprobadas: " + promaprobadas/numa);
        System.out.println("Promedio reprobadas: " + promreprobadas/numr);
        System.out.println("Calificaciones 1: " + unos);
        System.out.println("Promedio total: " + promtotal/20);
    }
}
