import java.util.Scanner;

public class Presentacion {
    private int orden, nroCalificaciones;
    private String hora;
    private boolean clasificada;
    private Inscripcion participante;
    private Cancion cancion = new Cancion();
    private Acompanamiento acompanamiento;
    private CalificacionJurado[] calificaciones = new CalificacionJurado[10];

    public Presentacion() {
        orden = 0;
        hora = "";
        clasificada = false;
        nroCalificaciones = 0;
        cancion = new Cancion();
    }
    public Presentacion(int o, String h) {
        orden = o;
        hora = h;
        clasificada = false;
        nroCalificaciones = 0;
        cancion = new Cancion();
    }
    public void asignarParticipante(Inscripcion ins) {
        participante = ins;
    }
    public void asignarAcompanamiento(Acompanamiento a) {
        acompanamiento = a;
    }
    public void leer(){
        Scanner sc = new Scanner(System.in);
        System.out.print("Orden de presentacion: ");
        orden = sc.nextInt();
        sc.nextLine();
        System.out.print("Hora: ");
        hora = sc.nextLine();
        System.out.println("Datos de la cancion: ");
        cancion.leer();
        while (acompanamiento == null) {
            System.out.println("Ingrese P si su acompañamiento es Pista Musical o I si es Instrumento Musical");
            String tipo = sc.nextLine();
            if(tipo.equalsIgnoreCase("P")){
                PistaMusical pista = new PistaMusical();
                pista.leer();
                asignarAcompanamiento(pista);
            } else if(tipo.equalsIgnoreCase("I")){
                InstrumentoMusical instrumento = new InstrumentoMusical();
                instrumento.leer();
                asignarAcompanamiento(instrumento);
            } else {
                System.out.println("Opcion invalida");
            }
        }
        nroCalificaciones = 0;
        clasificada = false;
    }
    public void cambiarCancion(Cancion nuevaCancion) {
        cancion = nuevaCancion;
    }
    public void cambiarCancion(String nombre, String autor, String genero, double duracion) {
        cancion = new Cancion(nombre, autor, genero, duracion);
    }
    public boolean fueCalificadaPor(Jurado j) {
        for (int i = 0; i < nroCalificaciones; i++) {
            if (calificaciones[i].esDe(j)) {
                return true;
            }
        }
        return false;
    }
    public boolean fueCalificadaPorTodos(int nroJurados) {
        return nroCalificaciones == nroJurados;
    }
    public boolean agregarCalificacion(CalificacionJurado cal) {
        if (nroCalificaciones >= 10) {
            return false;
        }
        calificaciones[nroCalificaciones] = cal;
        nroCalificaciones++;
        return true;
    }
    public double calcularPromedio() {
        if (nroCalificaciones == 0) {
            return 0;
        }
        double suma = 0;
        for (int i = 0; i < nroCalificaciones; i++) {
            suma = suma + calificaciones[i].calcularTotal();
        }
        return suma / nroCalificaciones;
    }

    public int getRu() {
        return participante.getRu();
    }

    public void marcarClasificada() {
        clasificada = true;
    }

    public boolean estaClasificada() {
        return clasificada;
    }
    public Presentacion copiarParaFinal() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Finalista -> ");
        participante.mostrarResumen();
        System.out.println();
        System.out.print("Orden de presentacion en la Gran Final: ");
        int o = sc.nextInt();
        sc.nextLine();
        System.out.print("Hora: ");
        String h = sc.nextLine();
        Presentacion nueva = new Presentacion(o, h);
        nueva.asignarParticipante(participante);
        nueva.asignarAcompanamiento(acompanamiento);
        nueva.cambiarCancion(cancion.copiar());
        System.out.print("Cambia de cancion para la final? (S/N): ");
        String r = sc.nextLine();
        if (r.equalsIgnoreCase("S")) {
            Cancion otra = new Cancion();
            otra.leer();
            nueva.cambiarCancion(otra);
        }
        return nueva;
    }
    public void mostrar(){
        System.out.println("PRESENTACION");
        System.out.println("Orden de presentacion: "+orden);
        System.out.println("Hora: "+hora);
        participante.mostrar();
        cancion.mostrar();
        acompanamiento.describir();
        for(int i=0; i<nroCalificaciones; i++){
            calificaciones[i].mostrar();
        }
        if (nroCalificaciones > 0) {
            System.out.println("Promedio: "+calcularPromedio());
        }
        if (clasificada) {
            System.out.println("Estado: CLASIFICADA a la Gran Final");
        }
    }
    public void mostrarResumen() {
        participante.mostrarResumen();
        System.out.print("Promedio: "+calcularPromedio()+" ");
        if (clasificada) {
            System.out.print("CLASIFICADA");
        }
        System.out.println();
    }
    
    
     
    public Presentacion copiarParaFinal(int o, String h, Cancion otra) {
        Presentacion nueva = new Presentacion(o, h);
        nueva.asignarParticipante(participante);
        nueva.asignarAcompanamiento(acompanamiento);
        if (otra != null) {
            nueva.cambiarCancion(otra);
        } else {
            nueva.cambiarCancion(cancion.copiar());
        }
        return nueva;
    }
    public String getResumen() {
        return participante.getResumen() + " - Promedio: " + calcularPromedio();
    }
}
