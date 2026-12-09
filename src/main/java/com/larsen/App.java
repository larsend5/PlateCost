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
import javafx.beans.property.SimpleStringProperty;

public class App extends Application {
    @Override
    public void start(Stage primaryStage) {
        Kitchen kitchen = new Kitchen();

        InventoryView inventoryView = new InventoryView(kitchen);
        RecipesView recipesView = new RecipesView(kitchen);

        Label sidebarLabel = new Label("PlateCost");
        Button recipesBtn = new Button("Recipes");
        Button inventoryBtn = new Button("Inventory");
        Button settingsBtn = new Button("Settings");
        VBox leftSidebar = new VBox(20, sidebarLabel, recipesBtn, inventoryBtn, settingsBtn);
        leftSidebar.setBorder(new Border(new BorderStroke(Color.WHITE, BorderStrokeStyle.DASHED, new CornerRadii(8), new BorderWidths(2))));
        leftSidebar.setMinSize(200, 200);

        BorderPane root = new BorderPane();
        root.setLeft(leftSidebar);
        root.setCenter(inventoryView);

        inventoryBtn.setOnAction(e -> root.setCenter(inventoryView));
        recipesBtn.setOnAction(e -> root.setCenter(recipesView));

        Scene scene = new Scene(root, 950, 550);
        primaryStage.setTitle("Plate Cost");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch();
    }

}
