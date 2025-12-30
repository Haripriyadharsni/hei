package com.collegeems.ui;

import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import com.collegeems.EventManagementSystem;
import com.collegeems.model.Event;

public class AdminPanel extends CardPane {

    public AdminPanel(EventManagementSystem eventSystem, StackPane contentArea) {
        super(eventSystem, contentArea);
        showDashboard();
    }

    public void showDashboard() {
        VBox dashboard = new VBox(20);
        dashboard.setPadding(new Insets(30));
        dashboard.setStyle("-fx-background-color: #f5f5f5;");

        Label title = new Label("Admin Dashboard");
        title.setStyle("-fx-font-size: 28px; -fx-font-weight: bold; -fx-text-fill: #333;");

        // Statistics Cards
        HBox statsBox = createStatsBox();

        // Quick Actions
        VBox actionsBox = createQuickActions();

        VBox.setVgrow(actionsBox, Priority.ALWAYS);
        dashboard.getChildren().addAll(title, statsBox, new Separator(), actionsBox);

        showCard(dashboard);
    }

    private HBox createStatsBox() {
        HBox box = new HBox(20);
        box.setPadding(new Insets(20));

        // Total Events
        VBox eventCard = createStatCard("Total Events", String.valueOf(eventSystem.getTotalEvents()), "#06beb6");

        // Total Registrations
        VBox registrationCard = createStatCard("Registrations", String.valueOf(eventSystem.getTotalRegistrations()), "#48b1bf");

        // Organizers
        VBox organizerCard = createStatCard("Organizers", "3", "#34d399");

        box.getChildren().addAll(eventCard, registrationCard, organizerCard);
        return box;
    }

