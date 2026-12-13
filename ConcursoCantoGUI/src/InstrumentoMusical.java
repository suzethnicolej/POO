import java.util.Scanner;
public class InstrumentoMusical extends Acompanamiento {
    private String tipo;

    public InstrumentoMusical() {
        super();
        tipo = "";
    }
    public InstrumentoMusical(String n, String t) {
        super(n);
        tipo = t;
    }
    public void leer() {
        super.leer();
        Scanner sc = new Scanner(System.in);
        System.out.print("Tipo de instrumento (cuerda, viento, percusion, teclado): ");
        tipo = sc.nextLine();
    }
    public void describir() {
        super.describir();
        System.out.println("Tipo: "+tipo);
    }
}
