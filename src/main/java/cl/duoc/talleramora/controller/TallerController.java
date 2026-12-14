package cl.duoc.talleramora.controller;

import cl.duoc.talleramora.model.Cliente;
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
    public ComboBox<String> comboBoxEstado;
    public TableView<Zapato> tableViewZapato;
    public TableColumn<Zapato, Integer> tableColumnCodigo;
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
    public Label labelEstado;
    public Label labelTipoDano;
    public Label labelTipoZapatilla;
    public Label labelTipoPisada;
    public Label labelTipoZapato;


    public void cargarTabla() {
        try {
            tableColumnCodigo.setCellValueFactory(new PropertyValueFactory<>("codigo"));
            tableColumnrutCliente.setCellValueFactory(new PropertyValueFactory<>("rutCliente"));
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
        textFieldRut.clear();
        textFieldnombre.clear();
        textFieldprimerApellido.clear();
        textFieldsegundoApellido.clear();
        textFieldTelefono.clear();
        textCodigo.clear();
        textTalla.clear();
        textColor.clear();
        textAltura.clear();
        datePickerfechaEntrada.setValue(null);
        datePickerfechaSalida.setValue(null);
        comboBoxtipoDano.setValue(null);
        comboBoxPisada.setValue(null);
        comboBoxtipoZapatilla.setValue(null);
        comboBoxtipoZapato.setValue(null);
        comboBoxEstado.setValue(null);
        checkBoxesAbierto.setSelected(false);
        checkBoxPlataforma.setSelected(false);
        labelMensaje.setText("-");
    }

    @FXML
    public void initialize() {

        tableColumnEstado.setCellFactory(col -> new TableCell<Zapato, String>() {
            @Override
            protected void updateItem(String estado, boolean empty) {
                super.updateItem(estado, empty);
                if (empty || estado == null) {
                    setText(null);
                    setStyle("");
                } else {
                    setText(estado);
                    switch (estado) {
                        case "Recibido":
                            setStyle("-fx-background-color: #FFF3CD; -fx-text-fill: black;");
                            break;
                        case "En reparación":
                            setStyle("-fx-background-color: #CCE5FF; -fx-text-fill: black;");
                            break;
                        case "Listo":
                            setStyle("-fx-background-color: #D4EDDA; -fx-text-fill: black;");
                            break;
                        case "Entregado":
                            setStyle("-fx-background-color: #E2E3E5; -fx-text-fill: black;");
                            break;
                        default:
                            setStyle("");
                            break;
                    }
                }
            }
        });
        cargarTabla();
        comboBoxEstado.getItems().addAll("Recibido", "En reparación", "Listo", "Entregado");
        comboBoxtipoZapatilla.getItems().addAll("Running", "Competición", "urbana");
        comboBoxPisada.getItems().addAll("Neutra", "De estabilidad", "Drop bajo");
        comboBoxtipoDano.getItems().addAll("Roto", "Desgaste");

        comboBoxtipoZapato.getItems().addAll("Zapatilla", "Tacon");
        comboBoxtipoZapato.setOnAction(event -> {
            String tipoZapato = comboBoxtipoZapato.getValue();
            if ("Zapatilla".equals(tipoZapato)) {
                labelTipoZapatilla.setDisable(false);
                comboBoxtipoZapatilla.setDisable(false);
                labelTipoPisada.setDisable(false);
                comboBoxPisada.setDisable(false);

                labelcmdeAltura.setDisable(true);
                textAltura.setDisable(true);
                checkBoxPlataforma.setDisable(true);
                checkBoxesAbierto.setDisable(true);
            } else {
                labelTipoZapatilla.setDisable(true);
                comboBoxtipoZapatilla.setDisable(true);
                labelTipoPisada.setDisable(true);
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

    public void limpiarFormulario() {
        limpiar();
    }


    @FXML
    public void agregarZapato() {
        try {
            if (textFieldRut.getText().isBlank() ||comboBoxtipoDano.getValue() == null || comboBoxEstado.getValue() == null
                     || comboBoxtipoZapato.getValue() == null
                     || textFieldTelefono.getText().isBlank()) {
                labelMensaje.setText("Complete todos los campos");
                return;
            }

            int talla = Integer.parseInt(textTalla.getText().trim());
            String color = textColor.getText().trim();
            LocalDate fechaRecibido = datePickerfechaEntrada.getValue();
            LocalDate fechaSalida = datePickerfechaSalida.getValue();

            String tipoDano = comboBoxtipoDano.getValue().toString();
            String estado = comboBoxEstado.getValue().toString();
            String tipoZapato = comboBoxtipoZapato.getValue().toString();

            if (talla <= 0) {
                labelMensaje.setText("La talla debe ser mayor a cero");
                return;
            }

            String rutCliente = textFieldRut.getText().trim();
            String nombreCliente = textFieldnombre.getText().trim();
            String pApellido = textFieldprimerApellido.getText().trim();
            String sApellido = textFieldsegundoApellido.getText().trim();
            int telefono = Integer.parseInt(textFieldTelefono.getText().trim());
            Cliente cliente = new Cliente(rutCliente, nombreCliente, pApellido, sApellido, telefono);

            if(!estado.equals("Entregado")){
                int cantCliente = TallerRepository.zapatosCliente(rutCliente);
                if(cantCliente >= 5){
                    mostrarMensaje("Limite por cliente: Este cliente ya tiene 5 zapatos sin entregar en el taller");
                    return;
                }
            }

            int cantTipo = TallerRepository.zapatosSinEntregar(tipoZapato);
            if(tipoZapato.equals("Tacon") && cantTipo>=15){
                mostrarMensaje("Taller lleno: Ya hay 15 tacones sin entregar en el taller");
                return;
            }

            if(tipoZapato.equals("Zapatilla") && cantTipo>= 20){
                mostrarMensaje("Taller lleno: Ya hay 20 zapatillas sin entregar en el taller");
                return;
            }

            Zapato zapato;
            if (tipoZapato.equals("Tacon")) {
                if (textAltura.getText().isBlank()) {
                    labelMensaje.setText("Ingrese la altura en CENTÍMETROS (cm)");
                    return;
                }
                int cmAltura = Integer.parseInt(textAltura.getText().trim());
                boolean abierto = checkBoxesAbierto.isSelected();
                boolean plataforma = checkBoxPlataforma.isSelected();
                if (cmAltura <= 0) {
                    labelMensaje.setText("La altura debe ser mayor a cero");
                    return;
                }
                zapato = new Tacon(0, talla, color, fechaRecibido, fechaSalida, tipoDano,estado, cliente, tipoZapato, cmAltura, plataforma, abierto);
            }else if (tipoZapato.equals("Zapatilla")) {
                if (comboBoxPisada.getValue() == null || comboBoxtipoZapatilla.getValue() == null) {
                    labelMensaje.setText("Seleccione el tipo de pisada y tipo de zapatilla");
                    return;
                }
                String tipoPisada = comboBoxPisada.getValue().toString();
                String subTipoZapatilla = comboBoxtipoZapatilla.getValue().toString();
                zapato = new Zapatilla(0, talla, color, fechaRecibido, fechaSalida, tipoDano, estado, cliente, tipoZapato, tipoPisada, subTipoZapatilla);
            } else {
                labelMensaje.setText("Tipo de zapato NO valido");
                return;
            }

            boolean resp = new TallerRepository().agregarZapato(zapato);
            if (resp) {
                new TallerRepository().descuentoCliente(rutCliente);
                mostrarMensaje("ZAPATO AGREGADO");
                mostrarMensaje(zapato.ingresoReparacion());
                limpiarFormulario();
                cargarTabla();
            } else {
                mostrarMensaje("ZAPATO NO AGREGADO");
            }

        }catch (NumberFormatException e) {
            labelMensaje.setText("Ingrese valores numéricos válidos");
        } catch (Exception exception) {
            mostrarMensaje(exception.getMessage());
        }

    }

    @FXML
    public void eliminarZapato() {
        try {
            Zapato seleccionado = tableViewZapato.getSelectionModel().getSelectedItem();
            int codigo = 0;
            String rutCliente = null;

            if (seleccionado != null) {
                codigo = seleccionado.getCodigo();
                rutCliente = seleccionado.getRutCliente();
            } else if (!textCodigo.getText().isBlank()) {
                codigo = Integer.parseInt(textCodigo.getText().trim());
                Zapato z = new TallerRepository().obtenerZapato(codigo);
                if (z != null) {
                    rutCliente = z.getRutCliente();
                }
            } else {
                mostrarMensaje("Seleccione un zapato de la tabla o busque un código para eliminar");
                return;
            }

            if (codigo <= 0) {
                mostrarMensaje("Código no válido");
                return;
            }

            boolean resp = new TallerRepository().eliminarZapato(codigo);
            if (resp) {
                if (rutCliente != null && !rutCliente.isBlank()) {
                    new TallerRepository().descuentoCliente(rutCliente);
                }
                mostrarMensaje("ZAPATO ELIMINADO");
                limpiar();
                cargarTabla();
            } else {
                mostrarMensaje("ZAPATO NO ELIMINADO");
            }

        } catch (NumberFormatException e) {
            mostrarMensaje("Código no válido");
        } catch (Exception exception) {
            mostrarMensaje(exception.getMessage() != null ? exception.getMessage() : "Error al eliminar el zapato");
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
                ArrayList<Zapato> lista = TallerRepository.obtenerZapatos(buscar);
                if (lista.isEmpty()) {
                    mostrarMensaje("No se encontraron zapatos con ese RUT");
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
                comboBoxEstado.setValue(z.getEstado());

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
            if (textCodigo.getText().isBlank() || textTalla.getText().isBlank() || textColor.getText().isBlank()
                    || datePickerfechaEntrada.getValue() == null
                    || comboBoxtipoDano.getValue() == null || comboBoxEstado.getValue() == null || comboBoxtipoZapato.getValue() == null) {
                labelMensaje.setText("Complete los campos");
                return;
            }
            int codigo = Integer.parseInt(textCodigo.getText());
            int talla = Integer.parseInt(textTalla.getText());
            String color = textColor.getText().trim();
            LocalDate fechaRecibido = datePickerfechaEntrada.getValue();
            LocalDate fechaSalida = datePickerfechaSalida.getValue();

            String tipoDano = comboBoxtipoDano.getValue().toString();
            String estado = comboBoxEstado.getValue().toString();
            String tipoZapato = comboBoxtipoZapato.getValue().toString();

            if (codigo <= 0){
                labelMensaje.setText("Codigo no válido");
                return;
            }

            String rutCliente = textFieldRut.getText().trim();
            String nombreCliente = textFieldnombre.getText().trim();
            String pApellido = textFieldprimerApellido.getText().trim();
            String sApellido = textFieldsegundoApellido.getText().trim();
            int telefono = Integer.parseInt(textFieldTelefono.getText().trim());
            Cliente cliente = new Cliente(rutCliente, nombreCliente, pApellido, sApellido, telefono);

            Zapato zapato;
            if ("Tacon".equals(tipoZapato)) {
                if (textAltura.getText().isBlank()) {
                    labelMensaje.setText("Ingrese la altura en CENTRÍMETROS (cm)");
                    return;
                }
                int cmAltura = Integer.parseInt(textAltura.getText().trim());
                boolean plataforma = checkBoxPlataforma.isSelected();
                boolean abierto = checkBoxesAbierto.isSelected();

                zapato = new Tacon(codigo, talla, color, fechaRecibido, fechaSalida, tipoDano, estado, cliente, tipoZapato, cmAltura, plataforma, abierto);
            }else  if ("Zapatilla".equals(tipoZapato)) {
                if (comboBoxPisada.getValue() == null || comboBoxtipoZapatilla.getValue() == null) {
                    labelMensaje.setText("Seleccione el tipo de pisada y el tipo de zapatilla");
                    return;
                }
                String tipoPisada = comboBoxPisada.getValue().toString();
                String subTipoZapatilla = comboBoxtipoZapatilla.getValue().toString();

                zapato = new Zapatilla(codigo, talla, color, fechaRecibido, fechaSalida, tipoDano, estado, cliente, tipoZapato, tipoPisada, subTipoZapatilla);
            }else {
                labelMensaje.setText("Tipo de zapato no válido");
                return;
            }

            boolean resp = new TallerRepository().modificarZapato(zapato);
            if (resp) {
                new TallerRepository().descuentoCliente(rutCliente);
                if("Entregado".equals(estado)){
                    mostrarMensaje("Zapato entregado " + zapato.certificadoEntrega());
                }else {
                    mostrarMensaje("ZAPATO MODIFICADO");
                }
                limpiarFormulario();
                cargarTabla();
            } else {
                mostrarMensaje("ZAPATO NO MODIFICADO");
            }

        }catch (NumberFormatException e) {
            labelMensaje.setText("Ingrese valores numéricos válidos");
        } catch (Exception exception) {
            labelMensaje.setText(exception.getMessage());
        }

    }
}