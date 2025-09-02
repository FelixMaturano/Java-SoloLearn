/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Programasa;


import java.util.Scanner;
/**
 *
 * @author Felix
 */
public class Programs {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        System.out.println("Points");
        System.out.println(500);

        String name;
        name = "Felix";
        System.out.println(name);
        
        // Otra manera de declarar
        String names = "James";
        System.out.println(names);
        
        //Una variable puede cambiar su valor durante el protgrama
        name = "Dariel";
        System.out.println(name);

         //TIPOS enteereo
        int age = 42;
        System.out.println(age);
        
        // double para decimales
        double height = 189.87;
        System.out.println(height);
        
        
        // float -> es otro tipo de decimal al final f
        float weight = 1.94f;
        System.out.println(weight);
        
        //NOTA: si quieres precision utiliza double
        // float menos memoria y errores para calc precisos
        
        
        //TIPO: char
        char letter = 'B';
        System.out.println(letter);
        
        
        
        
        boolean isOpen = false;
        System.out.println(isOpen);
        
        //--------------------------------------------------------
        // Haciendo matematicas
        int x = 6;
        int y = 3;
        System.out.println(x+y);
        
        
        int w = 15; int z =4;
        int result = w/z;
        System.out.println(result);
        
        int f=8; int g=3;
        int resultado = f%g;
        System.out.println(resultado);
        
        String firstname = "James";
        String lastname = "Smit";
        String fullname = firstname + lastname;
        
        System.out.println(fullname);
        
        
        // Input
        Scanner sc = new Scanner(System.in);
        
        // Aqui recibimos una entrada Stirng 
        String nombre = sc.nextLine();
        System.out.println("Name: "+ nombre);

        int ages = sc.nextInt();
        System.out.println("Age: " + ages);
        
        
        
        
        
        
        
        
        
        
        
        
    }
}
