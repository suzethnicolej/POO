import javax.swing.*;
import java.awt.*;
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.Calendar;

/**
 * Ventana principal del Concurso de Canto.
 * Usa las mismas clases del proyecto de consola. Todo lo que esas clases
 * imprimen con System.out aparece en el area de texto de abajo.
 */
public class VentanaPrincipal extends JFrame {

    private ConcursoCanto concurso;
    private JTextArea salida = new JTextArea();

    public VentanaPrincipal() {
        super("Concurso de Canto");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        redirigirSalida();
        crearConcurso();
        setTitle("Concurso de Canto");

        JTabbedPane pestanas = new JTabbedPane();
        pestanas.addTab("Inscripciones", new JScrollPane(tabInscripciones()));
        pestanas.addTab("Etapas", new JScrollPane(tabEtapas()));
        pestanas.addTab("Jurados y calificaciones", new JScrollPane(tabJurados()));
        pestanas.addTab("Consultas", new JScrollPane(tabConsultas()));

        salida.setEditable(false);
        salida.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 12));
        JButton limpiar = new JButton("Limpiar salida");
        limpiar.addActionListener(e -> salida.setText(""));
        JPanel abajo = new JPanel(new BorderLayout(0, 4));
        abajo.add(new JLabel("Resultados:"), BorderLayout.NORTH);
        abajo.add(new JScrollPane(salida), BorderLayout.CENTER);
        abajo.add(limpiar, BorderLayout.SOUTH);

        JSplitPane division = new JSplitPane(JSplitPane.VERTICAL_SPLIT, pestanas, abajo);
        division.setResizeWeight(0.6);
        add(division);
        setSize(1000, 720);
        division.setDividerLocation(400);
        setLocationRelativeTo(null);

        concurso.cargarInscripciones();
    }

    // ------------------------------------------------------------------
    // Inicio
    // ------------------------------------------------------------------

    // Todo lo que se imprime con System.out se muestra en el area de texto
    private void redirigirSalida() {
        OutputStream destino = new OutputStream() {
            private final ByteArrayOutputStream buffer = new ByteArrayOutputStream();
            public void write(int b) {
                buffer.write(b);
            }
            public void write(byte[] b, int off, int len) {
                buffer.write(b, off, len);
                flush();
            }
            public void flush() {
                final String texto = new String(buffer.toByteArray(), StandardCharsets.UTF_8);
                buffer.reset();
                if (texto.length() > 0) {
                    SwingUtilities.invokeLater(() -> {
                        salida.append(texto);
                        salida.setCaretPosition(salida.getDocument().getLength());
                    });
                }
            }
        };
        try {
            System.setOut(new PrintStream(destino, true, "UTF-8"));
        } catch (UnsupportedEncodingException e) {
            System.setOut(new PrintStream(destino, true));
        }
    }

    private void crearConcurso() {
        JTextField nombre = new JTextField("Concurso de Canto");
        JTextField organizador = new JTextField("Universidad");
        JTextField anio = new JTextField(String.valueOf(Calendar.getInstance().get(Calendar.YEAR)));
        JPanel panel = formulario("Nombre del concurso:", nombre, "Organizador:", organizador, "Anio:", anio);
        int anioConcurso = Calendar.getInstance().get(Calendar.YEAR);
        String nom = "Concurso de Canto";
        String org = "Universidad";
        if (JOptionPane.showConfirmDialog(null, panel, "Datos del concurso",
                JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE) == JOptionPane.OK_OPTION) {
            if (nombre.getText().trim().length() > 0) {
                nom = nombre.getText().trim();
            }
            if (organizador.getText().trim().length() > 0) {
                org = organizador.getText().trim();
            }
            try {
                anioConcurso = Integer.parseInt(anio.getText().trim());
            } catch (NumberFormatException e) {
                // se queda con el anio actual
            }
        }
        concurso = new ConcursoCanto(nom, org, anioConcurso);
        setTitle(nom);
    }

    // ------------------------------------------------------------------
    // Pestana 1: Inscripciones
    // ------------------------------------------------------------------

    private JComponent tabInscripciones() {
        final JTextField fecha = campo(), ci = campo(), nombre = campo(), paterno = campo(),
                materno = campo(), correo = campo(), telefono = campo(), ru = campo(),
                facultad = campo(), carrera = campo();
        JPanel form = formulario("Fecha de inscripcion:", fecha, "CI:", ci, "Nombre:", nombre,
                "Apellido paterno:", paterno, "Apellido materno:", materno, "Correo:", correo,
                "Telefono:", telefono, "RU:", ru, "Facultad:", facultad, "Carrera:", carrera);

        JButton inscribir = boton("Inscribir", () -> {
            int vCi = entero(ci, "CI");
            int vRu = entero(ru, "RU");
            requerido(nombre, "Nombre");
            requerido(paterno, "Apellido paterno");
            requerido(carrera, "Carrera");
            Estudiante est = new Estudiante(vCi, nombre.getText().trim(), paterno.getText().trim(),
                    materno.getText().trim(), correo.getText().trim(), telefono.getText().trim(),
                    vRu, facultad.getText().trim(), carrera.getText().trim());
            if (concurso.inscribirEstudiante(fecha.getText().trim(), est)) {
                limpiar(ci, nombre, paterno, materno, correo, telefono, ru, facultad, carrera);
            }
        });
        JButton mostrar = boton("Mostrar concurso", () -> concurso.mostrar());
        JButton porCarrera = boton("Listar por carrera", () -> {
            String c = JOptionPane.showInputDialog(this, "Carrera:");
            if (c != null) {
                concurso.listarInscritosPorCarrera(c.trim());
            }
        });
        JButton eliminar = boton("Eliminar por RU", () -> {
            String r = JOptionPane.showInputDialog(this, "RU del inscrito a eliminar:");
            if (r != null) {
                concurso.eliminarInscripcionPorRU(entero(r, "RU"));
            }
        });
        JButton archivo = boton("Ver archivo guardado", () -> concurso.listarArchivo());
        return pestana(form, inscribir, mostrar, porCarrera, eliminar, archivo);
    }

    // ------------------------------------------------------------------
    // Pestana 2: Etapas
    // ------------------------------------------------------------------

    private JComponent tabEtapas() {
        final JComboBox<String> etapa = comboEtapa();
        JPanel form = formulario("Etapa (para cerrar o ver):", etapa);
        JButton programarPre = boton("Programar preseleccion", () -> programarPreseleccion());
        JButton programarFinal = boton("Programar Gran Final", () -> programarGranFinal());
        JButton cerrar = boton("Cerrar etapa", () -> cerrarEtapa(etapaSel(etapa)));
        JButton presentaciones = boton("Ver presentaciones", () -> etapaSel(etapa).mostrarPresentaciones());
        JButton resultados = boton("Ver resultados", () -> etapaSel(etapa).mostrarResultados());
        return pestana(form, programarPre, programarFinal, cerrar, presentaciones, resultados);
    }

    private void programarPreseleccion() {
        Etapa pre = concurso.getEtapa(1);
        int n = concurso.getNroInscripciones();
        if (n == 0) {
            aviso("No hay estudiantes inscritos");
            return;
        }
        if (pre.tienePresentaciones()) {
            aviso("La preseleccion ya fue programada");
            return;
        }
        String[] datos = pedirDatosEtapa("Preseleccion");
        if (datos == null) {
            return;
        }
        Presentacion[] ps = new Presentacion[n];
        for (int i = 0; i < n; i++) {
            ps[i] = pedirPresentacion(concurso.getInscripcion(i), i + 1, n);
            if (ps[i] == null) {
                System.out.println("Programacion de la preseleccion cancelada");
                return;
            }
        }
        concurso.programarPreseleccion(datos[0], datos[1], datos[2], ps);
    }

    private void programarGranFinal() {
        Etapa pre = concurso.getEtapa(1);
        Etapa fin = concurso.getEtapa(2);
        if (!pre.estaFinalizada()) {
            aviso("Primero debe cerrarse la preseleccion");
            return;
        }
        if (fin.tienePresentaciones()) {
            aviso("La Gran Final ya fue programada");
            return;
        }
        int n = pre.contarClasificadas();
        if (n == 0) {
            aviso("No hay clasificados");
            return;
        }
        String[] datos = pedirDatosEtapa("Gran Final");
        if (datos == null) {
            return;
        }
        Presentacion[] ps = new Presentacion[n];
        int k = 0;
        for (int i = 0; i < pre.getNroPresentaciones(); i++) {
            Presentacion p = pre.getPresentacion(i);
            if (p.estaClasificada()) {
                ps[k] = pedirFinalista(p, k + 1, n);
                if (ps[k] == null) {
                    System.out.println("Programacion de la Gran Final cancelada");
                    return;
                }
                k++;
            }
        }
        concurso.programarGranFinal(datos[0], datos[1], datos[2], ps);
    }

    private void cerrarEtapa(Etapa e) {
        if (e.estaFinalizada()) {
            aviso("Esa etapa ya esta cerrada");
            return;
        }
        int n = 0;
        if (e == concurso.getEtapa(1)) {
            if (e.getNroPresentaciones() == 0) {
                aviso("La preseleccion no tiene presentaciones programadas");
                return;
            }
            String r = JOptionPane.showInputDialog(this,
                    "Cuantos participantes clasifican a la Gran Final? (1 a " + e.getNroPresentaciones() + ")");
            if (r == null) {
                return;
            }
            n = entero(r, "La cantidad de clasificados");
        }
        concurso.cerrarEtapa(e, n);
    }

    private String[] pedirDatosEtapa(String nombreEtapa) {
        JTextField fecha = campo(), horario = campo(), lugar = campo();
        JPanel panel = formulario("Fecha:", fecha, "Horario:", horario, "Lugar:", lugar);
        if (!pedir("Datos de la etapa: " + nombreEtapa, panel)) {
            return null;
        }
        return new String[]{fecha.getText().trim(), horario.getText().trim(), lugar.getText().trim()};
    }

    // Pide los datos de la presentacion de un inscrito (cancion y acompanamiento)
    private Presentacion pedirPresentacion(Inscripcion ins, int k, int total) {
        JTextField orden = campo(), hora = campo(), cancion = campo(), autor = campo(),
                genero = campo(), duracion = campo(), acomp = campo(), detalle = campo();
        orden.setText(String.valueOf(k));
        final JComboBox<String> tipo = new JComboBox<String>(new String[]{"Pista musical", "Instrumento musical"});
        final JLabel lblDetalle = new JLabel("Formato (mp3, wav...):");
        tipo.addActionListener(e -> lblDetalle.setText(tipo.getSelectedIndex() == 0
                ? "Formato (mp3, wav...):" : "Tipo (cuerda, viento, percusion, teclado):"));
        JPanel panel = formulario("Participante:", new JLabel(ins.getResumen()),
                "Orden de presentacion:", orden, "Hora:", hora,
                "Cancion:", cancion, "Autor:", autor, "Genero:", genero, "Duracion (minutos):", duracion,
                "Acompanamiento:", tipo, "Nombre del acompanamiento:", acomp, lblDetalle, detalle);
        while (true) {
            if (!pedir("Presentacion " + k + " de " + total, panel)) {
                return null;
            }
            try {
                int o = entero(orden, "El orden");
                double d = decimal(duracion, "La duracion");
                requerido(cancion, "El nombre de la cancion");
                requerido(acomp, "El nombre del acompanamiento");
                Presentacion p = new Presentacion(o, hora.getText().trim());
                p.asignarParticipante(ins);
                p.cambiarCancion(cancion.getText().trim(), autor.getText().trim(), genero.getText().trim(), d);
                if (tipo.getSelectedIndex() == 0) {
                    p.asignarAcompanamiento(new PistaMusical(acomp.getText().trim(), detalle.getText().trim()));
                } else {
                    p.asignarAcompanamiento(new InstrumentoMusical(acomp.getText().trim(), detalle.getText().trim()));
                }
                return p;
            } catch (IllegalArgumentException ex) {
                aviso(ex.getMessage());
            }
        }
    }

    // Pide orden, hora y (opcionalmente) otra cancion para un finalista
    private Presentacion pedirFinalista(Presentacion origen, int k, int total) {
        final JTextField orden = campo(), hora = campo(), cancion = campo(), autor = campo(),
                genero = campo(), duracion = campo();
        orden.setText(String.valueOf(k));
        final JCheckBox cambia = new JCheckBox("Cambia de cancion para la final");
        final JTextField[] datosCancion = {cancion, autor, genero, duracion};
        for (JTextField t : datosCancion) {
            t.setEnabled(false);
        }
        cambia.addActionListener(e -> {
            for (JTextField t : datosCancion) {
                t.setEnabled(cambia.isSelected());
            }
        });
        JPanel panel = formulario("Finalista:", new JLabel(origen.getResumen()),
                "Orden en la Gran Final:", orden, "Hora:", hora, "", cambia,
                "Cancion:", cancion, "Autor:", autor, "Genero:", genero, "Duracion (minutos):", duracion);
        while (true) {
            if (!pedir("Finalista " + k + " de " + total, panel)) {
                return null;
            }
            try {
                int o = entero(orden, "El orden");
                Cancion otra = null;
                if (cambia.isSelected()) {
                    double d = decimal(duracion, "La duracion");
                    requerido(cancion, "El nombre de la cancion");
                    otra = new Cancion(cancion.getText().trim(), autor.getText().trim(),
                            genero.getText().trim(), d);
                }
                return origen.copiarParaFinal(o, hora.getText().trim(), otra);
            } catch (IllegalArgumentException ex) {
                aviso(ex.getMessage());
            }
        }
    }

    // ------------------------------------------------------------------
    // Pestana 3: Jurados y calificaciones
    // ------------------------------------------------------------------

    private JComponent tabJurados() {
        // --- registrar jurado
        final JComboBox<String> etapaJ = comboEtapa();
        final JTextField ci = campo(), nombre = campo(), paterno = campo(), materno = campo(),
                correo = campo(), telefono = campo(), especialidad = campo(), anios = campo(),
                procedencia = campo();
        JPanel formJ = formulario("Etapa:", etapaJ, "CI:", ci, "Nombre:", nombre, "Apellido paterno:", paterno,
                "Apellido materno:", materno, "Correo:", correo, "Telefono:", telefono,
                "Especialidad:", especialidad, "Anios de experiencia:", anios, "Procedencia:", procedencia);
        JButton registrar = boton("Registrar jurado", () -> {
            int vCi = entero(ci, "CI");
            int vAnios = entero(anios, "Los anios de experiencia");
            requerido(nombre, "Nombre");
            requerido(especialidad, "Especialidad");
            Jurado j = new Jurado(vCi, nombre.getText().trim(), paterno.getText().trim(),
                    materno.getText().trim(), correo.getText().trim(), telefono.getText().trim(),
                    especialidad.getText().trim(), vAnios, procedencia.getText().trim());
            if (concurso.registrarJurado(etapaSel(etapaJ), j)) {
                limpiar(ci, nombre, paterno, materno, correo, telefono, especialidad, anios, procedencia);
            }
        });

        // --- calificar
        final JComboBox<String> etapaC = comboEtapa();
        final JTextField ciJurado = campo(), ruPart = campo(), afinacion = campo(), ritmo = campo(),
                interpretacion = campo(), presencia = campo(), dominio = campo();
        JPanel formC = formulario("Etapa:", etapaC, "CI del jurado:", ciJurado, "RU del participante:", ruPart,
                "Afinacion (0 a 10):", afinacion, "Ritmo (0 a 10):", ritmo,
                "Interpretacion (0 a 10):", interpretacion, "Presencia escenica (0 a 10):", presencia,
                "Dominio (0 a 10):", dominio);
        JButton calificar = boton("Calificar", () -> {
            Etapa e = etapaSel(etapaC);
            int vCi = entero(ciJurado, "El CI del jurado");
            int vRu = entero(ruPart, "El RU del participante");
            CalificacionJurado cal = new CalificacionJurado(puntaje(afinacion, "Afinacion"),
                    puntaje(ritmo, "Ritmo"), puntaje(interpretacion, "Interpretacion"),
                    puntaje(presencia, "Presencia escenica"), puntaje(dominio, "Dominio"));
            Jurado j = e.buscarJurado(vCi);
            if (j == null) {
                aviso("Ese jurado no esta registrado en esta etapa");
                return;
            }
            if (e.calificarPresentacion(vRu, j, cal)) {
                limpiar(ruPart, afinacion, ritmo, interpretacion, presencia, dominio);
            }
        });

        JPanel dos = new JPanel(new GridLayout(1, 2, 12, 0));
        dos.add(conTitulo("Registrar jurado", formJ, registrar));
        dos.add(conTitulo("Calificar una presentacion", formC, calificar));
        JPanel p = new JPanel(new BorderLayout());
        p.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        p.add(dos, BorderLayout.NORTH);
        return p;
    }

    // ------------------------------------------------------------------
    // Pestana 4: Consultas
    // ------------------------------------------------------------------

    private JComponent tabConsultas() {
        // --- promedio por RU
        final JComboBox<String> etapaP = comboEtapa();
        final JTextField ruP = campo();
        JButton promedio = boton("Buscar promedio", () ->
                concurso.buscarPromedioPorRU(etapaSel(etapaP), entero(ruP, "El RU")));

        // --- contar jurados
        final JComboBox<String> etapaJ = comboEtapa();
        final JTextField espec = campo(), anios = campo();
        JButton contar = boton("Contar jurados", () -> {
            requerido(espec, "La especialidad");
            int n = entero(anios, "Los anios");
            int total = concurso.contarJuradosPorEspecialidad(etapaSel(etapaJ), espec.getText().trim(), n);
            System.out.println("Jurados de " + espec.getText().trim() + " con mas de " + n + " anios: " + total);
        });

        // --- modificar cancion
        final JComboBox<String> etapaM = comboEtapa();
        final JTextField ruM = campo(), cancion = campo(), autor = campo(), genero = campo(), duracion = campo();
        JButton modificar = boton("Modificar cancion", () -> {
            int vRu = entero(ruM, "El RU");
            double d = decimal(duracion, "La duracion");
            requerido(cancion, "El nombre de la cancion");
            Cancion nueva = new Cancion(cancion.getText().trim(), autor.getText().trim(),
                    genero.getText().trim(), d);
            concurso.modificarCancionPresentacion(etapaSel(etapaM), vRu, nueva);
        });

        JPanel tres = new JPanel(new GridLayout(1, 3, 12, 0));
        tres.add(conTitulo("Promedio de un participante",
                formulario("Etapa:", etapaP, "RU:", ruP), promedio));
        tres.add(conTitulo("Jurados por especialidad",
                formulario("Etapa:", etapaJ, "Especialidad:", espec, "Mas de (anios):", anios), contar));
        tres.add(conTitulo("Modificar cancion",
                formulario("Etapa:", etapaM, "RU:", ruM, "Cancion:", cancion, "Autor:", autor,
                        "Genero:", genero, "Duracion (min):", duracion), modificar));
        JPanel p = new JPanel(new BorderLayout());
        p.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        p.add(tres, BorderLayout.NORTH);
        return p;
    }

    // ------------------------------------------------------------------
    // Ayudas para armar la ventana
    // ------------------------------------------------------------------

    private JTextField campo() {
        return new JTextField(14);
    }

    private JComboBox<String> comboEtapa() {
        return new JComboBox<String>(new String[]{"Preseleccion", "Gran Final"});
    }

    private Etapa etapaSel(JComboBox<String> combo) {
        return concurso.getEtapa(combo.getSelectedIndex() + 1);
    }

    // Recibe pares: (texto o componente de la izquierda, componente de la derecha)
    private JPanel formulario(Object... partes) {
        JPanel p = new JPanel(new GridLayout(0, 2, 8, 4));
        for (int i = 0; i < partes.length; i++) {
            if (partes[i] instanceof String) {
                p.add(new JLabel((String) partes[i]));
            } else {
                p.add((Component) partes[i]);
            }
        }
        return p;
    }

    private JPanel conTitulo(String titulo, JPanel formulario, JButton boton) {
        JPanel p = new JPanel(new BorderLayout(0, 8));
        p.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createTitledBorder(titulo), BorderFactory.createEmptyBorder(4, 6, 6, 6)));
        p.add(formulario, BorderLayout.NORTH);
        JPanel sur = new JPanel(new FlowLayout(FlowLayout.LEFT));
        sur.add(boton);
        p.add(sur, BorderLayout.CENTER);
        return p;
    }

    private JPanel pestana(JPanel formulario, JButton... botones) {
        JPanel fila = new JPanel(new FlowLayout(FlowLayout.LEFT, 6, 4));
        for (JButton b : botones) {
            fila.add(b);
        }
        JPanel arriba = new JPanel(new BorderLayout(0, 8));
        arriba.add(formulario, BorderLayout.NORTH);
        arriba.add(fila, BorderLayout.CENTER);
        JPanel p = new JPanel(new BorderLayout());
        p.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        p.add(arriba, BorderLayout.NORTH);
        return p;
    }

    // Crea un boton; si la accion falla por un dato mal escrito muestra el mensaje
    private JButton boton(String texto, Runnable accion) {
        JButton b = new JButton(texto);
        b.addActionListener(e -> {
            try {
                accion.run();
            } catch (IllegalArgumentException ex) {
                aviso(ex.getMessage());
            } catch (RuntimeException ex) {
                ex.printStackTrace();
                aviso("Ocurrio un error: " + ex);
            }
        });
        return b;
    }

    private boolean pedir(String titulo, JPanel panel) {
        return JOptionPane.showConfirmDialog(this, panel, titulo,
                JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE) == JOptionPane.OK_OPTION;
    }

    private void aviso(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje);
    }

    private void limpiar(JTextField... campos) {
        for (JTextField c : campos) {
            c.setText("");
        }
    }

    private void requerido(JTextField f, String nombre) {
        if (f.getText().trim().length() == 0) {
            throw new IllegalArgumentException(nombre + " es obligatorio");
        }
    }

    private int entero(JTextField f, String nombre) {
        return entero(f.getText(), nombre);
    }

    private int entero(String texto, String nombre) {
        try {
            return Integer.parseInt(texto.trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(nombre + " debe ser un numero entero");
        }
    }

    private double decimal(JTextField f, String nombre) {
        try {
            return Double.parseDouble(f.getText().trim().replace(',', '.'));
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(nombre + " debe ser un numero");
        }
    }

    private double puntaje(JTextField f, String nombre) {
        double v = decimal(f, nombre);
        if (v < 0 || v > 10) {
            throw new IllegalArgumentException(nombre + " debe estar entre 0 y 10");
        }
        return v;
    }

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            // se usa el aspecto por defecto
        }
        SwingUtilities.invokeLater(() -> new VentanaPrincipal().setVisible(true));
    }
}
