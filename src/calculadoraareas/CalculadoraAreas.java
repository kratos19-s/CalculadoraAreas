
package calculadoraareas;

import java.util.Scanner;

/**
 *
 * @author kratos19-s
 */
public class CalculadoraAreas {

    public static double areaCirculo(double radio){
        return Math.PI*radio*radio;
    }
    public static double areaCuadrado(double lado){
        return lado*lado;
    }
    public static void main(String[] args) {
        String menu = """
                      ======== CALCULADORA DE AREAS ========
                      
                      1. Circulo
                      2. Cuadrado
                      3. Triangulo
                      4. Rectangulo
                      5. Salir
                      
                      Seleccione una opción:  """;
        Scanner leer = new Scanner (System.in);
        System.out.print(menu);
        int opcion = leer.nextInt();
        while(opcion<1 || opcion>5){
            System.out.println("\nPorfavor, ingresar una opcion valida del menu");
            System.out.print(menu);
            opcion = leer.nextInt();
        }
        switch(opcion){
            case 1: System.out.print("Ingresa el radio: ");
                    double radio = leer.nextDouble();
                    System.out.printf("El area del circulo es: %.2f%n",areaCirculo(radio));
                    break;
            case 2: System.out.print("Ingresa el lado: ");
                    double lado = leer.nextDouble();
                    System.out.printf("El area del cuadrado es: %.2f%n",areaCuadrado(lado));
                    break;
        }
        System.out.println("\nPrograma en desarrollo.");
    }
    
}
