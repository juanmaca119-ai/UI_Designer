package modelo;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;


public class ModeloArchivo {

    private File archivoActual;
    private String ultimoTextoGuardado;

    public ModeloArchivo() {
        this.archivoActual = null;
        this.ultimoTextoGuardado = "";
    }

    public void nuevoDocumento() {
        this.archivoActual = null;
        this.ultimoTextoGuardado = "";
    }

    public String abrirArchivo(File fichero) throws IOException {
        String contenido = Files.readString(fichero.toPath());
        this.archivoActual = fichero;
        this.ultimoTextoGuardado = contenido;
        return contenido;
    }

    public void guardarArchivo(File fichero, String contenido) throws IOException {
        Files.writeString(fichero.toPath(), contenido);
        this.archivoActual = fichero;
        this.ultimoTextoGuardado = contenido;
    }

    public boolean tieneCambiosSinGuardar(String textoActualEditor) {
        return !textoActualEditor.equals(this.ultimoTextoGuardado);
    }

    public File getArchivoActual() {
        return archivoActual;
    }
}