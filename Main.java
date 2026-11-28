// 1. Interfaz del Producto
interface Almacenamiento {
    void guardar(String nombreArchivo);
    void recuperar(String idArchivo);
}

// 2. Productos Concretos
class AlmacenamientoLocal implements Almacenamiento {
    @Override
    public void guardar(String nombreArchivo) {
        System.out.println("[ALMACENAMIENTO LOCAL] Guardando '" + nombreArchivo + "' en C:/archivos/...");
    }

    @Override
    public void recuperar(String idArchivo) {
        System.out.println("[ALMACENAMIENTO LOCAL] Recuperando archivo con ID: " + idArchivo + " desde el disco local.");
    }
}

class AlmacenamientoNube implements Almacenamiento {
    @Override
    public void guardar(String nombreArchivo) {
        System.out.println("[ALMACENAMIENTO NUBE] Subiendo '" + nombreArchivo + "' al servidor remoto (AWS S3)...");
    }

    @Override
    public void recuperar(String idArchivo) {
        System.out.println("[ALMACENAMIENTO NUBE] Descargando archivo con ID: " + idArchivo + " desde la nube.");
    }
}

// 3. Creador Abstracto (Factory Method)
abstract class CreadorAlmacenamiento {
    // Método Fábrica Abstracto
    public abstract Almacenamiento crearAlmacenamiento();

    // Lógica de negocio que procesa archivos sin importar la tecnología
    public void procesarArchivo(String nombreArchivo, String idArchivo) {
        System.out.println("[GESTOR] Iniciando procesamiento de archivo...");
        Almacenamiento servicio = crearAlmacenamiento();
        servicio.guardar(nombreArchivo);
        servicio.recuperar(idArchivo);
        System.out.println("[GESTOR] Operación finalizada con éxito.\n");
    }
}

// 4. Creadores Concretos
class CreadorAlmacenamientoLocal extends CreadorAlmacenamiento {
    @Override
    public Almacenamiento crearAlmacenamiento() {
        return new AlmacenamientoLocal();
    }
}

class CreadorAlmacenamientoNube extends CreadorAlmacenamiento {
    @Override
    public Almacenamiento crearAlmacenamiento() {
        return new AlmacenamientoNube();
    }
}

// 5. Clase Principal Ejecutable
public class Main {
    public static void main(String[] args) {
        System.out.println("==================================================");
        System.out.println(" GESTOR DE ALMACENAMIENTO MULTIMEDIA - FACTORY ");
        System.out.println("==================================================\n");

        // Selección de fábrica según la preferencia de almacenamiento
        CreadorAlmacenamiento creadorLocal = new CreadorAlmacenamientoLocal();
        CreadorAlmacenamiento creadorNube = new CreadorAlmacenamientoNube();

        System.out.println("--- Caso 1: Almacenamiento Local ---");
        creadorLocal.procesarArchivo("video_presentacion.mp4", "LOC-001");

        System.out.println("--- Caso 2: Almacenamiento en la Nube ---");
        creadorNube.procesarArchivo("foto_perfil.png", "NUB-999");
    }
}