
package calculadoraareas;

import java.util.Scanner;

/**
 *
 * @author kratos19-s
 */
public class CalculadoraAreas {

    public static void main(String[] args) {
        String menu = """
                      ======== CALCULADORA DE AREAS ========
                      
                      1. Circulo
                      2. Cuadrado
                      3. Triangulo
                      4. Rectangulo
                      5. Salir
                      
                      Seleccione una opción: 
                      """;
        Scanner leer = new Scanner (System.in);
        System.out.print(menu);
        int opcion = leer.nextInt();
        while(opcion<1 || opcion>5){
            System.out.println("\nPorfavor ingresar una opcion valida del menu");
            System.out.print(menu);
            opcion = leer.nextInt();
        }
        System.out.println("\nFuncionalidad en desarrollo.");
    }
    
}
