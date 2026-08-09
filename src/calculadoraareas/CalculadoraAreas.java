
package calculadoraareas;

import java.util.InputMismatchException;
import java.util.Scanner;

/**
 *
 * @author kratos19-s
 */
public class CalculadoraAreas {
    public static Scanner scanner = new Scanner(System.in);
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
    public static double leerMedida(String mensaje){
        double medida = -1;
        do{
            try{
                System.out.print(mensaje);
                medida = scanner.nextDouble();
                if(medida<=0){
                    System.out.println("La medida debe ser positiva.");
                }
            }catch(InputMismatchException e){
                System.out.println("Debe ingresar un numero.");
                scanner.nextLine();
            }

        }while(medida<=0);
        return medida;
    }
    public static void main(String[] args) {
        String menu = """
                      \n======== CALCULADORA DE AREAS - Prueba Fetch ========
                      
                      1. Circulo
                      2. Cuadrado
                      3. Triangulo
                      4. Rectangulo
                      5. Salir
                      6. Perimetros
                     
                      Seleccione una opcion de la calculadora:""";
        int opcion;
        do{
            System.out.print(menu);
            opcion = scanner.nextInt();
            while(opcion<1 || opcion>6){
                System.out.println("\nPorfavor, ingresar una opcion valida del menu");
                System.out.print(menu);
                opcion = scanner.nextInt();
            }

            switch(opcion){
                case 1: {
                    double radio = leerMedida("Ingrese la medida del radio: ");
                    System.out.printf("El area del circulo es: %.2f%n",areaCirculo(radio));
                    break;
                }
                case 2: {
                    double lado = leerMedida("Ingrese la medida del lado: ");
                    System.out.printf("El area del cuadrado es: %.2f%n",areaCuadrado(lado));
                    break;
                }
                case 3: {
                    double base = leerMedida("Ingrese la medida de la base: ");
                    double altura = leerMedida("Ingrese la medida de la altura: ");
                    System.out.printf("El area del triangulo es: %.2f%n",areaTriangulo(base, altura));
                    break;
                }
                case 4: {
                    double base = leerMedida("Ingrese la medida de la base: ");
                    double altura = leerMedida("Ingrese la medida de la altura: ");
                    System.out.printf("El area del rectangulo es : %.2f%n",areaRectangulo(base, altura));
                    break;
                }
                case 5: {
                    System.out.println("Programa finalizado correctamente.");
                    break;
                }
                case 6: {
                    System.out.println("Modulo de perimetros en desarrollo.");
                    break;
                }
            }
        }while(opcion != 5);
    }
    
}
