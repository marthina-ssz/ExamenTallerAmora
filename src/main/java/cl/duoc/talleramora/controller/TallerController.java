package cl.duoc.talleramora.controller;

import cl.duoc.talleramora.model.Tacon;
import cl.duoc.talleramora.model.Zapatilla;
import cl.duoc.talleramora.model.Zapato;
import cl.duoc.talleramora.repository.TallerRepository;
import javafx.collections.FXCollections;
    import javafx.collections.ObservableList;
    import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.*;
    import javafx.scene.control.cell.PropertyValueFactory;
    import javafx.scene.layout.Pane;

    import java.time.LocalDate;
import java.util.ArrayList;

public class TallerController {
    public Label labelTalla;
    public Label labelfechaEntrada;
    public Label labelfechaSalida;
    public Label labelCodigo;
    public Label labelcmdeAltura;
    public ComboBox<String> comboBoxtipoDano;
    public Button buttonAgregar;
    public Button buttonEliminar;
    public ComboBox<String> comboBoxtipoZapato;
    public ComboBox<String> comboBoxPisada;
    public ComboBox<String> comboBoxtipoZapatilla;
    public ComboBox<String> comboBoxEstadao;
    public TableView<Zapato> tableViewZapato;
    public TableColumn<Zapato, Integer> tableColumnCodigo;
    public TableColumn<Zapato, String> tableColumnCliente;
    public TableColumn<Zapato, LocalDate> tableColumnfechaIngreso;
    public TableColumn<Zapato, String> tableColumntipoDano;
    public TableColumn<Zapato, String> tableColumnDetalle;
    public TableColumn<Zapato, String> tableColumnEstado;
    public TableColumn<Zapato, Double> tableColumnPrecio;
    public TextField textCodigo;
    public TextField textTalla;
    public TextField textAltura;
    public DatePicker datePickerfechaSalida;
    public DatePicker datePickerfechaEntrada;
    public CheckBox checkBoxesAbierto;
    public CheckBox checkBoxPlataforma;
    public Button buttonModificar;
    public Button buttonBuscar;
    public TableColumn<Zapato, String> tableColumnrutCliente;
    public TableColumn<Zapato, LocalDate> tableColumnfechaSalida;
    public Label labeldatosCliente;
    public Label labelprimerApellido;
    public Label labelRut;
    public Label labelNombre;
    public Label labelsegundoApellido;
    public Label labelTelefono;
    public TextField textFieldRut;
    public TextField textFieldnombre;
    public TextField textFieldprimerApellido;
    public TextField textFieldsegundoApellido;
    public TextField textFieldTelefono;
    public Label labelMensaje;
    public TextField textFieldBuscarZapato;
    public Label labelColor;
    public TextField textColor;
    public Button buttonListarTodo;
    public Label labeldatosZapato;


    public void cargarTabla() {
        try {
            tableColumnCodigo.setCellValueFactory(new PropertyValueFactory<>("codigo"));
            tableColumnCliente.setCellValueFactory(new PropertyValueFactory<>("cliente"));
            tableColumnfechaIngreso.setCellValueFactory(new PropertyValueFactory<>("fechaRecibido"));
            tableColumnfechaSalida.setCellValueFactory(new PropertyValueFactory<>("fechaSalida"));
            tableColumntipoDano.setCellValueFactory((new PropertyValueFactory<>("tipoDano")));
            tableColumnDetalle.setCellValueFactory(new PropertyValueFactory<>("detalle"));
            tableColumnEstado.setCellValueFactory(new PropertyValueFactory<>("estado"));
            tableColumnPrecio.setCellValueFactory(new PropertyValueFactory<>("precio"));


            ObservableList<Zapato> data = FXCollections.observableArrayList(TallerRepository.obtenerZapatos());
            tableViewZapato.setItems(data);

        } catch (Exception ex) {
            mostrarMensaje(ex.getMessage());
        }
    }

    public void mostrarMensaje(String mensaje) {
        Alert alerta = new Alert(Alert.AlertType.INFORMATION);
        alerta.setContentText(mensaje);
        alerta.show();
    }

    @FXML
    public void limpiar() {
        textCodigo.clear();
        textTalla.clear();
        textAltura.clear();
        datePickerfechaEntrada.setValue(null);
        datePickerfechaSalida.setValue(null);
        comboBoxtipoDano.setValue(null);
        comboBoxPisada.setValue(null);
        comboBoxtipoZapatilla.setValue(null);
        comboBoxtipoZapato.setValue(null);
        comboBoxEstadao.setValue(null);
        checkBoxesAbierto.setSelected(false);
        checkBoxPlataforma.setSelected(false);
    }

