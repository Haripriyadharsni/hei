package com.collegeems.ui;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.stage.Stage;
import com.collegeems.EventManagementSystem;
import com.collegeems.model.Event;
import com.collegeems.model.Student;

public class MainApplication extends Application {
    private EventManagementSystem eventSystem;
    private Stage primaryStage;
    private CardPane currentCard;

    @Override
    public void start(Stage stage) throws Exception {
        primaryStage = stage;
        eventSystem = new EventManagementSystem();

        primaryStage.setTitle("College Event Management System");
        primaryStage.setWidth(1000);
        primaryStage.setHeight(700);
        primaryStage.setMinWidth(900);
        primaryStage.setMinHeight(600);

        showLandingPage();

        primaryStage.show();
    }

    private void showLoginScreen() {
        BorderPane root = new BorderPane();
        root.setStyle("-fx-background-color: linear-gradient(to bottom, #06beb6 0%, #48b1bf 100%);");

        VBox centerVBox = new VBox(20);
        centerVBox.setStyle("-fx-alignment: center;");
        centerVBox.setPadding(new Insets(50));

        // Header
        Label title = new Label("Event Management");
        title.setStyle("-fx-font-size: 48px; -fx-font-weight: bold; -fx-text-fill: white;");

        Label subtitle = new Label("Manage your college events efficiently");
        subtitle.setStyle("-fx-font-size: 16px; -fx-text-fill: rgba(255,255,255,0.8);");

        // Login Card
        VBox loginCard = createLoginCard();

        centerVBox.getChildren().addAll(title, subtitle, loginCard);
        root.setCenter(centerVBox);

        Scene scene = new Scene(root);
        primaryStage.setScene(scene);
    }

    // New Landing Page
    private void showLandingPage() {
        BorderPane root = new BorderPane();
        root.setStyle("-fx-background-color: linear-gradient(to bottom, #06beb6 0%, #48b1bf 100%);");

        VBox centerVBox = new VBox(20);
        centerVBox.setStyle("-fx-alignment: center;");
        centerVBox.setPadding(new Insets(50));

        Label title = new Label("College Event Management System");
        title.setStyle("-fx-font-size: 42px; -fx-font-weight: bold; -fx-text-fill: white;");

        Label subtitle = new Label("Organize, register, and manage participants easily");
        subtitle.setStyle("-fx-font-size: 16px; -fx-text-fill: rgba(255,255,255,0.85);");

        HBox buttons = new HBox(15);
        buttons.setStyle("-fx-alignment: center;");

        Button addEventBtn = createLandingButton("Add Event", () -> {
            TextInputDialog dlg = new TextInputDialog();
            dlg.setHeaderText(null);
            dlg.setTitle("Admin Login");
            dlg.setContentText("Enter admin password:");
            dlg.getEditor().setPromptText("admin123");
            dlg.showAndWait().ifPresent(pw -> {
                if ("admin123".equals(pw)) {
                    showMainDashboard("Admin");
                    ((AdminPanel) currentCard).showAddEventForm();
                } else {
                    showAlert("Invalid Credentials", "Incorrect admin password");
                }
            });
        });

        Button registerBtn = createLandingButton("Register Student", () -> {
            showMainDashboard("Student");
            ((StudentPanel) currentCard).showRegistrationForm();
        });

        Button participantsBtn = createLandingButton("Show Participants", () -> {
            TextInputDialog dlg = new TextInputDialog();
            dlg.setHeaderText(null);
            dlg.setTitle("Organizer Login");
            dlg.setContentText("Enter organizer password:");
            dlg.getEditor().setPromptText("organizer123");
            dlg.showAndWait().ifPresent(pw -> {
                if ("organizer123".equals(pw)) {
                    showMainDashboard("Organizer");
                    ((OrganizerPanel) currentCard).showParticipantsList();
                } else {
                    showAlert("Invalid Credentials", "Incorrect organizer password");
                }
            });
        });

        Button exitBtn = createLandingButton("Exit", () -> primaryStage.close());

        buttons.getChildren().addAll(addEventBtn, registerBtn, participantsBtn, exitBtn);

        VBox content = new VBox(25);
        content.setStyle("-fx-alignment: center;");
        content.getChildren().addAll(title, subtitle, buttons);

        root.setCenter(content);

        Scene scene = new Scene(root);
        primaryStage.setScene(scene);

        // Intro animations
        title.setOpacity(0);
        subtitle.setOpacity(0);
        javafx.animation.FadeTransition ft1 = new javafx.animation.FadeTransition(javafx.util.Duration.millis(350), title);
        ft1.setFromValue(0);
        ft1.setToValue(1);
        title.setTranslateY(10);
        javafx.animation.TranslateTransition tt1 = new javafx.animation.TranslateTransition(javafx.util.Duration.millis(350), title);
        tt1.setFromY(10);
        tt1.setToY(0);

        javafx.animation.FadeTransition ft2 = new javafx.animation.FadeTransition(javafx.util.Duration.millis(350), subtitle);
        ft2.setFromValue(0);
        ft2.setToValue(1);
        subtitle.setTranslateY(10);
        javafx.animation.TranslateTransition tt2 = new javafx.animation.TranslateTransition(javafx.util.Duration.millis(350), subtitle);
        tt2.setFromY(10);
        tt2.setToY(0);
        tt2.setDelay(javafx.util.Duration.millis(120));
        ft2.setDelay(javafx.util.Duration.millis(120));

        // Stagger buttons
        int delay = 250;
        for (javafx.scene.Node node : buttons.getChildren()) {
            node.setOpacity(0);
            javafx.animation.FadeTransition f = new javafx.animation.FadeTransition(javafx.util.Duration.millis(280), node);
            f.setFromValue(0);
            f.setToValue(1);
            javafx.animation.TranslateTransition t = new javafx.animation.TranslateTransition(javafx.util.Duration.millis(280), node);
            t.setFromY(12);
            t.setToY(0);
            f.setDelay(javafx.util.Duration.millis(delay));
            t.setDelay(javafx.util.Duration.millis(delay));
            delay += 90;
            f.play();
            t.play();
        }
        ft1.play(); tt1.play();
        ft2.play(); tt2.play();
    }

