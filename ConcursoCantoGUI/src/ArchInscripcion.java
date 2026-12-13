import java.io.*;
import java.util.Scanner;

public class ArchInscripcion {
    private String nomArch;

    public ArchInscripcion(String n) {
        nomArch = n;
    }
    public void crear() {
        File archivoFisico = new File(nomArch);
        try {
            if (!archivoFisico.exists()) {
                ObjectOutputStream archi = new ObjectOutputStream(new FileOutputStream(nomArch));
                archi.close();
                System.out.println("Archivo creado");
            } else {
                Scanner sc = new Scanner(System.in);
                System.out.println("El archivo ya existe..!! ");
                System.out.println("Desea borrar sus datos??? s/n");
                String resp = sc.next();
                if (resp.equals("s")) {
                    ObjectOutputStream archi = new ObjectOutputStream(new FileOutputStream(nomArch));
                    archi.close();
                }
            }
        } catch (IOException e) {
            System.out.println("Error al crear...." + e.getMessage());
        }
    }
    public void adicionar(Inscripcion x) {
        ObjectOutputStream archi = null;
        try {
            if (!new File(nomArch).exists()) {
                crear();
            }
            archi = new AddObjectOutputStream(new FileOutputStream(nomArch, true));
            archi.writeObject(x);
        } catch (Exception e) {
            System.out.println("error de archivo");
        } finally {
            try {
                if (archi != null) {
                    archi.close();
                }
            } catch (IOException e) {
            }
        }
    }
    public void listado() {
        ObjectInputStream archi = null;
        if (!new File(nomArch).exists()) {
            System.out.println("No existe el archivo");
            return;
        }
        try {
            archi = new ObjectInputStream(new FileInputStream(nomArch));
            while (true) {
                Inscripcion x = (Inscripcion) archi.readObject();
                x.mostrar();
                System.out.println();
            }
        } catch (EOFException e) {
            System.out.println("Fin listado!!!");
        } catch (Exception e) {
            System.out.println("Error al leer el archivo");
        } finally {
            try {
                if (archi != null) {
                    archi.close();
                }
            } catch (IOException e) {
            }
        }
    }
    // Lee el archivo y llena el arreglo v. Devuelve cuantas inscripciones leyo.
    public int cargar(Inscripcion[] v) {
        ObjectInputStream archi = null;
        int n = 0;
        if (!new File(nomArch).exists()) {
            return 0;
        }
        try {
            archi = new ObjectInputStream(new FileInputStream(nomArch));
            while (n < v.length) {
                v[n] = (Inscripcion) archi.readObject();
                n++;
            }
        } catch (EOFException e) {
            // fin normal del archivo
        } catch (Exception e) {
            System.out.println("Error al leer el archivo");
        } finally {
            try {
                if (archi != null) {
                    archi.close();
                }
            } catch (IOException e) {
            }
        }
        return n;
    }
    // Elimina del archivo la inscripcion con RU = ru (usa un archivo temporal)
    public void eliminar(int ru) {
        ObjectInputStream archi = null;
        ObjectOutputStream temporal = null;
        if (!new File(nomArch).exists()) {
            return;
        }
        try {
            archi = new ObjectInputStream(new FileInputStream(nomArch));
            temporal = new ObjectOutputStream(new FileOutputStream("temporal.dat"));
            while (true) {
                Inscripcion zx = (Inscripcion) archi.readObject();
                if (zx.getRu() != ru) {
                    temporal.writeObject(zx);
                }
            }
        } catch (EOFException e) {
            // fin normal del archivo
        } catch (Exception e) {
            System.out.println("Error al eliminar del archivo");
        } finally {
            try {
                if (temporal != null) {
                    temporal.close();
                }
                if (archi != null) {
                    archi.close();
                }
            } catch (IOException e) {
            }
            File f1 = new File(nomArch);
            File f2 = new File("temporal.dat");
            f1.delete();
            f2.renameTo(f1);
        }
    }
}
