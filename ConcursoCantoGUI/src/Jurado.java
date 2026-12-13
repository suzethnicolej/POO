import java.util.Scanner;

public class Jurado extends Persona{
    private String especialidad, procedencia;
    private int aniosExperiencia;

    public Jurado(){
        super();
        especialidad = "";
        aniosExperiencia = 0;
        procedencia = "";
    }
    public Jurado(int c, String n, String ap, String am, String co, String t, String e, int a, String p){
        super(c, n, ap, am, co, t);
        especialidad = e;
        aniosExperiencia = a;
        procedencia = p;
    }
    public void leer(){
        super.leer();
        Scanner sc = new Scanner(System.in);
        System.out.print("Especialidad: ");
        especialidad = sc.nextLine();
        System.out.print("Años de experiencia: ");
        aniosExperiencia = sc.nextInt();
        sc.nextLine();
        System.out.print("Procedencia: ");
        procedencia = sc.nextLine();
        
    }
    public void mostrarDatos(){
        super.mostrarDatos();
        System.out.println("Especialidad: "+especialidad);
        System.out.println("Años de experiencia: "+aniosExperiencia);
        System.out.println("Procedencia: "+procedencia);
    }
    public boolean calificar(Presentacion presentacion) {
        CalificacionJurado c = new CalificacionJurado();
        c.asignarJurado(this);
        c.leer();
        return presentacion.agregarCalificacion(c);
    }
    public boolean esDeEspecialidadYExperiencia(String especX, int aniosN) {
        return especialidad.equalsIgnoreCase(especX) && aniosExperiencia > aniosN;
    }
}
