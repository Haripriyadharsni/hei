package com.collegeems.ui;

import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import com.collegeems.EventManagementSystem;

public class OrganizerPanel extends CardPane {

    public OrganizerPanel(EventManagementSystem eventSystem, StackPane contentArea) {
        super(eventSystem, contentArea);
        showParticipantsList();
    }

    public void showParticipantsList() {
        VBox panel = new VBox(20);
        panel.setPadding(new Insets(30));
        panel.setStyle("-fx-background-color: white;");

        Label title = new Label("Event Participants");
        title.setStyle("-fx-font-size: 24px; -fx-font-weight: bold; -fx-text-fill: #333;");

        ComboBox<String> eventCombo = createStyledComboBox();
        eventCombo.getItems().clear();
        for (var event : eventSystem.getAllEvents()) {
            eventCombo.getItems().add(event.getEventName());
        }

        TextField searchField = createStyledTextField("Search by name, ID or department");

        TableView<ParticipantRow> table = new TableView<>();

        TableColumn<ParticipantRow, String> idCol = new TableColumn<>("Student ID");
        idCol.setCellValueFactory(cellData -> new javafx.beans.property.SimpleStringProperty(cellData.getValue().id));
        idCol.setPrefWidth(120);

        TableColumn<ParticipantRow, String> nameCol = new TableColumn<>("Name");
        nameCol.setCellValueFactory(cellData -> new javafx.beans.property.SimpleStringProperty(cellData.getValue().name));
        nameCol.setPrefWidth(150);

        TableColumn<ParticipantRow, String> deptCol = new TableColumn<>("Department");
        deptCol.setCellValueFactory(cellData -> new javafx.beans.property.SimpleStringProperty(cellData.getValue().department));
        deptCol.setPrefWidth(120);

        TableColumn<ParticipantRow, String> emailCol = new TableColumn<>("Email");
        emailCol.setCellValueFactory(cellData -> new javafx.beans.property.SimpleStringProperty(cellData.getValue().email));
        emailCol.setPrefWidth(180);

        table.getColumns().addAll(idCol, nameCol, deptCol, emailCol);

        eventCombo.setOnAction(e -> {
            String selectedEvent = eventCombo.getValue();
            table.getItems().clear();

            for (var student : eventSystem.getParticipants(selectedEvent)) {
                table.getItems().add(new ParticipantRow(
                        student.getStudentId(),
                        student.getStudentName(),
                        student.getDepartment(),
                        student.getEmail()
                ));
            }
        });

        searchField.textProperty().addListener((obs, old, val) -> {
            String selectedEvent = eventCombo.getValue();
            table.getItems().clear();
            for (var student : eventSystem.getParticipants(selectedEvent)) {
                if (student.getStudentId().toLowerCase().contains(val.toLowerCase())
                        || student.getStudentName().toLowerCase().contains(val.toLowerCase())
                        || student.getDepartment().toLowerCase().contains(val.toLowerCase())) {
                    table.getItems().add(new ParticipantRow(
                            student.getStudentId(),
                            student.getStudentName(),
                            student.getDepartment(),
                            student.getEmail()
                    ));
                }
            }
        });

        if (!eventCombo.getItems().isEmpty()) {
            eventCombo.setValue(eventCombo.getItems().get(0));
            eventCombo.fireEvent(new javafx.event.ActionEvent());
        }

        VBox.setVgrow(table, Priority.ALWAYS);

        VBox filterBox = new VBox(10);
        filterBox.setPadding(new Insets(10));
        filterBox.setStyle("-fx-background-color: #f5f5f5; -fx-background-radius: 8;");
        filterBox.getChildren().addAll(new Label("Select Event:"), eventCombo, new Label("Search:"), searchField);

        panel.getChildren().addAll(title, filterBox, table);
        showCard(panel);
    }

