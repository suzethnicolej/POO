import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ConcursoCanto concurso = new ConcursoCanto();
        concurso.leer();
        concurso.cargarInscripciones();
        int opcion;
        do {
            System.out.println();
            System.out.println("MENU");
            System.out.println("1. Inscribir estudiante");
            System.out.println("2. Mostrar concurso e inscritos");
            System.out.println("3. Programar preseleccion");
            System.out.println("4. Registrar jurado en una etapa");
            System.out.println("5. Calificar una presentacion");
            System.out.println("6. Cerrar etapa");
            System.out.println("7. Programar Gran Final");
            System.out.println("8. Mostrar presentaciones de una etapa");
            System.out.println("9. Mostrar resultados de una etapa");
            System.out.println("10. Autocrear y mostrar");
            System.out.println("11. Listar inscritos por carrera");
            System.out.println("12. Buscar promedio de un participante por RU");
            System.out.println("13. Contar jurados por especialidad y experiencia");
            System.out.println("14. Eliminar inscripcion por RU");
            System.out.println("15. Modificar cancion de una presentacion");
            System.out.println("16. Listar inscripciones guardadas en el archivo");
            System.out.println("0. Salir");
            System.out.print("Elige la opcion: ");
            opcion = sc.nextInt();
            sc.nextLine();
            System.out.println();
            if (opcion == 1) {
                concurso.inscribirEstudiante();
            } else if (opcion == 2) {
                concurso.mostrar();
            } else if (opcion == 3) {
                concurso.programarPreseleccion();
            } else if (opcion == 4) {
                Etapa etapa = concurso.elegirEtapa();
                Jurado jurado = new Jurado();
                jurado.leer();
                concurso.registrarJurado(etapa, jurado);
            } else if (opcion == 5) {
                Etapa etapa = concurso.elegirEtapa();
                System.out.print("CI del jurado que califica: ");
                int ci = sc.nextInt();
                sc.nextLine();
                Jurado jurado = etapa.buscarJurado(ci);
                if (jurado == null) {
                    System.out.println("Ese jurado no esta registrado en esta etapa");
                } else {
                    System.out.print("RU del participante a calificar: ");
                    int ru = sc.nextInt();
                    sc.nextLine();
                    etapa.calificarPresentacion(ru, jurado);
                }
            } else if (opcion == 6) {
                System.out.print("Etapa a cerrar (1 = Preseleccion, 2 = Gran Final): ");
                int numero = sc.nextInt();
                sc.nextLine();
                concurso.cerrarEtapa(numero);
            } else if (opcion == 7) {
                concurso.programarGranFinal();
            } else if (opcion == 8) {
                concurso.elegirEtapa().mostrarPresentaciones();
            } else if (opcion == 9) {
                concurso.elegirEtapa().mostrarResultados();
            } else if (opcion == 10) {
                Persona[] personas = new Persona[5];
                personas[0] = new Estudiante(1234, "Dana", "Valdez", "Cuentas", "dana@gmail.com", "72545462", 1001, "Ciencias Puras", "Informatica");
                personas[1] = new Jurado(5678, "Luis", "Perez", "Rojas", "luis@gmail.com", "79856233", "Canto", 12, "Conservatorio Nacional");
                personas[2] = new Estudiante(9876, "Brisa", "Chura", "Vazques", "bri@gmail.com", "70001155", 1002, "Derecho y Ciencias Politicas", "Derecho");
                personas[3] = new Estudiante(7654, "Daniel", "Franco", "Torrez", "daniFra@gmail.com", "65812535", 1003, "Ingenieria", "Civil");
                personas[4] = new Estudiante(4321, "Melisa", "Soliz", "Fuentes", "meliii@gmail.com", "65481233", 1004, "Agronomia", "Ing. Agroindustrial");
                for (int i = 0; i < 5; i++) {
                    personas[i].mostrarDatos();
                    System.out.println();
                }
                Acompanamiento[] acompanamientos = new Acompanamiento[4];
                acompanamientos[0] = new PistaMusical("Pista karaoke", "mp3");
                acompanamientos[1] = new InstrumentoMusical("Guitarra", "cuerda");
                acompanamientos[2] = new PistaMusical("Base de bateria", "wav");
                acompanamientos[3] = new InstrumentoMusical("Piano", "cuerda");
                for (int i = 0; i < 4; i++) {
                    acompanamientos[i].describir();
                    System.out.println();
                }
            } else if (opcion == 11) {
                System.out.print("Carrera: ");
                concurso.listarInscritosPorCarrera(sc.nextLine());
            } else if (opcion == 12) {
                Etapa etapa = concurso.elegirEtapa();
                System.out.print("RU del participante: ");
                int ru = sc.nextInt();
                sc.nextLine();
                concurso.buscarPromedioPorRU(etapa, ru);
            } else if (opcion == 13) {
                Etapa etapa = concurso.elegirEtapa();
                System.out.print("Especialidad: ");
                String esp = sc.nextLine();
                System.out.print("Anios de experiencia (mas de): ");
                int anios = sc.nextInt();
                sc.nextLine();
                int total = concurso.contarJuradosPorEspecialidad(etapa, esp, anios);
                System.out.println("Jurados de " + esp + " con mas de " + anios + " anios: " + total);
            } else if (opcion == 14) {
                System.out.print("RU del inscrito a eliminar: ");
                int ru = sc.nextInt();
                sc.nextLine();
                concurso.eliminarInscripcionPorRU(ru);
            } else if (opcion == 15) {
                Etapa etapa = concurso.elegirEtapa();
                System.out.print("RU del participante: ");
                int ru = sc.nextInt();
                sc.nextLine();
                Cancion nueva = new Cancion();
                nueva.leer();
                concurso.modificarCancionPresentacion(etapa, ru, nueva);
            } else if (opcion == 16) {
                concurso.listarArchivo();
            } else if (opcion != 0) {
                System.out.println("Opcion invalida");
            }
        } while (opcion != 0);
        System.out.println("Fin del programa");
    }
}
