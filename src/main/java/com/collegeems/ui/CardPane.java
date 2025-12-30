package com.collegeems.ui;

import javafx.animation.FadeTransition;
import javafx.animation.TranslateTransition;
import javafx.geometry.Insets;
import javafx.scene.Node;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.util.Duration;
import com.collegeems.EventManagementSystem;
import com.collegeems.model.Event;

public abstract class CardPane {
    protected EventManagementSystem eventSystem;
    protected StackPane contentArea;

    public CardPane(EventManagementSystem eventSystem, StackPane contentArea) {
        this.eventSystem = eventSystem;
        this.contentArea = contentArea;
    }

    public void show() {
        contentArea.getChildren().clear();
    }

    protected void showCard(Pane card) {
        contentArea.getChildren().clear();
        contentArea.getChildren().add(card);
        animateIn(card);
    }

    protected VBox createStyledCard(String title, Pane content) {
        VBox card = new VBox();
        card.setStyle("-fx-background-color: white; -fx-padding: 30;");

        Label titleLabel = new Label(title);
        titleLabel.setStyle("-fx-font-size: 24px; -fx-font-weight: bold; -fx-text-fill: #333;");

        Separator sep = new Separator();
        sep.setStyle("-fx-padding: 10;");

        VBox.setVgrow(content, Priority.ALWAYS);
        card.getChildren().addAll(titleLabel, sep, content);

        return card;
    }

    protected TextField createStyledTextField(String prompt) {
        TextField tf = new TextField();
        tf.setPromptText(prompt);
        tf.setStyle("-fx-font-size: 13px; -fx-padding: 10; -fx-border-radius: 5; " +
                "-fx-border-color: #ddd; -fx-border-width: 1;");
        tf.setPrefHeight(40);
        return tf;
    }

    protected ComboBox<String> createStyledComboBox() {
        ComboBox<String> combo = new ComboBox<>();
        combo.setStyle("-fx-font-size: 13px; -fx-padding: 10; -fx-border-radius: 5;");
        combo.setPrefHeight(40);
        return combo;
    }

    protected Button createStyledButton(String text, Runnable action) {
        Button btn = new Button(text);
        btn.setPrefHeight(40);
        btn.setStyle("-fx-font-size: 13px; -fx-font-weight: bold; -fx-text-fill: white; " +
            "-fx-background-color: linear-gradient(to right, #06beb6, #48b1bf); " +
                "-fx-border-radius: 5; -fx-cursor: hand;");
        btn.setOnAction(e -> action.run());

        btn.setOnMouseEntered(e -> {
            btn.setStyle(btn.getStyle().replace("#06beb6", "#039a91").replace("#48b1bf", "#3a95a1"));
            liftOnHover(btn, true);
        });
        btn.setOnMouseExited(e -> {
            btn.setStyle(btn.getStyle().replace("#039a91", "#06beb6").replace("#3a95a1", "#48b1bf"));
            liftOnHover(btn, false);
        });

        return btn;
    }

    protected Button createSecondaryButton(String text, Runnable action) {
        Button btn = new Button(text);
        btn.setPrefHeight(40);
        btn.setStyle("-fx-font-size: 13px; -fx-text-fill: #06beb6; " +
                "-fx-background-color: #f0f0f0; -fx-border-radius: 5; -fx-cursor: hand;");
        btn.setOnAction(e -> action.run());
        return btn;
    }

    protected void showAlert(String title, String message, Alert.AlertType type) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    // Animations
    protected void animateIn(Node node) {
        FadeTransition ft = new FadeTransition(Duration.millis(250), node);
        ft.setFromValue(0.0);
        ft.setToValue(1.0);
        ft.play();

        TranslateTransition tt = new TranslateTransition(Duration.millis(250), node);
        tt.setFromY(10);
        tt.setToY(0);
        tt.play();
    }

    protected void liftOnHover(Region region, boolean hover) {
        if (hover) {
            region.setStyle(region.getStyle() + "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.25), 8, 0.3, 0, 4);");
        } else {
            region.setStyle(region.getStyle().replace("-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.25), 8, 0.3, 0, 4);", ""));
        }
    }
}
