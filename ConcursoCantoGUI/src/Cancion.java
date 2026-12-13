import java.util.Scanner;

public class Cancion {
    private String nombre, autor, genero;
    private double duracion;

    public Cancion(){
        nombre = "";
        autor = "";
        genero = "";
        duracion = 0;
    }
    public Cancion(String n, String a, String g, double d){
        nombre = n;
        autor = a;
        genero = g;
        duracion = d;
    }
    public void leer(){
        Scanner sc = new Scanner(System.in);
        System.out.print("Nombre de la cancion: ");
        nombre = sc.nextLine();
        System.out.print("Autor: ");
        autor = sc.nextLine();
        System.out.print("Genero: ");
        genero = sc.nextLine();
        System.out.print("Duracion (minutos): ");
        duracion = sc.nextDouble();
        sc.nextLine();
    }
    public Cancion copiar(){
        return new Cancion(nombre, autor, genero, duracion);
    }
    public void mostrar(){
        System.out.println("CANCIÓN");
        System.out.println("Nombre: "+nombre);
        System.out.println("Autor: "+autor);
        System.out.println("Genero: "+genero);
        System.out.println("Duracion: "+duracion);
    }

}
