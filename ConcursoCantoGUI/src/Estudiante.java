import java.util.Scanner;

public class Estudiante extends Persona{
    private int ru;
    private String facultad, carrera;

    public Estudiante(){
        super();
        ru = 0;
        facultad = "";
        carrera = "";
    }
    public Estudiante(int c, String n, String ap, String am, String co, String t, int r, String f, String ca){
        super(c, n, ap, am, co, t);
        ru = r;
        facultad = f;
        carrera = ca;
    }
    public void leer(){
        super.leer();
        Scanner sc = new Scanner(System.in);
        System.out.print("RU: ");
        ru = sc.nextInt();
        sc.nextLine();
        System.out.print("Facultad: ");
        facultad = sc.nextLine();
        System.out.print("Carrera: ");
        carrera = sc.nextLine();
    }
    public void mostrarDatos(){
        super.mostrarDatos();
        System.out.println("RU: "+ru);
        System.out.println("Facultad: "+facultad);
        System.out.println("Carrera: "+carrera);
    }
    public void mostrarEst() {
        mostrarNombre();
        System.out.print(" (RU: "+ru+")");
    }
    public int getRu() {
        return ru;
    }
    public String getCarrera() {
        return carrera;
    }
}
