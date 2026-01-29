import java.util.Scanner;
public class condicionales {
    public static void main(String[] args) {
        Scanner anio = new Scanner(System.in);
        System.out.println("ingresa tu edad; ");
        int edad = anio.nextInt();

        if (edad>=18) {
            System.out.println("puedes pasar a ver la pelicula de acción");
        }else{
            System.out.println("eres menor de edad");
        }
            
        }

        
    }
    

