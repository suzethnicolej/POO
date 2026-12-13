import java.util.Scanner;

public class Etapa {
    private String nombreEtapa, fecha, horario, lugar;
    private boolean finalizada;
    private int cupo, nroJurados, nroPresentaciones, nroResultados;
    private Jurado[] jurados;
    private Presentacion[] presentaciones;
    private ResultadoFinal[] resultados;
    
    public Etapa() {
        nombreEtapa = "";
        fecha = "";
        horario = "";
        lugar = "";
        finalizada = false;
        cupo = 0;
        nroJurados = 0;
        nroPresentaciones = 0;
        nroResultados = 0;
        jurados = new Jurado[10];
        presentaciones = new Presentacion[200];
        resultados = new ResultadoFinal[3];
    }
    public Etapa(String n) {
        nombreEtapa = n;
        fecha = "";
        horario = "";
        lugar = "";
        finalizada = false;
        cupo = 0;
        nroJurados = 0;
        nroPresentaciones = 0;
        nroResultados = 0;
        jurados = new Jurado[10];
        presentaciones = new Presentacion[200];
        resultados = new ResultadoFinal[3];
    }
    public void asignarCupo(int c) {
        cupo = c;
    }
    public boolean estaFinalizada() {
        return finalizada;
    }
    public boolean tienePresentaciones() {
        return nroPresentaciones > 0;
    }
    public void cerrar() {
        finalizada = true;
    }
    private boolean esPreseleccion() {
        return nombreEtapa != null && nombreEtapa.equals("Preseleccion");
    }
    public void leer() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Datos de la etapa: "+nombreEtapa);
        System.out.print("Fecha: ");
        fecha = sc.nextLine();
        System.out.print("Horario: ");
        horario = sc.nextLine();
        System.out.print("Lugar: ");
        lugar = sc.nextLine();
    }
    public void mostrar() {
        System.out.println("ETAPA: "+nombreEtapa);
        System.out.println("Fecha: "+fecha);
        System.out.println("Horario: "+horario);
        System.out.println("Lugar: "+lugar);
        System.out.println("Cupo: "+cupo);
        if (finalizada) {
            System.out.println("Estado: CERRADA");
        } else {
            System.out.println("Estado: ABIERTA");
        }
        System.out.println("Jurados registrados: "+nroJurados);
        for (int i = 0; i < nroJurados; i++) {
            jurados[i].mostrarDatos();
            System.out.println();
        }
        System.out.println("Presentaciones: "+nroPresentaciones);
    }
    public void mostrarPresentaciones() {
        System.out.println("PRESENTACIONES "+nombreEtapa);
        if (nroPresentaciones == 0) {
            System.out.println("Aun no hay presentaciones");
        }
        for (int i = 0; i < nroPresentaciones; i++) {
            presentaciones[i].mostrar();
            System.out.println();
        }
    }
    public boolean agregarJurado(Jurado jurado) {
        if (finalizada || nroJurados >= 10) {
            return false;
        }
        for (int i = 0; i < nroJurados; i++) {
            if (jurados[i].getCi() == jurado.getCi()) {
                return false;
            }
        }
        jurados[nroJurados] = jurado;
        nroJurados++;
        return true;
    }
    public Jurado buscarJurado(int ci) {
        for (int i = 0; i < nroJurados; i++) {
            if (jurados[i].getCi() == ci) {
                return jurados[i];
            }
        }
        return null;
    }
    public Jurado buscarJurado(Jurado jurado) {
        return buscarJurado(jurado.getCi());
    }
    public boolean agregarPresentacion(Presentacion pres) {
        if (finalizada || nroPresentaciones >= cupo || nroPresentaciones >= 200) {
            return false;
        }
        for (int i = 0; i < nroPresentaciones; i++) {
            if (presentaciones[i].getRu() == pres.getRu()) {
                return false;
            }
        }
        presentaciones[nroPresentaciones] = pres;
        nroPresentaciones++;
        return true;
    }
    public Presentacion buscarPresentacion(int ru) {
        for (int i = 0; i < nroPresentaciones; i++) {
            if (presentaciones[i].getRu() == ru) {
                return presentaciones[i];
            }
        }
        return null;
    }
    public Presentacion buscarPresentacion(Inscripcion ins) {
        return buscarPresentacion(ins.getRu());
    }
    public boolean calificarPresentacion(int ru, Jurado jurado) {
        if (finalizada) {
            System.out.println("La etapa ya esta cerrada");
            return false;
        }
        Presentacion p = buscarPresentacion(ru);
        if (p == null) {
            System.out.println("Presentacion inexistente en esta etapa");
            return false;
        }
        if (p.fueCalificadaPor(jurado)) {
            System.out.println("Ese jurado ya califico esta presentacion");
            return false;
        }
        boolean ok = jurado.calificar(p);
        if (ok) {
            System.out.println("Calificacion registrada");
        }
        return ok;
    }
    public void ordenarPorPuntaje() {
        for (int i = 0; i < nroPresentaciones - 1; i++) {
            for (int j = 0; j < nroPresentaciones - 1 - i; j++) {
                if (presentaciones[j].calcularPromedio() < presentaciones[j+1].calcularPromedio()) {
                    Presentacion aux = presentaciones[j];
                    presentaciones[j] = presentaciones[j+1];
                    presentaciones[j+1] = aux;
                }
            }
        }
    }
    public void determinarResultado() {
        ordenarPorPuntaje();
        if (esPreseleccion()) {
            Scanner sc = new Scanner(System.in);
            int n;
            boolean valido;
            do {
                System.out.print("Cuantos participantes clasifican a la Gran Final?");
                n = sc.nextInt();
                sc.nextLine();
                valido = (n >= 1 && n <= nroPresentaciones);
                if (!valido) {
                    System.out.println("Cantidad invalida");
                } 
            } while (!valido);
            for (int i = 0; i < n; i++) {
                presentaciones[i].marcarClasificada();
            }
        } else {
            nroResultados = 0;
            int total = 3;
            if (nroPresentaciones < 3) {
                total = nroPresentaciones;
            }
            for (int i = 0; i < total; i++) {
                ResultadoFinal r = new ResultadoFinal(i+1, presentaciones[i]);
                resultados[nroResultados] = r;
                nroResultados++;
            }
        }
    }
    public int contarClasificadas() {
        int cont = 0;
        for (int i = 0; i < nroPresentaciones; i++) {
            if (presentaciones[i].estaClasificada()) {
                cont++;
            }
        }
        return cont;
    }
    public void pasarClasificadosA(Etapa des) {
        for (int i = 0; i < nroPresentaciones; i++) {
            if (presentaciones[i].estaClasificada()) {
                Presentacion nueva = presentaciones[i].copiarParaFinal();
                des.agregarPresentacion(nueva);
            }
        }
    }
    public void mostrarResultados() {
        System.out.println("RESULTADOS "+nombreEtapa);
        if (!finalizada) {
            System.out.println("La etapa aun no fue cerrada");
            return;
        }
        if (esPreseleccion()) {
            System.out.println("Ranking de la preseleccion:");
            for (int i = 0; i < nroPresentaciones; i++) {
                System.out.print((i+1) + ". ");
                presentaciones[i].mostrarResumen();
            }
        } else {
            for (int i = 0; i < nroResultados; i++) {
                resultados[i].mostrar();
                System.out.println();
            }
        }
    }
    public void buscarPromedioPorRU(int ruX) {
        Presentacion p = buscarPresentacion(ruX);
        if (p != null) {
            System.out.println("Participante encontrado en " + nombreEtapa + ". Promedio: " + p.calcularPromedio());
        } else {
            System.out.println("No se encontro presentacion para el RU: " + ruX);
        }
    }
    public int contarJuradosPorEspecialidad(String especX, int aniosN) {
        int cont = 0;
        for (int i = 0; i < nroJurados; i++) {
            if (jurados[i].esDeEspecialidadYExperiencia(especX, aniosN)) {
                cont++;
            }
        }
        return cont;
    }
    public boolean modificarCancionPresentacion(int ruX, Cancion nuevaCancion) {
        if (finalizada) {
            System.out.println("La etapa ya esta cerrada");
            return false;
        }
        Presentacion p = buscarPresentacion(ruX);
        if (p == null) {
            System.out.println("Presentacion inexistente en esta etapa");
            return false;
        }
        p.cambiarCancion(nuevaCancion);
        System.out.println("Cancion actualizada correctamente");
        return true;
    }
    public void setDatos(String f, String h, String l) {
        fecha = f;
        horario = h;
        lugar = l;
    }
    public int getNroPresentaciones() {
        return nroPresentaciones;
    }
    public Presentacion getPresentacion(int i) {
        return presentaciones[i];
    }
    public boolean calificarPresentacion(int ru, Jurado jurado, CalificacionJurado cal) {
        if (finalizada) {
            System.out.println("La etapa ya esta cerrada");
            return false;
        }
        Presentacion p = buscarPresentacion(ru);
        if (p == null) {
            System.out.println("Presentacion inexistente en esta etapa");
            return false;
        }
        if (p.fueCalificadaPor(jurado)) {
            System.out.println("Ese jurado ya califico esta presentacion");
            return false;
        }
        cal.asignarJurado(jurado);
        boolean ok = p.agregarCalificacion(cal);
        if (ok) {
            System.out.println("Calificacion registrada");
        }
        return ok;
    }
    public void determinarResultado(int n) {
        ordenarPorPuntaje();
        if (esPreseleccion()) {
            for (int i = 0; i < n && i < nroPresentaciones; i++) {
                presentaciones[i].marcarClasificada();
            }
        } else {
            nroResultados = 0;
            int total = 3;
            if (nroPresentaciones < 3) {
                total = nroPresentaciones;
            }
            for (int i = 0; i < total; i++) {
                resultados[nroResultados] = new ResultadoFinal(i + 1, presentaciones[i]);
                nroResultados++;
            }
        }
    }
}
