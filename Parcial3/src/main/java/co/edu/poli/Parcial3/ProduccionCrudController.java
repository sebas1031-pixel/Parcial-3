package co.edu.poli.Parcial3;

import javafx.beans.property.*;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;

import java.io.IOException;

public class ProduccionCrudController {

    private final GestorProducciones gestor = new GestorProducciones(50);

    @FXML private TextField txtCodigo;
    @FXML private TextField txtTitulo;
    @FXML private TextField txtFechaEstreno;
    @FXML private TextField txtDuracion;
    @FXML private TextField txtGenero;
    @FXML private TextField txtTemporadas;
    @FXML private TextField txtCodigoOp;

    @FXML private Label lblEstado;

    @FXML private TableView<Row> tabla;
    @FXML private TableColumn<Row, String>  colCodigo;
    @FXML private TableColumn<Row, String>  colTipo;
    @FXML private TableColumn<Row, String>  colTitulo;
    @FXML private TableColumn<Row, String>  colFecha;
    @FXML private TableColumn<Row, Number>  colDuracion;
    @FXML private TableColumn<Row, String>  colExtra;

    private final ObservableList<Row> datos = FXCollections.observableArrayList();

    @FXML
    private void initialize() {
        colCodigo.setCellValueFactory(c -> c.getValue().codigoProperty());
        colTipo.setCellValueFactory(c -> c.getValue().tipoProperty());
        colTitulo.setCellValueFactory(c -> c.getValue().tituloProperty());
        colFecha.setCellValueFactory(c -> c.getValue().fechaProperty());
        colDuracion.setCellValueFactory(c -> c.getValue().duracionProperty());
        colExtra.setCellValueFactory(c -> c.getValue().extraProperty());

        tabla.setItems(datos);
        recargarTabla();
        // Sin mensaje "Listo."
    }

    @FXML
    private void crearPelicula() {
        try {
            String codigo = txtCodigo.getText().trim();
            String titulo = txtTitulo.getText().trim();
            String fecha  = txtFechaEstreno.getText().trim();
            String genero = txtGenero.getText().trim();
            int duracion  = Integer.parseInt(txtDuracion.getText().trim());

            if (codigo.isEmpty() || titulo.isEmpty() || fecha.isEmpty() || genero.isEmpty()) {
                mostrarEstado("Complete código, título, fecha y género.");
                return;
            }

            boolean ok = gestor.crearPelicula(codigo, titulo, fecha, duracion, genero);
            if (ok) {
                mostrarEstado("Película creada.");
                recargarTabla();
                limpiarFormulario();
            } else {
                mostrarEstado("No hay espacio para más producciones.");
            }
        } catch (NumberFormatException ex) {
            mostrarEstado("Duración debe ser entero.");
        }
    }

    @FXML
    private void crearSerie() {
        try {
            String codigo = txtCodigo.getText().trim();
            String titulo = txtTitulo.getText().trim();
            String fecha  = txtFechaEstreno.getText().trim();
            int duracion  = Integer.parseInt(txtDuracion.getText().trim());
            int temporadas= Integer.parseInt(txtTemporadas.getText().trim());

            if (codigo.isEmpty() || titulo.isEmpty() || fecha.isEmpty()) {
                mostrarEstado("Complete código, título y fecha.");
                return;
            }

            boolean ok = gestor.crearSerie(codigo, titulo, fecha, duracion, temporadas);
            if (ok) {
                mostrarEstado("Serie creada.");
                recargarTabla();
                limpiarFormulario();
            } else {
                mostrarEstado("No hay espacio para más producciones.");
            }
        } catch (NumberFormatException ex) {
            mostrarEstado("Duración y temporadas deben ser enteros.");
        }
    }

    @FXML
    private void listarTodas() {
        recargarTabla();
        mostrarEstado("Listado actualizado.");
    }

    @FXML
    private void listarPeliculaEspecifica() {
        String codigo = txtCodigoOp.getText().trim();
        if (codigo.isEmpty()) {
            mostrarEstado("Ingrese código en 'Código operación'.");
            return;
        }
        Produccion p = gestor.buscarPorCodigo(codigo);
        if (p == null || !(p instanceof Pelicula)) {
            mostrarEstado("No se encontró una película con ese código.");
            return;
        }
        datos.clear();
        datos.add(Row.from(p));
        mostrarEstado("Mostrando película con código " + codigo + ".");
    }