    private Button createLandingButton(String text, Runnable action) {
        Button btn = new Button(text);
        btn.setPrefWidth(200);
        btn.setPrefHeight(48);
        btn.setStyle("-fx-font-size: 15px; -fx-font-weight: bold; -fx-text-fill: white; " +
                "-fx-background-color: rgba(255,255,255,0.25); -fx-background-radius: 8; -fx-cursor: hand;");
        btn.setOnAction(e -> action.run());
        btn.setOnMouseEntered(e -> btn.setStyle(btn.getStyle().replace("0.25", "0.35")));
        btn.setOnMouseExited(e -> btn.setStyle(btn.getStyle().replace("0.35", "0.25")));
        return btn;
    }

    private VBox createLoginCard() {
        VBox card = new VBox(15);
        card.setStyle("-fx-background-color: white; -fx-background-radius: 15; -fx-padding: 30;");
        card.setPrefWidth(350);
        card.setStyle(card.getStyle() + "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.3), 10, 0.5, 0, 5);");

        Label heading = new Label("Login");
        heading.setStyle("-fx-font-size: 24px; -fx-font-weight: bold; -fx-text-fill: #333;");

        // Role Selection
        Label roleLabel = new Label("Select Role:");
        roleLabel.setStyle("-fx-font-size: 14px; -fx-text-fill: #666;");

        ComboBox<String> roleCombo = new ComboBox<>();
        roleCombo.getItems().addAll("Admin", "Student", "Organizer");
        roleCombo.setValue("Student");
        roleCombo.setStyle("-fx-font-size: 13px; -fx-padding: 8;");
        roleCombo.setPrefWidth(300);

        // Password Field (for Admin & Organizer)
        Label passwordLabel = new Label("Password:");
        passwordLabel.setStyle("-fx-font-size: 14px; -fx-text-fill: #666;");

        PasswordField passwordField = new PasswordField();
        passwordField.setPromptText("Enter password");
        passwordField.setStyle("-fx-font-size: 13px; -fx-padding: 10; -fx-border-radius: 5; -fx-border-color: #ddd;");
        passwordField.setPrefHeight(40);

        // Login Button
        Button loginBtn = new Button("Login");
        loginBtn.setPrefWidth(300);
        loginBtn.setPrefHeight(40);
        loginBtn.setStyle("-fx-font-size: 14px; -fx-font-weight: bold; -fx-text-fill: white; " +
            "-fx-background-color: linear-gradient(to right, #06beb6, #48b1bf); -fx-cursor: hand; " +
                "-fx-background-radius: 5;");

        loginBtn.setOnAction(e -> {
            String role = roleCombo.getValue();
            String password = passwordField.getText();

            if (role.equals("Admin") && password.equals("admin123")) {
                showMainDashboard("Admin");
            } else if (role.equals("Organizer") && password.equals("organizer123")) {
                showMainDashboard("Organizer");
            } else if (role.equals("Student")) {
                showMainDashboard("Student");
            } else {
                showAlert("Invalid Credentials", "Incorrect password for " + role);
            }
        });

        // Visibility toggle
        roleCombo.setOnAction(e -> {
            passwordField.setVisible(!roleCombo.getValue().equals("Student"));
            passwordLabel.setVisible(!roleCombo.getValue().equals("Student"));
        });

        card.getChildren().addAll(heading, roleLabel, roleCombo, passwordLabel, passwordField, loginBtn);
        return card;
    }

    private void showMainDashboard(String role) {
        BorderPane root = new BorderPane();
        root.setStyle("-fx-background-color: #f5f5f5;");

        // Sidebar
        VBox sidebar = createSidebar(role);
        root.setLeft(sidebar);

        // Content area
        StackPane contentArea = new StackPane();
        contentArea.setStyle("-fx-background-color: white;");
        root.setCenter(contentArea);

        // Show appropriate card based on role
        if (role.equals("Admin")) {
            currentCard = new AdminPanel(eventSystem, contentArea);
        } else if (role.equals("Student")) {
            currentCard = new StudentPanel(eventSystem, contentArea);
        } else {
            currentCard = new OrganizerPanel(eventSystem, contentArea);
        }

        currentCard.show();

        Scene scene = new Scene(root);
        primaryStage.setScene(scene);
    }

