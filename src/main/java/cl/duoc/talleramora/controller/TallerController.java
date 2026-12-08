package cl.duoc.talleramora.controller;

import cl.duoc.talleramora.model.Zapato;
import javafx.fxml.FXML;
import javafx.scene.control.*;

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


}