    @FXML
    private void modificarSerie() {
        try {
            String codigo = txtCodigoOp.getText().trim();
            if (codigo.isEmpty()) {
                mostrarEstado("Ingrese código de la serie a modificar.");
                return;
            }
            String nuevoTitulo = txtTitulo.getText().trim();
            int nuevaDuracion  = Integer.parseInt(txtDuracion.getText().trim());
            int nuevasTemp     = Integer.parseInt(txtTemporadas.getText().trim());

            boolean ok = gestor.modificarSerie(codigo, nuevoTitulo, nuevaDuracion, nuevasTemp);
            if (ok) {
                mostrarEstado("Serie modificada.");
                recargarTabla();
            } else {
                mostrarEstado("No se encontró una serie con ese código.");
            }
        } catch (NumberFormatException ex) {
            mostrarEstado("Duración y temporadas deben ser enteros.");
        }
    }

    @FXML
    private void eliminarPelicula() {
        String codigo = txtCodigoOp.getText().trim();
        if (codigo.isEmpty()) {
            mostrarEstado("Ingrese código de la película a eliminar.");
            return;
        }
        boolean ok = gestor.eliminarPelicula(codigo);
        if (ok) {
            mostrarEstado("Película eliminada.");
            recargarTabla();
        } else {
            mostrarEstado("No se encontró una película con ese código.");
        }
    }

    @FXML
    private void guardar() {
        boolean ok = gestor.guardarEnArchivo();
        if (ok) {
            mostrarEstado("Datos guardados en producciones.dat");
        } else {
            mostrarEstado("Error al guardar archivo.");
        }
    }

    @FXML
    private void cargar() {
        boolean ok = gestor.leerDesdeArchivo();
        if (ok) {
            mostrarEstado("Datos cargados desde producciones.dat");
            recargarTabla();
        } else {
            mostrarEstado("Error al leer archivo.");
        }
    }

    @FXML
    private void backToMenu() throws IOException {
        App.setRoot("primary");
    }

    @FXML
    private void limpiarFormulario() {
        txtCodigo.clear();
        txtTitulo.clear();
        txtFechaEstreno.clear();
        txtDuracion.clear();
        txtGenero.clear();
        txtTemporadas.clear();
    }

    private void mostrarEstado(String msg) {
        lblEstado.setText(msg);
    }

    private void recargarTabla() {
        datos.clear();
        Produccion[] arr = gestor.getProducciones();
        int n = gestor.getContador();
        for (int i = 0; i < n; i++) {
            if (arr[i] != null) {
                datos.add(Row.from(arr[i]));
            }
        }
    }

    public static class Row {
        private final StringProperty codigo   = new SimpleStringProperty();
        private final StringProperty tipo     = new SimpleStringProperty();
        private final StringProperty titulo   = new SimpleStringProperty();
        private final StringProperty fecha    = new SimpleStringProperty();
        private final IntegerProperty duracion= new SimpleIntegerProperty();
        private final StringProperty extra    = new SimpleStringProperty();

        public static Row from(Produccion p) {
            Row r = new Row();
            r.codigo.set(p.getCodigo());
            r.titulo.set(p.getTitulo());
            r.fecha.set(p.getFechaEstreno());
            r.duracion.set(p.getDuracionMinutos());

            if (p instanceof Pelicula) {
                Pelicula pe = (Pelicula) p;
                r.tipo.set("Película");
                r.extra.set("Género: " + pe.getGenero());
            } else if (p instanceof Serie) {
                Serie s = (Serie) p;
                r.tipo.set("Serie");
                r.extra.set("Temporadas: " + s.getNumeroTemporadas());
            } else {
                r.tipo.set("Producción");
                r.extra.set("");
            }
            return r;
        }

        public StringProperty codigoProperty()   { return codigo; }
        public StringProperty tipoProperty()     { return tipo; }
        public StringProperty tituloProperty()   { return titulo; }
        public StringProperty fechaProperty()    { return fecha; }
        public IntegerProperty duracionProperty(){ return duracion; }
        public StringProperty extraProperty()    { return extra; }
    }
}
