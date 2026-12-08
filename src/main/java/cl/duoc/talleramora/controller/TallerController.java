package cl.duoc.talleramora.controller;

import cl.duoc.talleramora.model.Zapato;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.time.LocalDate;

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



    public void cargarTabla(){
        try{
            tableColumnCodigo.setCellValueFactory(new PropertyValueFactory<>("codigo"));
            tableColumnCliente.setCellValueFactory(new PropertyValueFactory<>("cliente"));
            tableColumnfechaIngreso.setCellValueFactory(new PropertyValueFactory<>("fechaIngreso"));
            tableColumntipoDano.setCellValueFactory((new PropertyValueFactory<>("tipoDano")));
            tableColumnDetalle.setCellValueFactory(new PropertyValueFactory<>("detalle"));
            tableColumnEstado.setCellValueFactory(new PropertyValueFactory<>("estado"));
            tableColumnPrecio.setCellValueFactory(new PropertyValueFactory<>("precio"));

            ObservableList<Zapato> data = FXCollections.observableArrayList(new Zapato// FALTA REPOSITORIO));
                    tableViewZapato.setItems(data);

        }catch (Exception ex){
            mostrarMensaje( ex.getMessage() );

        }

        public void mostrarMensaje(String mensaje){
            Alert alerta = new Alert(Alert.AlertType.INFORMATION);
            alerta.setContentText(mensaje);
            alerta.show();
        }
}