    public void showStatistics() {
        VBox panel = new VBox(20);
        panel.setPadding(new Insets(30));
        panel.setStyle("-fx-background-color: white;");

        Label title = new Label("Event Statistics");
        title.setStyle("-fx-font-size: 24px; -fx-font-weight: bold; -fx-text-fill: #333;");

        HBox statsBox = new HBox(20);
        statsBox.setPadding(new Insets(20));

        // Total Events
        VBox card1 = createStatCard("Total Events", String.valueOf(eventSystem.getTotalEvents()), "#06beb6");

        // Total Registrations
        VBox card2 = createStatCard("Total Registrations", String.valueOf(eventSystem.getTotalRegistrations()), "#48b1bf");

        // Avg Participation
        int avg = eventSystem.getTotalEvents() > 0 ? eventSystem.getTotalRegistrations() / eventSystem.getTotalEvents() : 0;
        VBox card3 = createStatCard("Avg Participants", String.valueOf(avg), "#34d399");

        statsBox.getChildren().addAll(card1, card2, card3);

        Button backBtn = createSecondaryButton("Back", this::showParticipantsList);

        panel.getChildren().addAll(title, statsBox, backBtn);
        showCard(panel);
    }

    private VBox createStatCard(String label, String value, String color) {
        VBox card = new VBox(10);
        card.setStyle("-fx-background: linear-gradient(to bottom, " + color + ", " + color + "dd); " +
                "-fx-background-radius: 10; -fx-padding: 20; " +
                "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.2), 5, 0, 0, 3);");
        card.setPrefWidth(180);
        card.setPrefHeight(120);

        Label valueLabel = new Label(value);
        valueLabel.setStyle("-fx-font-size: 32px; -fx-font-weight: bold; -fx-text-fill: white;");

        Label labelLabel = new Label(label);
        labelLabel.setStyle("-fx-font-size: 14px; -fx-text-fill: rgba(255,255,255,0.8);");

        card.getChildren().addAll(valueLabel, labelLabel);
        return card;
    }

    public void showAllEvents() {
        VBox panel = new VBox(20);
        panel.setPadding(new Insets(30));
        panel.setStyle("-fx-background-color: white;");

        Label title = new Label("All Events");
        title.setStyle("-fx-font-size: 24px; -fx-font-weight: bold; -fx-text-fill: #333;");

        TableView<EventStatsRow> table = new TableView<>();

        TableColumn<EventStatsRow, String> nameCol = new TableColumn<>("Event Name");
        nameCol.setCellValueFactory(cellData -> new javafx.beans.property.SimpleStringProperty(cellData.getValue().name));
        nameCol.setPrefWidth(200);

        TableColumn<EventStatsRow, String> typeCol = new TableColumn<>("Type");
        typeCol.setCellValueFactory(cellData -> new javafx.beans.property.SimpleStringProperty(cellData.getValue().type));
        typeCol.setPrefWidth(120);

        TableColumn<EventStatsRow, Integer> registrationsCol = new TableColumn<>("Registrations");
        registrationsCol.setCellValueFactory(cellData -> new javafx.beans.property.SimpleIntegerProperty(cellData.getValue().registrations).asObject());
        registrationsCol.setPrefWidth(120);

        table.getColumns().addAll(nameCol, typeCol, registrationsCol);

        for (var event : eventSystem.getAllEvents()) {
            int regCount = eventSystem.getParticipants(event.getEventName()).size();
            table.getItems().add(new EventStatsRow(event.getEventName(), event.getEventType(), regCount));
        }

        VBox.setVgrow(table, Priority.ALWAYS);

        Button backBtn = createSecondaryButton("Back", this::showParticipantsList);

        panel.getChildren().addAll(title, table, backBtn);
        showCard(panel);
    }

    public static class ParticipantRow {
        public String id;
        public String name;
        public String department;
        public String email;

        public ParticipantRow(String id, String name, String department, String email) {
            this.id = id;
            this.name = name;
            this.department = department;
            this.email = email;
        }
    }

    public static class EventStatsRow {
        public String name;
        public String type;
        public int registrations;

        public EventStatsRow(String name, String type, int registrations) {
            this.name = name;
            this.type = type;
            this.registrations = registrations;
        }
    }
}