    private VBox createSidebar(String role) {
        VBox sidebar = new VBox();
        sidebar.setStyle("-fx-background-color: linear-gradient(to bottom, #06beb6, #48b1bf); -fx-padding: 20;");
        sidebar.setPrefWidth(250);

        // Slide-in animation
        sidebar.setTranslateX(-260);
        javafx.animation.TranslateTransition slide = new javafx.animation.TranslateTransition(javafx.util.Duration.millis(280), sidebar);
        slide.setFromX(-260);
        slide.setToX(0);
        slide.play();

        // Logo/Title
        Label title = new Label("CEMS");
        title.setStyle("-fx-font-size: 28px; -fx-font-weight: bold; -fx-text-fill: white;");

        Label roleLabel = new Label(role.toUpperCase());
        roleLabel.setStyle("-fx-font-size: 12px; -fx-text-fill: rgba(255,255,255,0.7);");

        VBox headerBox = new VBox(5);
        headerBox.getChildren().addAll(title, roleLabel);
        headerBox.setPadding(new Insets(0, 0, 30, 0));

        Separator separator = new Separator();
        separator.setStyle("-fx-text-fill: rgba(255,255,255,0.2);");

        VBox menuBox = new VBox(10);
        menuBox.setPadding(new Insets(20, 0, 0, 0));

        if (role.equals("Admin")) {
            menuBox.getChildren().addAll(
                createMenuButton("Add Event", () -> {
                    if (currentCard instanceof AdminPanel) {
                        ((AdminPanel) currentCard).showAddEventForm();
                    }
                }),
                createMenuButton("View Events", () -> {
                    if (currentCard instanceof AdminPanel) {
                        ((AdminPanel) currentCard).showEventsList();
                    }
                }),
                createMenuButton("Dashboard", () -> {
                    if (currentCard instanceof AdminPanel) {
                        ((AdminPanel) currentCard).showDashboard();
                    }
                })
            );
        } else if (role.equals("Student")) {
            menuBox.getChildren().addAll(
                createMenuButton("Register", () -> {
                    if (currentCard instanceof StudentPanel) {
                        ((StudentPanel) currentCard).showRegistrationForm();
                    }
                }),
                createMenuButton("My Events", () -> {
                    if (currentCard instanceof StudentPanel) {
                        ((StudentPanel) currentCard).showMyEvents();
                    }
                }),
                createMenuButton("Available", () -> {
                    if (currentCard instanceof StudentPanel) {
                        ((StudentPanel) currentCard).showAvailableEvents();
                    }
                })
            );
        } else {
            menuBox.getChildren().addAll(
                createMenuButton("Participants", () -> {
                    if (currentCard instanceof OrganizerPanel) {
                        ((OrganizerPanel) currentCard).showParticipantsList();
                    }
                }),
                createMenuButton("Statistics", () -> {
                    if (currentCard instanceof OrganizerPanel) {
                        ((OrganizerPanel) currentCard).showStatistics();
                    }
                }),
                createMenuButton("All Events", () -> {
                    if (currentCard instanceof OrganizerPanel) {
                        ((OrganizerPanel) currentCard).showAllEvents();
                    }
                })
            );
        }

        VBox spacer = new VBox();
        VBox.setVgrow(spacer, Priority.ALWAYS);

        Button logoutBtn = createMenuButton("Logout", this::showLoginScreen);
        logoutBtn.setStyle(logoutBtn.getStyle() + "-fx-text-fill: #ff6b6b;");

        sidebar.getChildren().addAll(headerBox, separator, menuBox, spacer, logoutBtn);
        return sidebar;
    }

    private Button createMenuButton(String text, Runnable action) {
        Button btn = new Button(text);
        btn.setPrefWidth(210);
        btn.setPrefHeight(40);
        btn.setStyle("-fx-font-size: 13px; -fx-text-fill: white; -fx-background-color: rgba(255,255,255,0.2); " +
                "-fx-border-radius: 5; -fx-background-radius: 5; -fx-cursor: hand;");
        btn.setOnAction(e -> action.run());

        // Hover scale + tint
        btn.setOnMouseEntered(e -> {
            btn.setStyle(btn.getStyle().replace("0.2", "0.3"));
            javafx.animation.ScaleTransition st = new javafx.animation.ScaleTransition(javafx.util.Duration.millis(120), btn);
            st.setToX(1.03);
            st.setToY(1.03);
            st.play();
        });
        btn.setOnMouseExited(e -> {
            btn.setStyle(btn.getStyle().replace("0.3", "0.2"));
            javafx.animation.ScaleTransition st = new javafx.animation.ScaleTransition(javafx.util.Duration.millis(120), btn);
            st.setToX(1.0);
            st.setToY(1.0);
            st.play();
        });

        return btn;
    }

    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