    private VBox createStatCard(String label, String value, String color) {
        VBox card = new VBox(10);
        card.setStyle("-fx-background: linear-gradient(to bottom, " + color + ", " + color + "dd); " +
                "-fx-background-radius: 10; -fx-padding: 20; -fx-text-fill: white; " +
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

    private VBox createQuickActions() {
        VBox actions = new VBox(15);
        actions.setPadding(new Insets(20));
        actions.setStyle("-fx-background-color: white; -fx-background-radius: 10;");

        Label title = new Label("Quick Actions");
        title.setStyle("-fx-font-size: 18px; -fx-font-weight: bold; -fx-text-fill: #333;");

        HBox buttonBox = new HBox(15);
        buttonBox.setPadding(new Insets(10));

        Button addEventBtn = createStyledButton("+ Add Event", this::showAddEventForm);
        addEventBtn.setPrefWidth(150);

        Button viewEventsBtn = createStyledButton("View Events", this::showEventsList);
        viewEventsBtn.setPrefWidth(150);

        Button manageBtn = createStyledButton("Manage Registrations", this::showManageRegistrations);
        manageBtn.setPrefWidth(200);

        buttonBox.getChildren().addAll(addEventBtn, viewEventsBtn, manageBtn);
        actions.getChildren().addAll(title, buttonBox);

        return actions;
    }

    public void showAddEventForm() {
        VBox form = new VBox(15);
        form.setPadding(new Insets(30));
        form.setStyle("-fx-background-color: white;");

        Label title = new Label("Add New Event");
        title.setStyle("-fx-font-size: 24px; -fx-font-weight: bold; -fx-text-fill: #333;");

        TextField eventNameField = createStyledTextField("Event Name");
        TextField eventTypeField = createStyledTextField("Event Type (technical/cultural/workshop)");
        TextField venueField = createStyledTextField("Venue");
        TextField capacityField = createStyledTextField("Capacity");

        HBox buttonBox = new HBox(10);
        Button addBtn = createStyledButton("Add Event", () -> {
            if (eventNameField.getText().isEmpty() || venueField.getText().isEmpty()) {
                showAlert("Error", "Please fill all fields!", Alert.AlertType.ERROR);
                return;
            }

            try {
                int capacity = Integer.parseInt(capacityField.getText());
                if (eventSystem.addEvent(eventNameField.getText(), eventTypeField.getText(),
                        venueField.getText(), capacity)) {
                    showAlert("Success", "Event added successfully!", Alert.AlertType.INFORMATION);
                    showDashboard();
                } else {
                    showAlert("Error", "Event already exists!", Alert.AlertType.ERROR);
                }
            } catch (NumberFormatException e) {
                showAlert("Error", "Capacity must be a number!", Alert.AlertType.ERROR);
            }
        });

        Button cancelBtn = createSecondaryButton("Cancel", this::showDashboard);

        buttonBox.getChildren().addAll(addBtn, cancelBtn);

        form.getChildren().addAll(title, eventNameField, eventTypeField, venueField, capacityField, buttonBox);
        showCard(form);
    }

    public void showEventsList() {
        VBox listView = new VBox(20);
        listView.setPadding(new Insets(30));
        listView.setStyle("-fx-background-color: white;");

        Label title = new Label("Events");
        title.setStyle("-fx-font-size: 24px; -fx-font-weight: bold; -fx-text-fill: #333;");

        Button addEventBtn = createStyledButton("+ Add Event", this::showAddEventForm);
        addEventBtn.setPrefWidth(150);

        VBox cards = new VBox(12);
        cards.setPadding(new Insets(10));

        for (Event event : eventSystem.getAllEvents()) {
            VBox card = new VBox(6);
            card.setStyle("-fx-background-color: #f8f9fa; -fx-background-radius: 8; -fx-padding: 14; -fx-border-color: #e0e0e0; -fx-border-radius: 8;");

            // Hover lift + scale
            card.setOnMouseEntered(e -> {
                liftOnHover(card, true);
                javafx.animation.ScaleTransition st = new javafx.animation.ScaleTransition(javafx.util.Duration.millis(120), card);
                st.setToX(1.01);
                st.setToY(1.01);
                st.play();
            });
            card.setOnMouseExited(e -> {
                liftOnHover(card, false);
                javafx.animation.ScaleTransition st = new javafx.animation.ScaleTransition(javafx.util.Duration.millis(120), card);
                st.setToX(1.0);
                st.setToY(1.0);
                st.play();
            });

            Label name = new Label(event.getEventName());
            name.setStyle("-fx-font-size: 16px; -fx-font-weight: bold; -fx-text-fill: #333;");

            Label info = new Label("Type: " + event.getEventType().toUpperCase() + "   •   Venue: " + event.getVenue() + "   •   Capacity: " + event.getCapacity());
            info.setStyle("-fx-font-size: 12px; -fx-text-fill: #666;");

            card.getChildren().addAll(name, info);
            cards.getChildren().add(card);
        }

        ScrollPane scroll = new ScrollPane(cards);
        scroll.setFitToWidth(true);
        VBox.setVgrow(scroll, Priority.ALWAYS);

        Button backBtn = createSecondaryButton("Back to Dashboard", this::showDashboard);

        listView.getChildren().addAll(title, addEventBtn, scroll, backBtn);
        showCard(listView);
    }

    public static class EventRow {
        public String name;
        public String type;
        public String venue;
        public int capacity;

        public EventRow(String name, String type, String venue, int capacity) {
            this.name = name;
            this.type = type;
            this.venue = venue;
            this.capacity = capacity;
        }
    }

    public void showManageRegistrations() {
        VBox panel = new VBox(20);
        panel.setPadding(new Insets(30));
        panel.setStyle("-fx-background-color: white;");

        Label title = new Label("Manage Registrations");
        title.setStyle("-fx-font-size: 24px; -fx-font-weight: bold; -fx-text-fill: #333;");

        TextField searchField = createStyledTextField("Search by name, ID or event");

        TableView<RegRow> table = new TableView<>();

        TableColumn<RegRow, String> eventCol = new TableColumn<>("Event");
        eventCol.setCellValueFactory(c -> new javafx.beans.property.SimpleStringProperty(c.getValue().eventName));
        eventCol.setPrefWidth(180);

        TableColumn<RegRow, String> idCol = new TableColumn<>("Student ID");
        idCol.setCellValueFactory(c -> new javafx.beans.property.SimpleStringProperty(c.getValue().studentId));
        idCol.setPrefWidth(120);

        TableColumn<RegRow, String> nameCol = new TableColumn<>("Name");
        nameCol.setCellValueFactory(c -> new javafx.beans.property.SimpleStringProperty(c.getValue().studentName));
        nameCol.setPrefWidth(150);

        TableColumn<RegRow, String> deptCol = new TableColumn<>("Department");
        deptCol.setCellValueFactory(c -> new javafx.beans.property.SimpleStringProperty(c.getValue().department));
        deptCol.setPrefWidth(120);

        TableColumn<RegRow, String> emailCol = new TableColumn<>("Email");
        emailCol.setCellValueFactory(c -> new javafx.beans.property.SimpleStringProperty(c.getValue().email));
        emailCol.setPrefWidth(180);

        TableColumn<RegRow, String> actionCol = new TableColumn<>("Action");
        actionCol.setCellFactory(col -> new javafx.scene.control.TableCell<>() {
            private final Button btn = createSecondaryButton("Remove", () -> {
                RegRow row = getTableView().getItems().get(getIndex());
                if (eventSystem.removeRegistration(row.eventName, row.studentId)) {
                    getTableView().getItems().remove(row);
                }
            });
            @Override
            protected void updateItem(String item, boolean empty) {
                super.updateItem(item, empty);
                if (empty) {
                    setGraphic(null);
                } else {
                    setGraphic(btn);
                }
            }
        });
        actionCol.setPrefWidth(100);

        table.getColumns().addAll(eventCol, idCol, nameCol, deptCol, emailCol, actionCol);

        // Populate and enable simple search filter
        java.util.List<com.collegeems.EventManagementSystem.RegistrationEntry> entries = eventSystem.getRegistrationEntries();
        for (var e : entries) {
            table.getItems().add(new RegRow(e.getEventName(), e.getStudentId(), e.getStudentName(), e.getDepartment(), e.getEmail()));
        }

        searchField.textProperty().addListener((obs, old, val) -> {
            table.getItems().setAll(entries.stream()
                    .filter(e -> e.getEventName().toLowerCase().contains(val.toLowerCase())
                            || e.getStudentId().toLowerCase().contains(val.toLowerCase())
                            || e.getStudentName().toLowerCase().contains(val.toLowerCase()))
                    .map(e -> new RegRow(e.getEventName(), e.getStudentId(), e.getStudentName(), e.getDepartment(), e.getEmail()))
                    .toList());
        });

        VBox.setVgrow(table, Priority.ALWAYS);

        Button backBtn = createSecondaryButton("Back to Dashboard", this::showDashboard);

        panel.getChildren().addAll(title, searchField, table, backBtn);
        showCard(panel);
    }

    public static class RegRow {
        public String eventName;
        public String studentId;
        public String studentName;
        public String department;
        public String email;

        public RegRow(String eventName, String studentId, String studentName, String department, String email) {
            this.eventName = eventName;
            this.studentId = studentId;
            this.studentName = studentName;
            this.department = department;
            this.email = email;
        }
    }
}
