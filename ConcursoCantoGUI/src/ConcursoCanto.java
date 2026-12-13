import java.util.Scanner;

public class ConcursoCanto {
    private String nombre, organizador;
    private int anio;
    private Inscripcion[] inscripciones;
    private int nroInscripciones;
    private int siguienteCodigo = 1;
    private ArchInscripcion arch = new ArchInscripcion("inscripciones.dat");
    private Etapa preS = new Etapa();
    private Etapa granF = new Etapa();

    public ConcursoCanto() {
        nombre = "";
        organizador = "";
        anio = 0;
        nroInscripciones = 0;
        inscripciones = new Inscripcion[200];
        preS = new Etapa("Preseleccion");
        granF = new Etapa("Gran Final");
    }
    public ConcursoCanto(String n, String o, int a) {
        nombre = n;
        organizador = o;
        anio = a;
        nroInscripciones = 0;
        inscripciones = new Inscripcion[200];
        preS = new Etapa("Preseleccion");
        granF = new Etapa("Gran Final");
    }
    public void leer() {
        Scanner sc = new Scanner(System.in);
        System.out.println("DATOS DEL CONCURSO");
        System.out.println("Nombre del concurso: ");
        nombre = sc.nextLine();
        System.out.println("Nombre de la organizacion: ");
        organizador = sc.nextLine();
        System.out.println("Año: ");
        anio = sc.nextInt();
        sc.nextLine();
    }
    public void mostrar() {
        System.out.println("CONCURSO");
        System.out.println("Nombre: "+nombre);
        System.out.println("Organizador: "+organizador);
        System.out.println("Anio: "+anio);
        System.out.println("Inscritos: "+nroInscripciones);
        for (int i = 0; i < nroInscripciones; i++) {
            inscripciones[i].mostrar();
            System.out.println();
        }
        preS.mostrar();
        System.out.println();
        granF.mostrar();
    }
    public Etapa elegirEtapa() {
        Scanner sc = new Scanner(System.in);
        int op;
        do {
            System.out.print("Etapa (1 = Preseleccion, 2 = Gran Final): ");
            op = sc.nextInt();
            sc.nextLine();
        } while (op != 1 && op != 2);
        if (op == 1) {
            return preS;
        }
        return granF;
    }
    public boolean programarPreseleccion() {
        if (nroInscripciones == 0) {
            System.out.println("No hay estudiantes inscritos");
            return false;
        }
        if (preS.tienePresentaciones()) {
            System.out.println("La preseleccion ya fue programada");
            return false;
        }
        preS.leer();
        preS.asignarCupo(nroInscripciones);
        for (int i = 0; i < nroInscripciones; i++) {
            Presentacion p = new Presentacion();
            p.asignarParticipante(inscripciones[i]);
            System.out.print("Presentacion de  ");
            inscripciones[i].mostrarResumen();
            System.out.println();
            p.leer();
            preS.agregarPresentacion(p);
        }
        System.out.println("Preseleccion programada");
        return true;
    }
    public boolean programarGranFinal() {
        if (!preS.estaFinalizada()) {
            System.out.println("Primero debe cerrarse la preseleccion");
            return false;
        }
        if (granF.tienePresentaciones()) {
            System.out.println("La Gran Final ya fue programada");
            return false;
        }
        int n = preS.contarClasificadas();
        if (n == 0) {
            System.out.println("No hay clasificados");
            return false;
        }
        granF.leer();
        granF.asignarCupo(n);
        preS.pasarClasificadosA(granF);
        System.out.println("Gran Final programada con "+n+" finalistas");
        return true;
    }
    public boolean estaInscrito(int ru) {
        return buscarInscripcion(ru) != null;
    }
    public Inscripcion buscarInscripcion(int ru) {
        for (int i = 0; i < nroInscripciones; i++) {
            if (inscripciones[i].getRu() == ru) {
                return inscripciones[i];
            }
        }
        return null;
    }
    public boolean inscribirEstudiante() {
        if (nroInscripciones >= 200) {
            System.out.println("Ya no hay cupo de inscripciones");
            return false;
        }
        if (preS.tienePresentaciones()) {
            System.out.println("La preseleccion ya fue programada");
            return false;
        }
        Inscripcion ins = new Inscripcion(siguienteCodigo);
        ins.leer();
        if (estaInscrito(ins.getRu())) {
            System.out.println("Ese estudiante ya esta inscrito");
            return false;
        }
        inscripciones[nroInscripciones] = ins;
        nroInscripciones++;
        arch.adicionar(ins);
        siguienteCodigo++;
        System.out.println("Inscripcion registrada. Codigo: " + (siguienteCodigo - 1));
        return true;
    }
    public boolean registrarJurado(Etapa etapa, Jurado jurado) {
        if (etapa != preS && etapa != granF) {
            System.out.println("Esa etapa no pertenece a este concurso");
            return false;
        }
        if (etapa.agregarJurado(jurado)) {
            System.out.println("Jurado registrado");
            return true;
        }
        System.out.println("No se pudo registrar");
        return false;
    }
    public boolean cerrarEtapa(Etapa etapa) {
        if (etapa != preS && etapa != granF) {
            System.out.println("Esa etapa no pertenece a este concurso");
            return false;
        }
        if (etapa.estaFinalizada()) {
            System.out.println("Esa etapa ya esta cerrada");
            return false;
        }
        etapa.determinarResultado();
        etapa.cerrar();
        etapa.mostrarResultados();
        return true;
    }
    public boolean cerrarEtapa(int num) {
        if (num == 1) {
            return cerrarEtapa(preS);
        }
        if (num == 2) {
            return cerrarEtapa(granF);
        }
        System.out.println("Numero de etapa invalido");
        return false;
    }

