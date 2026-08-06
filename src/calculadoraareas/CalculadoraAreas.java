
package calculadoraareas;

import java.util.Scanner;

/**
 *
 * @author kratos19-s
 */
public class CalculadoraAreas {

    public static double areaCirculo(double radio){
        return Math.PI * radio * radio;
    }
    public static double areaCuadrado(double lado){
        return lado * lado;
    }
    public static double areaTriangulo(double base, double altura){
        return base * altura / 2;
    }
    public static double areaRectangulo(double base, double altura){
        return base * altura;
    }
    public static void main(String[] args) {
        String menu = """
                      \n======== CALCULADORA DE AREAS ========
                      
                      1. Circulo
                      2. Cuadrado
                      3. Triangulo
                      4. Rectangulo
                      5. Salir
                      
                      Seleccione una opción:  """;
        Scanner leer = new Scanner (System.in);
        int opcion;
        do{
            System.out.print(menu);
            opcion = leer.nextInt();
            while(opcion<1 || opcion>5){
                System.out.println("\nPorfavor, ingresar una opcion valida del menu");
                System.out.print(menu);
                opcion = leer.nextInt();
            }

            switch(opcion){
                case 1: System.out.print("Ingresa la medida del radio: ");
                        double radio = leer.nextDouble();
                        System.out.printf("El area del circulo es: %.2f%n",areaCirculo(radio));
                        break;
                case 2: System.out.print("Ingresa la medida del lado: ");
                        double lado = leer.nextDouble();
                        System.out.printf("El area del cuadrado es: %.2f%n",areaCuadrado(lado));
                        break;
                case 3: System.out.print("Ingrese la medida de la base: ");  
                        double base = leer.nextDouble();
                        System.out.print("Ingrese la medida de la altura: ");
                        double altura = leer.nextDouble();
                        System.out.printf("El area del triangulo es: %.2f%n",areaTriangulo(base, altura));
                        break;
                case 4: System.out.print("Ingrese la medida de la base: ");
                        base = leer.nextDouble();
                        System.out.print("Ingrese la medida de la altura: ");
                        altura = leer.nextDouble();
                        System.out.printf("El area del rectangulo es : %.2f%n",areaRectangulo(base, altura));
                        break;
                case 5: System.out.println("Salida exitosa.");
                        break;
            }
        }while(opcion != 5);
    }
    
}
