package vista;

import javax.swing.*;
import java.awt.event.WindowListener;
import java.awt.print.PrinterException;

public class Ejercicio1_2 extends JFrame {

    private JPanel panelPrincipal;
    private JTextArea areaTexto;
    private JLabel etiquetaEstado;
    private JMenuItem itemNuevo;
    private JMenuItem itemAbrir;
    private JMenuItem itemGuardar;
    private JMenuItem itemGuardarComo;
    private JMenuItem itemImprimir;
    private JMenuItem itemSalir;
    private JMenuItem itemCopiar;
    private JMenuItem itemCortar;
    private JMenuItem itemPegar;
    private JMenuItem itemSeleccionarTodo;
    private JMenuItem itemFuncionalidad;
    private JMenuItem itemAcercaDe;

    public Ejercicio1_2() {
        setContentPane(panelPrincipal);

        setTitle("Editor de Textos - MVC");
        setSize(550, 380);
        setLocationRelativeTo(null);

        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);

        inicializarMenu();
    }

    private void inicializarMenu() {
        JMenuBar barraMenu = new JMenuBar();

        //Menú Archivo
        JMenu menuArchivo = new JMenu("Archivo");
        itemNuevo = new JMenuItem("Crear nuevo documento");
        itemAbrir = new JMenuItem("Abrir uno existente...");
        itemGuardar = new JMenuItem("Guardar");
        itemGuardarComo = new JMenuItem("Guardar como...");
        itemImprimir = new JMenuItem("Imprimir...");
        itemSalir = new JMenuItem("Salir");

        menuArchivo.add(itemNuevo);
        menuArchivo.add(itemAbrir);
        menuArchivo.addSeparator();
        menuArchivo.add(itemGuardar);
        menuArchivo.add(itemGuardarComo);
        menuArchivo.addSeparator();
        menuArchivo.add(itemImprimir);
        menuArchivo.addSeparator();
        menuArchivo.add(itemSalir);


        JMenu menuEdicion = new JMenu("Edición");
        itemCopiar = new JMenuItem("Copiar");
        itemCortar = new JMenuItem("Cortar");
        itemPegar = new JMenuItem("Pegar");
        itemSeleccionarTodo = new JMenuItem("Seleccionar todo");

        menuEdicion.add(itemCopiar);
        menuEdicion.add(itemCortar);
        menuEdicion.add(itemPegar);
        menuEdicion.addSeparator();
        menuEdicion.add(itemSeleccionarTodo);

        JMenu menuAyuda = new JMenu("Ayuda");
        itemFuncionalidad = new JMenuItem("Funcionalidad de la aplicación");
        itemAcercaDe = new JMenuItem("Acerca de");

        menuAyuda.add(itemFuncionalidad);
        menuAyuda.add(itemAcercaDe);

        barraMenu.add(menuArchivo);
        barraMenu.add(menuEdicion);
        barraMenu.add(menuAyuda);
        setJMenuBar(barraMenu);
    }
    public void configurarCierreVentana(WindowListener listener) {
        this.addWindowListener(listener);
    }


    public String obtenerTextoEditor() {
        return areaTexto.getText();
    }

    public void establecerTextoEditor(String texto) {
        areaTexto.setText(texto);
        areaTexto.setCaretPosition(0);
    }

    public void actualizarTextoEstado(String nuevoTexto) {
        etiquetaEstado.setText(nuevoTexto);
    }


    public void copiarTexto() {
        areaTexto.copy();
    }

    public void cortarTexto() {
        areaTexto.cut();
    }

    public void pegarTexto() {
        areaTexto.paste();
    }

    public void seleccionarTodoTexto() {
        areaTexto.requestFocusInWindow();
        areaTexto.selectAll();
    }

    public boolean imprimirDocumento() throws PrinterException {
        return areaTexto.print();
    }


    public void mostrarMensaje(String mensaje, String titulo, int tipoMensaje) {
        JOptionPane.showMessageDialog(this, mensaje, titulo, tipoMensaje);
    }

    public int pedirConfirmacion(String mensaje, String titulo) {
        return JOptionPane.showConfirmDialog(this, mensaje, titulo, JOptionPane.YES_NO_OPTION);
    }

    public int pedirConfirmacionGuardarYSalir(String mensaje, String titulo) {
        return JOptionPane.showConfirmDialog(
                this,
                mensaje,
                titulo,
                JOptionPane.YES_NO_CANCEL_OPTION,
                JOptionPane.WARNING_MESSAGE
        );
    }

    public JMenuItem getItemNuevo() { return itemNuevo; }
    public JMenuItem getItemAbrir() { return itemAbrir; }
    public JMenuItem getItemGuardar() { return itemGuardar; }
    public JMenuItem getItemGuardarComo() { return itemGuardarComo; }
    public JMenuItem getItemImprimir() { return itemImprimir; }
    public JMenuItem getItemSalir() { return itemSalir; }

    public JMenuItem getItemCopiar() { return itemCopiar; }
    public JMenuItem getItemCortar() { return itemCortar; }
    public JMenuItem getItemPegar() { return itemPegar; }
    public JMenuItem getItemSeleccionarTodo() { return itemSeleccionarTodo; }

    public JMenuItem getItemFuncionalidad() { return itemFuncionalidad; }
    public JMenuItem getItemAcercaDe() { return itemAcercaDe; }
}