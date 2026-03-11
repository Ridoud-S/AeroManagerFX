package com.svja.itc.aeromanager.modules.aircraft.presentation;

import com.svja.itc.aeromanager.modules.aircraft.application.dto.AircraftRequestDTO;
import com.svja.itc.aeromanager.modules.aircraft.application.dto.AircraftResponseDTO;
import com.svja.itc.aeromanager.modules.aircraft.application.AircraftService;
import com.svja.itc.aeromanager.modules.aircraft.domain.AircraftStatus;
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

public class AircraftController implements Initializable {

    private static final Logger log = LoggerFactory.getLogger(AircraftController.class);

    // --- Form fields ---
    @FXML private TextField tfModel;
    @FXML private TextField tfManufacturer;
    @FXML private TextField tfCapacity;
    @FXML private TextField tfRegistration;
    @FXML private TextField tfYear;
    @FXML private ComboBox<AircraftStatus> cbStatus;
    @FXML private Label lblMessage;

    // --- Table ---
    @FXML private TableView<AircraftResponseDTO> aircraftTable;
    @FXML private TableColumn<AircraftResponseDTO, Long>          colId;
    @FXML private TableColumn<AircraftResponseDTO, String>        colModel;
    @FXML private TableColumn<AircraftResponseDTO, String>        colManufacturer;
    @FXML private TableColumn<AircraftResponseDTO, Integer>       colCapacity;
    @FXML private TableColumn<AircraftResponseDTO, String>        colRegistration;
    @FXML private TableColumn<AircraftResponseDTO, Integer>       colYear;
    @FXML private TableColumn<AircraftResponseDTO, AircraftStatus> colStatus;

    private final AircraftService aircraftService = new AircraftService();

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        log.info("AircraftController.initialize ejecutado");
        setupTableColumns();
        cbStatus.setItems(FXCollections.observableArrayList(AircraftStatus.values()));
        loadAircraft();
    }

    private void setupTableColumns() {
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colModel.setCellValueFactory(new PropertyValueFactory<>("model"));
        colManufacturer.setCellValueFactory(new PropertyValueFactory<>("manufacturer"));
        colCapacity.setCellValueFactory(new PropertyValueFactory<>("capacity"));
        colRegistration.setCellValueFactory(new PropertyValueFactory<>("registrationNumber"));
        colYear.setCellValueFactory(new PropertyValueFactory<>("manufactureYear"));
        colStatus.setCellValueFactory(new PropertyValueFactory<>("status"));
    }

    private void loadAircraft() {
        try {
            var list = aircraftService.findAll();
            log.info("Se cargaron {} aeronaves", list.size());
            aircraftTable.setItems(FXCollections.observableArrayList(list));
        } catch (Exception e) {
            log.error("Error loading aircraft list", e);
            showMessage("Error loading aircraft list.", true);
        }
    }

    @FXML
    private void handleSave() {
        if (!validateForm()) return;
        try {
            AircraftRequestDTO dto = new AircraftRequestDTO(
                    tfModel.getText().trim(),
                    tfManufacturer.getText().trim(),
                    Integer.parseInt(tfCapacity.getText().trim()),
                    tfRegistration.getText().trim(),
                    Integer.parseInt(tfYear.getText().trim()),
                    cbStatus.getValue()
            );
            aircraftService.save(dto);
            showMessage("Aircraft saved successfully.", false);
            handleClear();
            loadAircraft();
        } catch (NumberFormatException e) {
            showMessage("Capacity and Year must be valid numbers.", true);
        } catch (Exception e) {
            log.error("Error saving aircraft", e);
            showMessage("Error saving aircraft: " + e.getMessage(), true);
        }
    }


    @FXML
    private void handleUpdate() {
        AircraftResponseDTO selected = aircraftTable.getSelectionModel().getSelectedItem();
        if (selected == null) {
            showMessage("Please select an aircraft to update.", true);
            return;
        }
        if (!validateForm()) return;
        try {
            AircraftRequestDTO dto = new AircraftRequestDTO(
                    tfModel.getText().trim(),
                    tfManufacturer.getText().trim(),
                    Integer.parseInt(tfCapacity.getText().trim()),
                    tfRegistration.getText().trim(),
                    Integer.parseInt(tfYear.getText().trim()),
                    cbStatus.getValue()
            );
            aircraftService.update(selected.getId(), dto);
            showMessage("Aircraft updated successfully.", false);
            handleClear();
            loadAircraft();
        } catch (NumberFormatException e) {
            showMessage("Capacity and Year must be valid numbers.", true);
        } catch (Exception e) {
            log.error("Error updating aircraft", e);
            showMessage("Error updating aircraft: " + e.getMessage(), true);
        }
    }

    @FXML
    private void handleDelete() {
        AircraftResponseDTO selected = aircraftTable.getSelectionModel().getSelectedItem();
        if (selected == null) {
            showMessage("Please select an aircraft to delete.", true);
            return;
        }
        Alert confirm = new Alert(Alert.AlertType.CONFIRMATION,
                "Delete aircraft " + selected.getRegistrationNumber() + "?\nAssociated flights will also be deleted.",
                ButtonType.YES, ButtonType.NO);
        confirm.setHeaderText("Confirm deletion");
        confirm.showAndWait().ifPresent(response -> {
            if (response == ButtonType.YES) {
                try {
                    aircraftService.delete(selected.getId());
                    showMessage("Aircraft deleted successfully.", false);
                    loadAircraft();
                } catch (Exception e) {
                    log.error("Error deleting aircraft", e);
                    showMessage("Error deleting aircraft.", true);
                }
            }
        });
    }

    @FXML
    private void handleClear() {
        tfModel.clear();
        tfManufacturer.clear();
        tfCapacity.clear();
        tfRegistration.clear();
        tfYear.clear();
        cbStatus.setValue(null);
        lblMessage.setText("");
    }

    private boolean validateForm() {
        if (tfModel.getText().isBlank() || tfManufacturer.getText().isBlank() ||
                tfCapacity.getText().isBlank() || tfRegistration.getText().isBlank() ||
                tfYear.getText().isBlank() || cbStatus.getValue() == null) {
            showMessage("All fields are required.", true);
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