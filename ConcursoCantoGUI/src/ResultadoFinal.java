import java.util.Scanner;

public class ResultadoFinal {
    private int puesto;
    private String premio;
    private Presentacion presentacion;

    public ResultadoFinal() {
        puesto = 0;
        premio = "";
    }
    public ResultadoFinal(int p, Presentacion pres) {
        puesto = p;
        switch (puesto) {
            case 1:
                premio = "Grabacion completa de audio y video 100% pagada (auspiciada por Sonic Boom y SQ Producciones)";
                break;
            case 2:
                premio = "Grabacion de cancion en musica y video con 70% de descuento";
                break;
            case 3:
                premio = "Grabacion de cancion en musica y video con 50% de descuento";
                break;
            default:
                premio = "Sin premio...";
                break;
        }
        presentacion = pres;
    }
    public void asignarPresentacion(Presentacion pres) {
        presentacion = pres;
    }
    public void mostrar() {
        System.out.println("PUESTO " + puesto);
        System.out.println("Premio: " + premio);
        presentacion.mostrarResumen();
    }
}