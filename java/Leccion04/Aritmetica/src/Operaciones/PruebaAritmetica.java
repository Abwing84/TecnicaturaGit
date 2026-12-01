
package Operaciones;
/// Clase 5.1 Clase Aritmética: Creamos un objeto.Parte 3 solucion...//
// No es buena practica crear el main dentro de donde creamos 
// la clase y los atributos...//

public class PruebaAritmetica {// Esta en PascalCase...//
    public static void main(String[] args) {
        var a = 10;// variables locales // 6.2 Alcance de variables
        int b = 7;// Memoria stack// 6.3 Engineer Java: Memoria stack 
        miMetodo();// Llamamos el nuevo metodo 6.2 Alcance de variab
        Aritmetica aritmetica1 = new Aritmetica();  
        aritmetica1.a = 3;
        aritmetica1.b = 7;
        //aritmetica1 = null;// esto no se debe utilizar...//
        aritmetica1.sumarNumeros();// Llama al metodo, que estaba sumando (ver clase aritmetica)...//    
     
// Clase 5.2 Clase Aritmética: Creamos un método, recorremos con Debbug...//
// Creamos otro metodo...//
// Para almacenar un objeto o los atributos se utiliza la memoria heap...//
// de arriba 6.3 Engineer Java: Memoria stack y heap...//
        int resultado = aritmetica1.sumarConRetorno();
        System.out.println("resultado = " + resultado);
        
// Clase 5.3 Paso de argumentos a un método...//        
        resultado = aritmetica1.sumarConArgumentos(12, 26);
        System.out.println("resultado usando argumnetos = "+resultado);
        // 6.1 Sobrecarga de métodos
        System.out.println("aritmetica1 a: "+aritmetica1.a);
        System.out.println("aritmetica1 b: "+aritmetica1.b);
        
        Aritmetica aritmetica2 = new Aritmetica(5, 8);
        System.out.println("aritmetica2 = "+aritmetica2.a);
        System.out.println("aritmetica2 = "+aritmetica2.b);
        // 6.3 Engineer Java: Memoria stack y heap, tratamiento de residuos
        //aritmetica1 = null; el recolector de residuo lo hace automaticamente el compilador
        //System.gc();// Gargbage colector, se utiliza para limpiar residuos del programa
        // es muy pesado y es innecesario...//
        Persona persona = new Persona("Abel", "Astudillo");// 7.1 creo un objeto persona de tipo string...//
        System.out.println("persona = " + persona);
        System.out.println("Persona nombre: "+persona.nombre);
        System.out.println("Persona apellido: "+persona.apellido);
    }     
// 6.2 Alcance de variables
// 7.1 Modularidad creamos un nuevo metodo    
    public static void miMetodo(){// otro metodo // MODULARIDAD...//
        //a = 10;//una variable esta limitada... da error ...//
        System.out.println("Aqui hay otro metodo");
    }
} 

// Clase 7.1 Uso de la palabra this Parte 1 y crear una clase a continuación de otra...//
// No puede ser de tipo publica, solo una puede ser publica...
// El tipo de modificador de acceso se lo conoce como default o package, y no nunca se va a
// mostrar y no es necesario escribirlo, solo al omitirlo cualquier moficador es asi como se 
// lo va a conocer...//
// La nueva clase que creamos...//
class Persona{
    String nombre;
    String apellido;
    
    Persona(String nombre, String apellido){// Constructor...//
        // HAY UN CONSTRUCTOR VACIO QUE ES EL ENCARGADO DE RESERVAR ESPACIO DE MEMORIA...//
        super();// Llamada al constructor de la clase Padre object, este es el constructor v...//
        Imprimir imprimir = new Imprimir();// 7.5 Uso de la palabra this Parte 3..//
        this.nombre = nombre;
        this.apellido = apellido;
        System.out.println("Objeto persona usando this: "+this);//7.4  Uso de la palabra this Parte 2...//
    }
}
//7.4  Uso de la palabra this Parte 2...//
class Imprimir{
    public Imprimir(){
        super(); // El constructor de la clase padre, para reservar memoria...//
    }
    
    public void imprimir (Persona persona){
        System.out.println("Persona desde la clase imprimir: "+persona);
        System.out.println("Impresion del objeto actual (this): "+this);
    }
}