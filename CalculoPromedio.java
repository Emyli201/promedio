/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package com.mycompany.promedio;
import java.util.Scanner;
/**
 *
 * @author USER
 */
public class CalculoPromedio {
public static double calcularPromedio(double n1, double n2, double n3){
    double promedio = (n1 + n2 + n3) / 3;
    return promedio;
}
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
       
        double nota1 = 7.5;
        double nota2 = 8; 
        double nota3 = 9.5;
        
        double resultado = calcularPromedio(nota1, nota2, nota3);
        
        System.out.println("Notas:");
        System.out.println("nota1: " + nota1);
        System.out.println("nota2: " + nota2);
        System.out.println("nota3: " + nota3);
       
        System.out.println("El promedio es: " + resultado);
                
    }
    
}
