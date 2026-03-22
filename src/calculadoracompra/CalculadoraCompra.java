/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package calculadoracompra;

import java.util.Scanner;

/**
 *
 * @author user
 */
public class CalculadoraCompra {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese el precio del producto: ");
        double precioOriginal = sc.nextDouble();
        System.out.print("Ingrese el porcentaje de descuento: ");
        double porcentaje = sc.nextDouble();
        double precioFinal = calcularTotal(precioOriginal, porcentaje);
        System.out.println("El precio total a pagar  tras el descuento es: $" + precioFinal);
    }

    public static double calcularTotal(double precio, double descuento) {
        double ahorro = precio * (descuento / 100);
        return precio - ahorro;
    }

}
