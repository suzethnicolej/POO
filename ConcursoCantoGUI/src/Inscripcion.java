import java.util.Scanner;
import java.io.Serializable;

public class Inscripcion implements Serializable {
    private int codigo;
    private String fecha;
    Estudiante estudiante;

    public Inscripcion() {
        codigo = 0;
        fecha = "";
        estudiante = new Estudiante();
    }
    public Inscripcion(int c) {
        codigo = c;
        fecha = "";
        estudiante = new Estudiante();
    }
    public Inscripcion(int c, String f, Estudiante e) {
        codigo = c;
        fecha = f;
        estudiante = e;
    }
    public String getResumen() {
        return "Inscripcion " + codigo + ": " + estudiante.getNombreCompleto() + " (RU: " + estudiante.getRu() + ")";
    }
    public void leer() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Fecha de inscripcion: ");
        fecha = sc.nextLine();
        System.out.println("Datos del estudiante:");
        estudiante.leer();
    }
    public int getCodigo() {
        return codigo;
    }
    public int getRu() {
        return estudiante.getRu();
    }
    public void mostrar(){
        System.out.println("INSCRIPCION ");
        System.out.println("Codigo: "+codigo);
        System.out.println("Fecha: "+fecha);
        estudiante.mostrarEst();
    }
    public void mostrarResumen() {
        System.out.print("Inscripcion "+codigo+": ");
        estudiante.mostrarEst();
    }
    public boolean tieneCarrera(String carreraX) {
        return estudiante.getCarrera().equalsIgnoreCase(carreraX);
    }
}