    @FXML
    public void initialize() {
        cargarTabla();

        tableViewZapato.setRowFactory(tv -> new TableRow<Zapato>() {
            @Override
            protected void updateItem(Zapato zapato, boolean empty) {
                super.updateItem(zapato, empty);

                if(zapato == null || empty || zapato.getEstado() == null ){
                    setStyle("");
                } else if (zapato.getEstado().equals("Recibido")) {
                    setStyle("-fx-background-color: #FFF3CD;");
                } else if (zapato.getEstado().equals("En reparación")) {
                    setStyle("-fx-background-color: #CCE5FF;");
                } else if (zapato.getEstado().equals("Listo")) {
                    setStyle("-fx-background-color: #D4EDDA;");
                } else if (zapato.getEstado().equals("Entregado")) {
                    setStyle("-fx-background-color: #E2E3E5;");
                } else{
                    setStyle("");
                }
            }
        });
        comboBoxEstadao.getItems().addAll("Recibido", "En reparación", "Listo", "Entregado");
        comboBoxtipoZapatilla.getItems().addAll("Running", "Competición", "urbana");
        comboBoxPisada.getItems().addAll("Neutra", "De estabilidad", "Drop bajo");
        comboBoxtipoDano.getItems().addAll("Roto", "Desgaste");

        comboBoxtipoZapato.getItems().addAll("Zapatilla", "Tacon");
        comboBoxtipoZapato.setOnAction(event -> {
            String tipoZapato = comboBoxtipoZapato.getValue();
            if ("Zapatilla".equals(tipoZapato)) {
                comboBoxtipoZapatilla.setDisable(false);
                comboBoxPisada.setDisable(false);

                labelcmdeAltura.setDisable(true);
                textAltura.setDisable(true);
                checkBoxPlataforma.setDisable(true);
                checkBoxesAbierto.setDisable(true);
            } else {
                comboBoxtipoZapatilla.setDisable(true);
                comboBoxPisada.setDisable(true);

                labelcmdeAltura.setDisable(false);
                textAltura.setDisable(false);
                checkBoxPlataforma.setDisable(false);
                checkBoxesAbierto.setDisable(false);
            }
        });
    }

    public void listarTodo(){
        cargarTabla();
    }

    @FXML
    public void agregarZapato() {

    }

    @FXML
    public void eliminarZapato() {
        try {
            if (textCodigo.getText().isBlank()) {
                labelMensaje.setText("Seleccione un zapato para eliminar");
                return;
            }

            int codigo = tableViewZapato.getSelectionModel().getSelectedItem().getCodigo();

            if (codigo <= 0) {
                labelMensaje.setText("Codigo no válido");
                return;

            }

            boolean resp = new TallerRepository().eliminarZapato(codigo);
            if (resp) {
                mostrarMensaje("ZAPATO ELIMINADO");
                limpiar();
                cargarTabla();
            } else {
                mostrarMensaje("ZAPATO NO ELIMINADO");
            }

        } catch (NumberFormatException e) {
            labelMensaje.setText("Codigo no válido");
        } catch (Exception exception) {
            labelMensaje.setText(exception.getMessage());
        }

    }

    @FXML
    public void buscarZapato() {
        String buscar = textFieldBuscarZapato.getText().trim();
        if (textFieldBuscarZapato.getText().isBlank()) {
            labelMensaje.setText("Ingrese un codigo o RUT para buscar");
            return;
        }

        try {
            if (buscar.contains("-")) {
                ArrayList<Zapato> lista = new TallerRepository().obtenerZapatos(buscar);
                if (lista.isEmpty()) {
                    mostrarMensaje("No se encontraron zapatos de ese RUT");
                    return;
                }
                tableViewZapato.setItems(FXCollections.observableArrayList(lista));
            } else {
                int codigo = Integer.parseInt(buscar);
                Zapato z = new TallerRepository().obtenerZapato(codigo);
                if (z == null) {
                    mostrarMensaje("El codigo no existe");
                    return;
                }

                textCodigo.setText(z.getCodigo() + "");
                textTalla.setText(z.getTalla() + "");
                textColor.setText(z.getColor());
                datePickerfechaEntrada.setValue(z.getFechaRecibido().toLocalDate());
                datePickerfechaSalida.setValue(z.getFechaSalida() != null ? z.getFechaSalida().toLocalDate() : null);
                comboBoxtipoDano.setValue(z.getTipoDano());
                comboBoxEstadao.setValue(z.getEstado());

                textFieldnombre.setText(z.getCliente().getNombre());
                textFieldprimerApellido.setText(z.getCliente().getpApellido());
                textFieldRut.setText(z.getCliente().getRutCliente());
                textFieldsegundoApellido.setText(z.getCliente().getsApellido());
                textFieldTelefono.setText(String.valueOf(z.getCliente().getTelefono()));
                if (z instanceof Tacon tacon) {
                    comboBoxtipoZapato.setValue("Tacon");
                    textAltura.setText(tacon.getCmAltura() + "");
                    checkBoxesAbierto.setSelected(tacon.isAbierto());
                    checkBoxPlataforma.setSelected(tacon.isPlataforma());
                } else if (z instanceof Zapatilla zapatilla) {
                    comboBoxtipoZapato.setValue("Zapatilla");
                    comboBoxtipoZapatilla.setValue(zapatilla.getTipoZapatilla());
                    comboBoxPisada.setValue(zapatilla.getTipoPisada());

                }
            }
        } catch (Exception exception) {
            mostrarMensaje(exception.getMessage());
        }
    }

    @FXML
    public void modificarZapato() {
        try {
            if (textCodigo.getText().isBlank() || textTalla.getText() == null || textColor.getText().isBlank()) {
                labelMensaje.setText("Complete los campos");
                return;
            }
            int Codigo = Integer.parseInt(textCodigo.getText());
            String
        }


    }
}