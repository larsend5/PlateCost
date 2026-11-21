package com.larsen;

import javafx.application.Application;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.scene.layout.VBox;
import javafx.scene.layout.HBox;
import javafx.scene.layout.BorderPane;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.control.TableView;
import javafx.scene.control.TableColumn;

public class App extends Application {
    private final Label totalLabel = new Label("Total place cost: $0.00");

    @Override
    public void start(Stage primaryStage) {

//         Label title = new Label("PlateCost");
//         title.setStyle("-fx-font-size: 30px; -fx-font-weight: bold");
//         title.setMaxWidth(Double.MAX_VALUE);
//         title.setAlignment(Pos.CENTER);
//
//         Label IngredientLabel = new Label("Add an Ingredient");
//
//         TextField nameField = new TextField();
//         nameField.setPromptText("Ingredient name");
//
//         TextField costField = new TextField();
//         costField.setPromptText("Cost $");
//         costField.setPrefWidth(70);
//
//         TextField quantityField = new TextField();
//         quantityField.setPromptText("Units used");
//         quantityField.setPrefWidth(70);
//
//         Button addButton = new Button("Add");
//
//         HBox inputRow = new HBox(8, IngredientLabel, nameField, costField, quantityField, addButton);
//         // inputRow.setStyle("-fx-border-color: black;");
//
//         Button removeButton = new Button("Remove Selected");
//
//         HBox bottomRow = new HBox(10, removeButton, totalLabel);

        // VBox root = new VBox(title, inputRow, bottomRow);

        Label sidebarLabel = new Label("PlateCost");
        Button recipesBtn = new Button("Recipes");
        Button inventoryBtn = new Button("Inventory");
        Button settingsBtn = new Button("Settings");

        TextField ingredientField = new TextField();
        ingredientField.setPromptText("Ingredient");
        TextField costField = new TextField();
        costField.setPromptText("cost per unit");
        TextField unitsField = new TextField();
        unitsField.setPromptText("Units");
        Button addBtn = new Button("Add");

        HBox inputRow = new HBox(20, ingredientField, costField, unitsField, addBtn);

        VBox leftSidebar = new VBox(20, sidebarLabel, recipesBtn, inventoryBtn, settingsBtn);
        VBox center = new VBox(15, inputRow);

        BorderPane root = new BorderPane();
        root.setLeft(leftSidebar);
        root.setCenter(center);

        Scene scene = new Scene(root, 800, 400);

        primaryStage.setTitle("Plate Cost");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch();
    }

}
