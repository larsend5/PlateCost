 package com.larsen;

import javafx.application.Application;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.scene.layout.*;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.control.TableView;
import javafx.scene.control.TableColumn;
import javafx.scene.paint.Color;

public class App extends Application {
    private final Label totalLabel = new Label("Total place cost: $0.00");

    @Override
    public void start(Stage primaryStage) {
        Color backgroundColor = Color.rgb(18, 18, 18);

        Label sidebarLabel = new Label("PlateCost");
        Button recipesBtn = new Button("Recipes");
        Button inventoryBtn = new Button("Inventory");
        Button settingsBtn = new Button("Settings");
        VBox leftSidebar = new VBox(20, sidebarLabel, recipesBtn, inventoryBtn, settingsBtn);
        leftSidebar.setBorder(new Border(new BorderStroke(Color.WHITE, BorderStrokeStyle.DASHED, new CornerRadii(8), new BorderWidths(2))));
        leftSidebar.setMinSize(200, 200);

        Label recipeLabel = new Label("Recipe: ");
        TextField recipeNameField = new TextField();
        recipeNameField.setPromptText("Recipe Name");
        Label recipePriceLabel = new Label("Price: ");
        HBox recipeRow = new HBox(20, recipeLabel, recipeNameField, recipePriceLabel);

        TextField ingredientField = new TextField();
        ingredientField.setPromptText("Ingredient");
        TextField costField = new TextField();
        costField.setPromptText("cost per unit");
        TextField unitsField = new TextField();
        unitsField.setPromptText("Units");
        Button addBtn = new Button("Add");
        HBox inputRow = new HBox(20, ingredientField, costField, unitsField, addBtn);
        inputRow.setBorder(new Border(new BorderStroke(Color.WHITE, BorderStrokeStyle.DASHED, new CornerRadii(8), new BorderWidths(2))));
        inputRow.setPadding(new Insets(5));

        VBox center = new VBox(15, recipeRow, inputRow);
        center.setBackground(new Background(new BackgroundFill(backgroundColor, CornerRadii.EMPTY, Insets.EMPTY)));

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
