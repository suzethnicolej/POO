import java.util.Scanner;

public class PistaMusical extends Acompanamiento {
    private String formato;

    public PistaMusical() {
        super();
        formato = "";
    }
    public PistaMusical(String n, String f) {
        super(n);
        formato = f;
    }
    public void leer() {
        super.leer();
        Scanner sc = new Scanner(System.in);
        System.out.print("Formato de la pista: ");
        formato = sc.nextLine();
        
    }
    public void describir() {
        super.describir();
        System.out.println("Formato: "+formato);
    }
}
