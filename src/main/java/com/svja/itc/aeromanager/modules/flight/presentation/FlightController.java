package com.svja.itc.aeromanager.modules.flight.presentation;

import com.svja.itc.aeromanager.modules.aircraft.application.dto.AircraftResponseDTO;
import com.svja.itc.aeromanager.modules.aircraft.application.AircraftService;
import com.svja.itc.aeromanager.modules.airport.application.dto.AirportResponseDTO;
import com.svja.itc.aeromanager.modules.airport.application.AirportService;
import com.svja.itc.aeromanager.modules.flight.application.dto.FlightRequestDTO;
import com.svja.itc.aeromanager.modules.flight.application.dto.FlightResponseDTO;
import com.svja.itc.aeromanager.modules.flight.application.FlightService;
import com.svja.itc.aeromanager.modules.flight.domain.StatusFlight;
import com.svja.itc.aeromanager.core.exception.AeroManagerExceptions;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.util.StringConverter;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.net.URL;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ResourceBundle;

public class FlightController implements Initializable {

    private static final Logger log = LoggerFactory.getLogger(FlightController.class);
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

    @FXML private TextField tfFlightNumber;
    @FXML private TextField tfDeparture;
    @FXML private TextField tfArrival;
    @FXML private ComboBox<StatusFlight>        cbStatus;
    @FXML private ComboBox<AircraftResponseDTO> cbAircraft;
    @FXML private ComboBox<AirportResponseDTO>  cbOrigin;
    @FXML private ComboBox<AirportResponseDTO>  cbDestination;
    @FXML private Label lblMessage;

    @FXML private TableView<FlightResponseDTO>           flightTable;
    @FXML private TableColumn<FlightResponseDTO, Long>   colId;
    @FXML private TableColumn<FlightResponseDTO, String> colNumber;
    @FXML private TableColumn<FlightResponseDTO, String> colDeparture;
    @FXML private TableColumn<FlightResponseDTO, String> colArrival;
    @FXML private TableColumn<FlightResponseDTO, String> colStatus;
    @FXML private TableColumn<FlightResponseDTO, String> colAircraft;
    @FXML private TableColumn<FlightResponseDTO, String> colOrigin;
    @FXML private TableColumn<FlightResponseDTO, String> colDestination;

