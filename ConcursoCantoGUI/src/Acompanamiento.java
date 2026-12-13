import java.util.Scanner;

public class Acompanamiento {
    protected String nombre;

    public Acompanamiento(){
        nombre = "";
    }
    public Acompanamiento(String n){
        nombre = n;
    }
    public void leer(){
        Scanner sc = new Scanner(System.in);
        System.out.print("Nombre del acompanamiento: ");
        nombre = sc.nextLine();
    }
    public void describir(){
        System.out.println("ACOMPAÑAMIENTO");
        System.out.println("Nombre: "+nombre);
    }
}
