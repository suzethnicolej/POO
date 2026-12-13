import java.util.Scanner;
import java.io.Serializable;

public class Persona implements Serializable {
    protected int ci;
    protected String[] nombre = new String[3];
    protected String correo, telefono;

    public Persona(){
        ci = 0;
        nombre[0] = "";
        nombre[1] = "";
        nombre[2] = "";
        correo = "";
        telefono = "";
    }
    public Persona(int c, String n, String ap, String am, String co, String t){
        ci = c;
        nombre[0] = n;
        nombre[1] = ap;
        nombre[2] = am;
        correo = co;
        telefono = t;
    }
    public void leer(){
        Scanner sc = new Scanner(System.in);
        System.out.print("CI: ");
        ci = sc.nextInt();
        sc.nextLine();
        System.out.print("Nombre: ");
        nombre[0] = sc.nextLine();
        System.out.print("Apellido paterno: ");
        nombre[1] = sc.nextLine();
        System.out.print("Apellido materno: ");
        nombre[2] = sc.nextLine();
        System.out.print("Correo: ");
        correo = sc.nextLine();
        System.out.print("Telefono: ");
        telefono = sc.nextLine();
        
    }
    public void mostrarDatos(){
        System.out.println("CI: "+ci);
        System.out.println("Nombre: "+nombre[0]+" "+nombre[1]+" "+nombre[2]);
        System.out.println("Correo: "+correo);
        System.out.println("Telefono: "+telefono);
    }
    public void mostrarNombre() {
        System.out.print(nombre[0]+" "+nombre[1]+" "+nombre[2]);
    }
    public int getCi() {
        return ci;
    }
    public String getNombreCompleto() {
        return nombre[0] + " " + nombre[1] + " " + nombre[2];
    }
}
