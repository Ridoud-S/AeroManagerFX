package com.svja.itc.aeromanager.modules.airport.presentation;

import com.svja.itc.aeromanager.modules.airport.application.dto.AirportRequestDTO;
import com.svja.itc.aeromanager.modules.airport.application.dto.AirportResponseDTO;
import com.svja.itc.aeromanager.modules.airport.application.AirportService;
import com.svja.itc.aeromanager.core.exception.AeroManagerExceptions;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.net.URL;
import java.util.ResourceBundle;

public class AirportController implements Initializable {

    private static final Logger log = LoggerFactory.getLogger(AirportController.class);

    @FXML private TextField tfName;
    @FXML private TextField tfCity;
    @FXML private TextField tfCountry;
    @FXML private TextField tfIata;
    @FXML private TextField tfIcao;
    @FXML private Label lblMessage;

    @FXML private TableView<AirportResponseDTO> airportTable;
    @FXML private TableColumn<AirportResponseDTO, Long>   colId;
    @FXML private TableColumn<AirportResponseDTO, String> colName;
    @FXML private TableColumn<AirportResponseDTO, String> colCity;
    @FXML private TableColumn<AirportResponseDTO, String> colCountry;
    @FXML private TableColumn<AirportResponseDTO, String> colIata;
    @FXML private TableColumn<AirportResponseDTO, String> colIcao;

    private final AirportService airportService = new AirportService();

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colName.setCellValueFactory(new PropertyValueFactory<>("name"));
        colCity.setCellValueFactory(new PropertyValueFactory<>("city"));
        colCountry.setCellValueFactory(new PropertyValueFactory<>("country"));
        colIata.setCellValueFactory(new PropertyValueFactory<>("iataCode"));
        colIcao.setCellValueFactory(new PropertyValueFactory<>("icaoCode"));
        loadAirports();
    }

    private void loadAirports() {
        try {
            airportTable.setItems(FXCollections.observableArrayList(airportService.findAll()));
        } catch (Exception e) {
            log.error("Error loading airports", e);
            showMessage("Error loading airports.", true);
        }
    }

    @FXML
    private void handleSave() {
        if (!validateForm()) return;
        try {
            AirportRequestDTO dto = new AirportRequestDTO(
                    tfName.getText().trim(),
                    tfCity.getText().trim(),
                    tfCountry.getText().trim(),
                    tfIata.getText().trim().toUpperCase(),
                    tfIcao.getText().trim().toUpperCase()
            );
            airportService.save(dto);
            showMessage("Airport saved successfully.", false);
            handleClear();
            loadAirports();
        } catch (Exception e) {
            log.error("Error saving airport", e);
            showMessage("Error: " + e.getMessage(), true);
        }
    }

    @FXML
    private void handleUpdate() {
        AirportResponseDTO selected = airportTable.getSelectionModel().getSelectedItem();
        if (selected == null) {
            showMessage("Please select an airport to update.", true);
            return;
        }
        if (!validateForm()) return;
        try {
            AirportRequestDTO dto = new AirportRequestDTO(
                    tfName.getText().trim(),
                    tfCity.getText().trim(),
                    tfCountry.getText().trim(),
                    tfIata.getText().trim().toUpperCase(),
                    tfIcao.getText().trim().toUpperCase()
            );
            airportService.update(selected.getId(), dto);
            showMessage("Airport updated successfully.", false);
            handleClear();
            loadAirports();
        } catch (Exception e) {
            log.error("Error updating airport", e);
            showMessage("Error: " + e.getMessage(), true);
        }
    }

    @FXML
    private void handleDelete() {
        AirportResponseDTO selected = airportTable.getSelectionModel().getSelectedItem();
        if (selected == null) {
            showMessage("Please select an airport to delete.", true);
            return;
        }
        Alert confirm = new Alert(Alert.AlertType.CONFIRMATION,
                "Delete airport " + selected.getIataCode() + "?\nAssociated flights will also be deleted.",
                ButtonType.YES, ButtonType.NO);
        confirm.setHeaderText("Confirm deletion");
        confirm.showAndWait().ifPresent(response -> {
            if (response == ButtonType.YES) {
                try {
                    airportService.delete(selected.getId());
                    showMessage("Airport deleted successfully.", false);
                    loadAirports();
                } catch (Exception e) {
                    log.error("Error deleting airport", e);
                    showMessage("Error deleting airport.", true);
                }
            }
        });
    }

    @FXML
    private void handleClear() {
        tfName.clear(); tfCity.clear(); tfCountry.clear();
        tfIata.clear(); tfIcao.clear();
        lblMessage.setText("");
    }

    private boolean validateForm() {
        if (tfName.getText().isBlank() || tfCity.getText().isBlank() ||
                tfCountry.getText().isBlank() || tfIata.getText().isBlank() ||
                tfIcao.getText().isBlank()) {
            showMessage("All fields are required.", true);
            return false;
        }
        if (tfIata.getText().trim().length() != 3) {
            showMessage("IATA code must be exactly 3 letters.", true);
            return false;
        }
        if (tfIcao.getText().trim().length() != 4) {
            showMessage("ICAO code must be exactly 4 letters.", true);
            return false;
        }
        return true;
    }

    private void showMessage(String message, boolean isError) {
        lblMessage.setText(message);
        lblMessage.setStyle(isError
                ? "-fx-text-fill: #dc2626; -fx-font-size: 11px;"
                : "-fx-text-fill: #059669; -fx-font-size: 11px;");
    }
}