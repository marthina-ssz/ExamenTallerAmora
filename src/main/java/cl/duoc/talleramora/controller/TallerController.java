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

    @FXML
    public void initialize(){
        comboBoxtipoDano.getItems().addAll("Roto", "Desgaste");
        comboBoxPisada.getItems().addAll("Neutra", "De estabilidad", "Drop bajo");
        comboBoxtipoZapatilla.getItems().addAll("running", "competicion", "urbana");
        comboBoxEstadao.getItems().addAll("Recibido", "En reparación", "Listo", "Entregado");

        comboBoxtipoZapato.getItems().addAll("Zapatilla", "Tacon");
        comboBoxtipoZapato.setOnAction(event -> {
            String tipoZapato = comboBoxtipoZapato.getValue();
            if(tipoZapato.equals("Zapatilla")){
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

    @FXML
    public void limpiar(){
        textCodigo.clear();
        textTalla.clear();
        datePickerfechaEntrada.setValue(null);
        datePickerfechaSalida.setValue(null);
        comboBoxtipoDano.setValue(null);
        comboBoxEstadao.setValue(null);
        comboBoxtipoZapato.setValue(null);
        textAltura.clear();
        checkBoxPlataforma.setDisable(false);
        checkBoxesAbierto.setDisable(false);
        comboBoxtipoZapatilla.setValue(null);
        comboBoxPisada.setValue(null);
    }

    public void agregarZapato(){
        try {
            Zapato z;
            int codigo = Integer.parseInt(textCodigo.getText());
            int talla = Integer.parseInt(textTalla.getText());
            LocalDate fechaEntrada = datePickerfechaEntrada.getValue();
            LocalDate fechaSalida = datePickerfechaSalida.getValue();
            String tipoDano = comboBoxtipoDano.getValue();
            String estado = comboBoxEstadao.getValue();

            String tipoZapato = comboBoxtipoZapato.getValue();
            if("Zapatilla".equals(tipoZapato)){
                String tipoZapatilla = comboBoxtipoZapatilla.getValue();
                String pisada = comboBoxPisada.getValue();

            } else if ("Tacon".equals(tipoZapato)) {
                int cmAltura = Integer.parseInt(textAltura.getText());
                boolean tienePlataforma = checkBoxPlataforma.isSelected();
                boolean esAbierto = checkBoxesAbierto.isSelected();
            }
            //falta repositorio
            //if resp


        }catch (Exception ex){
            System.err.println(ex.getMessage());
        }
    }
}