    public void listarInscritosPorCarrera(String carreraX) {
        System.out.println("INSCRITOS DE LA CARRERA: " + carreraX);
        boolean encontrado = false;
        for (int i = 0; i < nroInscripciones; i++) {
            if (inscripciones[i].tieneCarrera(carreraX)) {
                inscripciones[i].mostrar();
                System.out.println();
                encontrado = true;
            }
        }
        if (!encontrado) {
            System.out.println("No hay inscritos registrados en esa carrera");
        }
    }
    public boolean eliminarInscripcionPorRU(int ruX) {
        if (preS.tienePresentaciones()) {
            System.out.println("No se puede eliminar: la preseleccion ya fue programada");
            return false;
        }
        int pos = -1;
        for (int i = 0; i < nroInscripciones; i++) {
            if (inscripciones[i].getRu() == ruX) {
                pos = i;
                break;
            }
        }
        if (pos == -1) {
            System.out.println("No se encontro ningun inscrito con RU: " + ruX);
            return false;
        }
        for (int i = pos; i < nroInscripciones - 1; i++) {
            inscripciones[i] = inscripciones[i + 1];
        }
        inscripciones[nroInscripciones - 1] = null;
        nroInscripciones--;
        arch.eliminar(ruX);
        System.out.println("Inscripcion con RU " + ruX + " eliminada con exito");
        return true;
    }
    public void buscarPromedioPorRU(Etapa etapa, int ruX) {
        if (etapa != preS && etapa != granF) {
            System.out.println("Esa etapa no pertenece a este concurso");
            return;
        }
        etapa.buscarPromedioPorRU(ruX);
    }
    public int contarJuradosPorEspecialidad(Etapa etapa, String especX, int aniosN) {
        if (etapa != preS && etapa != granF) {
            System.out.println("Esa etapa no pertenece a este concurso");
            return 0;
        }
        return etapa.contarJuradosPorEspecialidad(especX, aniosN);
    }
    public boolean modificarCancionPresentacion(Etapa etapa, int ruX, Cancion nuevaCancion) {
        if (etapa != preS && etapa != granF) {
            System.out.println("Esa etapa no pertenece a este concurso");
            return false;
        }
        return etapa.modificarCancionPresentacion(ruX, nuevaCancion);
    }
    public void cargarInscripciones() {
        nroInscripciones = arch.cargar(inscripciones);
        siguienteCodigo = 1;
        for (int i = 0; i < nroInscripciones; i++) {
            if (inscripciones[i].getCodigo() >= siguienteCodigo) {
                siguienteCodigo = inscripciones[i].getCodigo() + 1;
            }
        }
        System.out.println("Inscripciones cargadas desde el archivo: " + nroInscripciones);
    }
    public void listarArchivo() {
        arch.listado();
    }
    public int getNroInscripciones() {
        return nroInscripciones;
    }
    public Inscripcion getInscripcion(int i) {
        return inscripciones[i];
    }
    public Etapa getEtapa(int num) {
        if (num == 1) {
            return preS;
        }
        return granF;
    }
    public boolean inscribirEstudiante(String fecha, Estudiante est) {
        if (nroInscripciones >= 200) {
            System.out.println("Ya no hay cupo de inscripciones");
            return false;
        }
        if (preS.tienePresentaciones()) {
            System.out.println("La preseleccion ya fue programada");
            return false;
        }
        if (estaInscrito(est.getRu())) {
            System.out.println("Ese estudiante ya esta inscrito");
            return false;
        }
        Inscripcion ins = new Inscripcion(siguienteCodigo, fecha, est);
        inscripciones[nroInscripciones] = ins;
        nroInscripciones++;
        arch.adicionar(ins);
        siguienteCodigo++;
        System.out.println("Inscripcion registrada. Codigo: " + (siguienteCodigo - 1));
        return true;
    }
    public boolean programarPreseleccion(String f, String h, String l, Presentacion[] ps) {
        if (nroInscripciones == 0) {
            System.out.println("No hay estudiantes inscritos");
            return false;
        }
        if (preS.tienePresentaciones()) {
            System.out.println("La preseleccion ya fue programada");
            return false;
        }
        if (ps.length != nroInscripciones) {
            System.out.println("Faltan datos de presentaciones");
            return false;
        }
        preS.setDatos(f, h, l);
        preS.asignarCupo(nroInscripciones);
        for (int i = 0; i < ps.length; i++) {
            preS.agregarPresentacion(ps[i]);
        }
        System.out.println("Preseleccion programada");
        return true;
    }
    public boolean programarGranFinal(String f, String h, String l, Presentacion[] ps) {
        if (!preS.estaFinalizada()) {
            System.out.println("Primero debe cerrarse la preseleccion");
            return false;
        }
        if (granF.tienePresentaciones()) {
            System.out.println("La Gran Final ya fue programada");
            return false;
        }
        int n = preS.contarClasificadas();
        if (n == 0) {
            System.out.println("No hay clasificados");
            return false;
        }
        if (ps.length != n) {
            System.out.println("Faltan datos de los finalistas");
            return false;
        }
        granF.setDatos(f, h, l);
        granF.asignarCupo(n);
        for (int i = 0; i < ps.length; i++) {
            granF.agregarPresentacion(ps[i]);
        }
        System.out.println("Gran Final programada con " + n + " finalistas");
        return true;
    }
    public boolean cerrarEtapa(Etapa etapa, int nClasifican) {
        if (etapa != preS && etapa != granF) {
            System.out.println("Esa etapa no pertenece a este concurso");
            return false;
        }
        if (etapa.estaFinalizada()) {
            System.out.println("Esa etapa ya esta cerrada");
            return false;
        }
        if (etapa == preS && (nClasifican < 1 || nClasifican > etapa.getNroPresentaciones())) {
            System.out.println("Cantidad de clasificados invalida");
            return false;
        }
        etapa.determinarResultado(nClasifican);
        etapa.cerrar();
        etapa.mostrarResultados();
        return true;
    }
}
