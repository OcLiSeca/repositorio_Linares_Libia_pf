/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Programas;
import java.util.Scanner;
/**
 *
 * @author pc
 */
public class Compras {
     public static void main(String[] args) {
         Scanner lectura=new Scanner(System.in);
         String cliente;
         double compra1, compra2, compra3, compra4, tc,pc;
         //ingreso de datos
         System.out.print("Ingresar nombre del cliente: ");
         cliente=lectura.next();
     
         System.out.print("Ingresar compra1:");
         compra1=lectura.nextDouble();
         System.out.print("Ingresar compra2:");
         compra2=lectura.nextDouble();
         System.out.print("Ingresar compra3:");
         compra3=lectura.nextDouble();
         System.out.print("Ingresar compra4:");
         compra4=lectura.nextDouble();
         //Operacion
         tc=compra1+compra2+compra3+compra4;
         pc=tc/4;
         //Salida de datos
         System.out.println("El nombre del client es: " + cliente);
         System.out.println("Compra1 es: "+compra1);
         System.out.println("Compra2 es: "+compra2);
         System.out.println("Compra3 es: "+compra3);
         System.out.println("Compra4 es: "+compra4);
         System.out.println("Total compra es: "+tc);
         System.out.println("El promedio de compra es: "+pc);
     }
}