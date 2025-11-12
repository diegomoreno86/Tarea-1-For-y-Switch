/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tarea1;
import java.util.Scanner;

/**
 *
 * @author diegomoreno
 */
public class Tarea1 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        
Scanner entrada = new Scanner(System.in);

System.out.print("Ingrese un numero: ");
int N = entrada.nextInt();

int pares = 0;
int impares = 0;

System.out.print("Numeros pares: ");
for (int i = 0; i <= N; i++) {
    if (i % 2 == 0) {
        System.out.print(i + " ");
        pares = pares + 1;
    }
}

System.out.println(); //salto de linea

System.out.print("Numeros impares: ");
for (int i = 0; i <= N; i++) {
    if (i % 2 != 0) {
        System.out.print(i + " ");
        impares = impares + 1;
    }
}

System.out.println();
System.out.println("Entre 0 y " + N + " hay " + pares + " numeros pares.");
System.out.println("Entre 0 y " + N + " hay " + impares + " numeros impares.");     

    }
    
}
