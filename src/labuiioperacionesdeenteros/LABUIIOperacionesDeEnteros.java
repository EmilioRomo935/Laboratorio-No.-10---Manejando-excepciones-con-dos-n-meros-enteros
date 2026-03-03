/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package labuiioperacionesdeenteros;
import java.util.InputMismatchException;
import java.util.Scanner;
/**
 *
 * @author Emiro
 */
public class LABUIIOperacionesDeEnteros {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner explorador = new Scanner (System.in);
        
        try{ // lee dos numeros y calcula el cociente
            //pedimos los datos de entrada
            System.out.print("Introduzca un numerador entero: ");
            
            int numerador = explorador.nextInt();
            
            System.out.print("Introduzca un denominador entero: ");
            
            int denominador = explorador.nextInt();
            
            //Obtenemos el resultado
            int resultado = numerador / denominador; // posible division por cero
            System.out.printf("%nResultado: %d / %d = %d&n", numerador, denominador);
        }catch (ArithmeticException e){
           System.err.printf("%nExcepcion: %s%n", e);
           System.out.printf("Cero es un denominador invalido. Intente de nuevo. %n%n");
        }catch (InputMismatchException e){
            System.err.printf("%nExcepcion: %s%n",e);
            
            explorador.nextLine();
            
            System.out.printf("Debe introducir enteros. Intente de nuevo. %n%n");
        }
        }// fin del catch
    }
    