    private final FlightService   flightService   = new FlightService();
    private final AircraftService aircraftService = new AircraftService();
    private final AirportService  airportService  = new AirportService();

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        setupTableColumns();
        setupComboBoxes();
        loadFlights();
    }

    private void setupTableColumns() {
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colNumber.setCellValueFactory(new PropertyValueFactory<>("flightNumber"));
        colDeparture.setCellValueFactory(new PropertyValueFactory<>("departureTime"));
        colArrival.setCellValueFactory(new PropertyValueFactory<>("arrivalTime"));
        colStatus.setCellValueFactory(new PropertyValueFactory<>("status"));
        colAircraft.setCellValueFactory(new PropertyValueFactory<>("aircraftRegistrationNumber"));
        colOrigin.setCellValueFactory(new PropertyValueFactory<>("originAirportIataCode"));
        colDestination.setCellValueFactory(new PropertyValueFactory<>("destinationAirportIataCode"));
    }

    private void setupComboBoxes() {
        cbStatus.setItems(FXCollections.observableArrayList(StatusFlight.values()));

        cbAircraft.setItems(FXCollections.observableArrayList(aircraftService.findAll()));
        cbAircraft.setConverter(new StringConverter<>() {
            public String toString(AircraftResponseDTO a) {
                return a == null ? "" : a.getRegistrationNumber() + " — " + a.getModel();
            }
            public AircraftResponseDTO fromString(String s) { return null; }
        });

        var airports = FXCollections.observableArrayList(airportService.findAll());
        StringConverter<AirportResponseDTO> airportConverter = new StringConverter<>() {
            public String toString(AirportResponseDTO a) {
                return a == null ? "" : a.getIataCode() + " — " + a.getCity();
            }
            public AirportResponseDTO fromString(String s) { return null; }
        };
        cbOrigin.setItems(airports);
        cbOrigin.setConverter(airportConverter);
        cbDestination.setItems(airports);
        cbDestination.setConverter(airportConverter);
    }

    private void loadFlights() {
        try {
            flightTable.setItems(FXCollections.observableArrayList(flightService.findAll()));
        } catch (Exception e) {
            log.error("Error loading flights", e);
            showMessage("Error loading flights.", true);
        }
    }

    @FXML
    private void handleSave() {
        if (!validateForm()) return;
        try {
            LocalDateTime departure = LocalDateTime.parse(tfDeparture.getText().trim(), FORMATTER);
            LocalDateTime arrival   = LocalDateTime.parse(tfArrival.getText().trim(), FORMATTER);

            FlightRequestDTO dto = new FlightRequestDTO(
                    tfFlightNumber.getText().trim(),
                    departure,
                    arrival,
                    cbStatus.getValue(),
                    cbAircraft.getValue().getId(),
                    cbOrigin.getValue().getId(),
                    cbDestination.getValue().getId()
            );
            flightService.save(dto);
            showMessage("Flight saved successfully.", false);
            handleClear();
            loadFlights();
        } catch (DateTimeParseException e) {
            showMessage("Date format must be: yyyy-MM-dd HH:mm", true);
        } catch (AeroManagerExceptions.InvalidFlightTimeException |
                 AeroManagerExceptions.SameAirportException |
                 AeroManagerExceptions.AircraftNotAvailableException e) {
            showMessage(e.getMessage(), true);
        } catch (Exception e) {
            log.error("Error saving flight", e);
            showMessage("Error: " + e.getMessage(), true);
        }
    }

    @FXML
    private void handleUpdate() {
        FlightResponseDTO selected = flightTable.getSelectionModel().getSelectedItem();
        if (selected == null) {
            showMessage("Please select a flight to update.", true);
            return;
        }
        if (!validateForm()) return;
        try {
            LocalDateTime departure = LocalDateTime.parse(tfDeparture.getText().trim(), FORMATTER);
            LocalDateTime arrival   = LocalDateTime.parse(tfArrival.getText().trim(), FORMATTER);

            FlightRequestDTO dto = new FlightRequestDTO(
                    tfFlightNumber.getText().trim(),
                    departure,
                    arrival,
                    cbStatus.getValue(),
                    cbAircraft.getValue().getId(),
                    cbOrigin.getValue().getId(),
                    cbDestination.getValue().getId()
            );
            flightService.update(selected.getId(), dto);
            showMessage("Flight updated successfully.", false);
            handleClear();
            loadFlights();
        } catch (DateTimeParseException e) {
            showMessage("Date format must be: yyyy-MM-dd HH:mm", true);
        } catch (AeroManagerExceptions.InvalidFlightTimeException |
                 AeroManagerExceptions.SameAirportException |
                 AeroManagerExceptions.AircraftNotAvailableException e) {
            showMessage(e.getMessage(), true);
        } catch (Exception e) {
            log.error("Error updating flight", e);
            showMessage("Error: " + e.getMessage(), true);
        }
    }

    @FXML
    private void handleDelete() {
        FlightResponseDTO selected = flightTable.getSelectionModel().getSelectedItem();
        if (selected == null) {
            showMessage("Please select a flight to delete.", true);
            return;
        }
        Alert confirm = new Alert(Alert.AlertType.CONFIRMATION,
                "Delete flight " + selected.getFlightNumber() + "?",
                ButtonType.YES, ButtonType.NO);
        confirm.setHeaderText("Confirm deletion");
        confirm.showAndWait().ifPresent(response -> {
            if (response == ButtonType.YES) {
                try {
                    flightService.delete(selected.getId());
                    showMessage("Flight deleted successfully.", false);
                    loadFlights();
                } catch (Exception e) {
                    log.error("Error deleting flight", e);
                    showMessage("Error deleting flight.", true);
                }
            }
        });
    }

    @FXML
    private void handleClear() {
        tfFlightNumber.clear();
        tfDeparture.clear();
        tfArrival.clear();
        cbStatus.setValue(null);
        cbAircraft.setValue(null);
        cbOrigin.setValue(null);
        cbDestination.setValue(null);
        lblMessage.setText("");
    }

    private boolean validateForm() {
        if (tfFlightNumber.getText().isBlank() || tfDeparture.getText().isBlank() ||
                tfArrival.getText().isBlank() || cbStatus.getValue() == null ||
                cbAircraft.getValue() == null || cbOrigin.getValue() == null ||
                cbDestination.getValue() == null) {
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