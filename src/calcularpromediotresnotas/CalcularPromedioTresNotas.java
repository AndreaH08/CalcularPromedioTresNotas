/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package calcularpromediotresnotas;
import java.util.Scanner;
/**
 *
 * @author USER
 */
public class CalcularPromedioTresNotas {
    //Funcion como parametro de entrada y retorno de valor
    public static double
            calcularPromedio(double nota1, double nota2, double nota3){
                double promedio =(nota1 + nota2 +nota3)/3;
                
                //Retorno del valor de calculo
                return promedio;
            }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        //entrada de datos
        System.out.print("Ingrese la primera nota:");
        double nota1 = sc.nextDouble();
        System.out.print("Ingrese la segunda nota:");
        double nota2 = sc.nextDouble();
        System.out.print("Ingrese la tercera nota:");
        double nota3 = sc.nextDouble();
        
        //llamar la función y almacenar resultados
        double resultadoPromedio = calcularPromedio(nota1, nota2, nota3);
        
        //Mostrar resultado
        System.out.printf("El promedio de las tres notas es:%.2f%n",resultadoPromedio);
        
        sc.close();
    }
    
}
