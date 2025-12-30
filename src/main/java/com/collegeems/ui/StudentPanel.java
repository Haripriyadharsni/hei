package com.collegeems.ui;

import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import com.collegeems.EventManagementSystem;

public class StudentPanel extends CardPane {

    public StudentPanel(EventManagementSystem eventSystem, StackPane contentArea) {
        super(eventSystem, contentArea);
        showAvailableEvents();
    }

    public void showAvailableEvents() {
        VBox panel = new VBox(20);
        panel.setPadding(new Insets(30));
        panel.setStyle("-fx-background-color: white;");

        Label title = new Label("Available Events");
        title.setStyle("-fx-font-size: 24px; -fx-font-weight: bold; -fx-text-fill: #333;");

        VBox eventsContainer = new VBox(15);
        eventsContainer.setPadding(new Insets(15));

        for (var event : eventSystem.getAllEvents()) {
            VBox eventCard = createEventCard(event.getEventName(), event.getEventType(), 
                    event.getVenue(), event.getCapacity());
            eventsContainer.getChildren().add(eventCard);
        }

        ScrollPane scrollPane = new ScrollPane(eventsContainer);
        scrollPane.setFitToWidth(true);
        scrollPane.setStyle("-fx-control-inner-background: white;");

        VBox.setVgrow(scrollPane, Priority.ALWAYS);

        panel.getChildren().addAll(title, scrollPane);
        showCard(panel);
    }

    private VBox createEventCard(String eventName, String type, String venue, int capacity) {
        VBox card = new VBox(10);
        card.setStyle("-fx-background-color: #f8f9fa; -fx-background-radius: 8; -fx-padding: 15; " +
                "-fx-border-color: #e0e0e0; -fx-border-radius: 8;");
        card.setPrefHeight(120);

        // Hover lift + subtle scale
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

        HBox header = new HBox(10);

        Label nameLabel = new Label(eventName);
        nameLabel.setStyle("-fx-font-size: 16px; -fx-font-weight: bold; -fx-text-fill: #333;");

        Label typeLabel = new Label(type.toUpperCase());
        typeLabel.setStyle("-fx-font-size: 10px; -fx-padding: 4 8; -fx-background-color: #06beb6; " +
                "-fx-text-fill: white; -fx-background-radius: 3;");

        header.getChildren().addAll(nameLabel, typeLabel);

        Label venueLabel = new Label("📍 " + venue);
        venueLabel.setStyle("-fx-font-size: 12px; -fx-text-fill: #666;");

        Label capacityLabel = new Label("👥 Capacity: " + capacity);
        capacityLabel.setStyle("-fx-font-size: 12px; -fx-text-fill: #666;");

        Button registerBtn = createStyledButton("Register", () ->
                showRegistrationForm());
        registerBtn.setPrefWidth(100);

        HBox bottomBox = new HBox(10);
        bottomBox.getChildren().addAll(venueLabel, capacityLabel);

        card.getChildren().addAll(header, bottomBox, registerBtn);

        return card;
    }

    public void showRegistrationForm() {
        VBox form = new VBox(15);
        form.setPadding(new Insets(30));
        form.setStyle("-fx-background-color: white;");

        Label title = new Label("Register for Event");
        title.setStyle("-fx-font-size: 24px; -fx-font-weight: bold; -fx-text-fill: #333;");

        TextField studentIdField = createStyledTextField("Student ID");
        TextField nameField = createStyledTextField("Full Name");
        TextField departmentField = createStyledTextField("Department");
        TextField emailField = createStyledTextField("Email");

        ComboBox<String> eventCombo = createStyledComboBox();
        eventCombo.getItems().clear();
        for (var event : eventSystem.getAllEvents()) {
            eventCombo.getItems().add(event.getEventName());
        }
        if (!eventCombo.getItems().isEmpty()) {
            eventCombo.setValue(eventCombo.getItems().get(0));
        }

        HBox buttonBox = new HBox(10);
        Button registerBtn = createStyledButton("Register", () -> {
            if (studentIdField.getText().isEmpty() || nameField.getText().isEmpty()) {
                showAlert("Error", "Please fill all fields!", Alert.AlertType.ERROR);
                return;
            }

            if (eventSystem.registerStudent(studentIdField.getText(), nameField.getText(),
                    departmentField.getText(), emailField.getText(), eventCombo.getValue())) {
                showAlert("Success", "Registration successful!", Alert.AlertType.INFORMATION);
                showAvailableEvents();
            } else {
                showAlert("Error", "Registration failed! Event might be full.", Alert.AlertType.ERROR);
            }
        });

        Button cancelBtn = createSecondaryButton("Cancel", this::showAvailableEvents);
        buttonBox.getChildren().addAll(registerBtn, cancelBtn);

        form.getChildren().addAll(title, studentIdField, nameField, departmentField, emailField, 
                new Label("Select Event:"), eventCombo, buttonBox);
        showCard(form);
    }

    public void showMyEvents() {
        VBox panel = new VBox(20);
        panel.setPadding(new Insets(30));
        panel.setStyle("-fx-background-color: white;");

        Label title = new Label("My Registrations");
        title.setStyle("-fx-font-size: 24px; -fx-font-weight: bold; -fx-text-fill: #333;");

        VBox eventsContainer = new VBox(15);
        var registrations = eventSystem.getAllRegistrations();

        if (registrations.isEmpty()) {
            Label noDataLabel = new Label("No registrations yet.");
            noDataLabel.setStyle("-fx-font-size: 14px; -fx-text-fill: #999;");
            eventsContainer.getChildren().add(noDataLabel);
        } else {
            for (var reg : registrations) {
                VBox card = new VBox(8);
                card.setStyle("-fx-background-color: #f0f7ff; -fx-background-radius: 8; -fx-padding: 15;");

                Label eventLabel = new Label(reg.getKey());
                eventLabel.setStyle("-fx-font-size: 14px; -fx-font-weight: bold; -fx-text-fill: #333;");

                Label countLabel = new Label("Registered students: " + reg.getValue().size());
                countLabel.setStyle("-fx-font-size: 12px; -fx-text-fill: #666;");

                card.getChildren().addAll(eventLabel, countLabel);
                eventsContainer.getChildren().add(card);
            }
        }

        Button backBtn = createSecondaryButton("Back", this::showAvailableEvents);

        panel.getChildren().addAll(title, new ScrollPane(eventsContainer), backBtn);
        showCard(panel);
    }
}
