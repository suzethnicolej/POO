import java.util.Scanner;

public class CalificacionJurado {
    private Jurado jurado;
    private double afinacion, ritmo, interpretacion, presenciaEscenica, dominio;

    public CalificacionJurado() {
        afinacion = 0;
        ritmo = 0;
        interpretacion = 0;
        presenciaEscenica = 0;
        dominio = 0;
    }
    public CalificacionJurado(double a, double r, double i, double p, double d) {
        afinacion = a;
        ritmo = r;
        interpretacion = i;
        presenciaEscenica = p;
        dominio = d;
    }
    public void asignarJurado(Jurado j) {
        jurado = j;
    }
    public void leer() {
        afinacion = leerPuntaje("Afinación");
        ritmo = leerPuntaje("Ritmo");
        interpretacion = leerPuntaje("Interpretación");
        presenciaEscenica = leerPuntaje("Presencia Escénica");
        dominio = leerPuntaje("Dominio");
    }
    private double leerPuntaje(String crit){
        Scanner sc = new Scanner(System.in);
        double punt;
        do {
            System.out.print(crit+" (0 a 10): ");
            punt = sc.nextDouble();
            sc.nextLine();
            if (!esPuntajeValido(punt)) {
                System.out.println("Puntuacion invalida, intente de nuevo");
            }
        } while (!esPuntajeValido(punt));
        return punt;
    }
    public boolean esPuntajeValido(double punt) {
        return punt >= 0 && punt <= 10;
    }
    public boolean esDe(Jurado j) {
        return jurado == j;
    }
    public double calcularTotal() {
        return afinacion + ritmo + interpretacion + presenciaEscenica + dominio;
    }
    public void mostrar() {
        if (jurado != null) {
            jurado.mostrarNombre();
        }
        System.out.println("CALIFICACIÓN JURADO");
        System.out.println("Afinación: "+afinacion);
        System.out.println("Ritmo: "+ritmo);
        System.out.println("Interpretación: "+interpretacion);
        System.out.println("Presencia Escénica: "+presenciaEscenica);
        System.out.println("Dominio: "+dominio);
    }
}
