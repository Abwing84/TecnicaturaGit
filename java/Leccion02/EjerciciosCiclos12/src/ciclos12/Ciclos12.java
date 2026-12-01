// 7.3 Ejercicio Ciclos 12 con la clase Scanner y JOptionPane...//
// Ejercicio 12: Pedir un numero y calcular su factorial
// Hacerlo con las dos clase. Scanner y JOptionPane...//
// en la misma hoja...//
package ciclos12;

//import java.util.Scanner;


import javax.swing.JOptionPane;

public class Ciclos12 {
    public static void main(String[] args) {
        //Scanner entrada = new Scanner(System.in);
        long factorial = 1;
        //System.out.println("Digite un numero: ");
        int numero = Integer.parseInt(JOptionPane.showInputDialog("Digite un numero: "));
        for(int i=1; i<=numero; i++){
            factorial *= i;
        }
        //System.out.println("\nEl factorial del numero ingresado es: "+factorial);
        JOptionPane.showMessageDialog(null, "El factorial del numero ingresado es: "+factorial);
    }
    // JOPtionPane LINEA 17 y 22
    // Scanner LINEA 14, 16 21
}
