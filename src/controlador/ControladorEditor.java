package controlador;

import modelo.ModeloArchivo;
import vista.Ejercicio1_2;

import javax.swing.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.awt.print.PrinterException;
import java.io.File;
import java.io.IOException;


public class ControladorEditor {

    private final ModeloArchivo modelo;
    private final Ejercicio1_2 vista;

    public ControladorEditor(ModeloArchivo modelo, Ejercicio1_2 vista) {
        this.modelo = modelo;
        this.vista = vista;
        registrarEventos();
    }

    private void registrarEventos() {

        vista.configurarCierreVentana(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                gestionarSalida();
            }
        });

        vista.getItemNuevo().addActionListener(e -> {
            if (modelo.tieneCambiosSinGuardar(vista.obtenerTextoEditor())) {
                int opcion = vista.pedirConfirmacionGuardarYSalir(
                        "Hay cambios sin guardar. ¿Deseas guardarlos antes de crear un documento nuevo?",
                        "Guardar cambios"
                );
                if (opcion == JOptionPane.YES_OPTION) {
                    if (!ejecutarGuardar()) {
                        return;
                    }
                } else if (opcion != JOptionPane.NO_OPTION) {
                    return;
                }
            }
            modelo.nuevoDocumento();
            vista.establecerTextoEditor("");
            vista.actualizarTextoEstado("Nuevo documento en blanco");
        });

        vista.getItemAbrir().addActionListener(e -> {
            JFileChooser selector = new JFileChooser();
            int opcion = selector.showOpenDialog(vista);

            if (opcion == JFileChooser.APPROVE_OPTION) {
                File fichero = selector.getSelectedFile();
                try {
                    String contenido = modelo.abrirArchivo(fichero);
                    vista.establecerTextoEditor(contenido);
                    vista.actualizarTextoEstado("Archivo abierto: " + fichero.getName());
                } catch (IOException ex) {
                    vista.mostrarMensaje(
                            "No se pudo abrir el archivo: " + ex.getMessage(),
                            "Error de lectura",
                            JOptionPane.ERROR_MESSAGE
                    );
                }
            }
        });

        vista.getItemGuardar().addActionListener(e -> ejecutarGuardar());

        vista.getItemGuardarComo().addActionListener(e -> ejecutarGuardarComo());

        vista.getItemImprimir().addActionListener(e -> {
            try {
                boolean impreso = vista.imprimirDocumento();
                if (impreso) {
                    vista.actualizarTextoEstado("Documento enviado a la impresora");
                } else {
                    vista.actualizarTextoEstado("Impresión cancelada por el usuario");
                }
            } catch (PrinterException ex) {
                vista.mostrarMensaje(
                        "Error al intentar imprimir: " + ex.getMessage(),
                        "Error de impresión",
                        JOptionPane.ERROR_MESSAGE
                );
            }
        });

        vista.getItemSalir().addActionListener(e -> gestionarSalida());

        vista.getItemCopiar().addActionListener(e -> {
            vista.copiarTexto();
            vista.actualizarTextoEstado("Texto copiado al portapapeles");
        });

        vista.getItemCortar().addActionListener(e -> {
            vista.cortarTexto();
            vista.actualizarTextoEstado("Texto cortado al portapapeles");
        });

        vista.getItemPegar().addActionListener(e -> {
            vista.pegarTexto();
            vista.actualizarTextoEstado("Texto pegado desde el portapapeles");
        });

        vista.getItemSeleccionarTodo().addActionListener(e -> {
            vista.seleccionarTodoTexto();
            vista.actualizarTextoEstado("Todo el texto seleccionado");
        });

        vista.getItemFuncionalidad().addActionListener(e -> {
            String explicacion = "Esta aplicación es un editor de texto plano.\n\n"
                    + "• Archivo: permite crear, abrir, guardar e imprimir documentos.\n"
                    + "• Edición: permite copiar, cortar, pegar y seleccionar todo el texto.\n"
                    + "• Ayuda: muestra información sobre el uso y la autoría del programa.";

            vista.mostrarMensaje(
                    explicacion,
                    "Funcionalidad de la aplicación",
                    JOptionPane.INFORMATION_MESSAGE
            );
        });

        vista.getItemAcercaDe().addActionListener(e -> {
            vista.mostrarMensaje(
                    "Editor de Textos MVC v1.0\nPráctica de Desarrollo de Interfaces",
                    "Acerca de",
                    JOptionPane.INFORMATION_MESSAGE
            );
        });
    }


    private void gestionarSalida() {
        String textoActual = vista.obtenerTextoEditor();

        if (modelo.tieneCambiosSinGuardar(textoActual)) {
            int respuesta = vista.pedirConfirmacionGuardarYSalir(
                    "El documento tiene cambios sin guardar.\n¿Deseas guardar los cambios antes de salir?",
                    "Guardar cambios antes de salir"
            );

            if (respuesta == JOptionPane.YES_OPTION) {
                if (ejecutarGuardar()) {
                    System.exit(0);
                }
            } else if (respuesta == JOptionPane.NO_OPTION) {
                System.exit(0);
            }

        } else {
            int respuesta = vista.pedirConfirmacion(
                    "¿Seguro que deseas salir de la aplicación?",
                    "Confirmar salida"
            );

            if (respuesta == JOptionPane.YES_OPTION) {
                System.exit(0);
            }
        }
    }


    private boolean ejecutarGuardar() {
        if (modelo.getArchivoActual() != null) {
            try {
                modelo.guardarArchivo(modelo.getArchivoActual(), vista.obtenerTextoEditor());
                vista.actualizarTextoEstado("Cambios guardados en: " + modelo.getArchivoActual().getName());
                return true;
            } catch (IOException ex) {
                vista.mostrarMensaje(
                        "Error al guardar el archivo: " + ex.getMessage(),
                        "Error de guardado",
                        JOptionPane.ERROR_MESSAGE
                );
                return false;
            }
        } else {
            return ejecutarGuardarComo();
        }
    }

    private boolean ejecutarGuardarComo() {
        JFileChooser selector = new JFileChooser();
        int opcion = selector.showSaveDialog(vista);

        if (opcion == JFileChooser.APPROVE_OPTION) {
            File fichero = selector.getSelectedFile();
            try {
                modelo.guardarArchivo(fichero, vista.obtenerTextoEditor());
                vista.actualizarTextoEstado("Archivo guardado como: " + fichero.getName());
                return true;
            } catch (IOException ex) {
                vista.mostrarMensaje(
                        "No se pudo guardar el archivo: " + ex.getMessage(),
                        "Error de guardado",
                        JOptionPane.ERROR_MESSAGE
                );
                return false;
            }
        }
        return false;
    }
}