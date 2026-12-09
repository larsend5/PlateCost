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
    private final Label totalLabel = new Label("Total place cost: $0.00");

    @Override
    public void start(Stage primaryStage) {
        Kitchen kitchen = new Kitchen();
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

        TextField nameField = new TextField();
        nameField.setPromptText("Ingredient");
        nameField.setPrefWidth(100);
        TextField priceField = new TextField();
        priceField.setPromptText("package price");
        priceField.setPrefWidth(100);
        TextField unitField = new TextField();
        unitField.setPromptText("Unit");
        unitField.setPrefWidth(100);
        TextField quantityField = new TextField();
        quantityField.setPromptText("package qty");
        quantityField.setPrefWidth(100);
        Button addBtn = new Button("Add");
        Button removeBtn = new Button("Remove");
        Button updatePriceBtn = new Button("Update price");
        HBox inputRow = new HBox(20, nameField, priceField, unitField, quantityField, addBtn);
        inputRow.setBorder(new Border(new BorderStroke(Color.WHITE, BorderStrokeStyle.DASHED, new CornerRadii(8), new BorderWidths(2))));
        inputRow.setPadding(new Insets(5));

        Label errorLabel = new Label();
        errorLabel.setTextFill(Color.RED);

        TableView<Ingredient> table = new TableView<>();
        TableColumn<Ingredient, String> nameCol = new TableColumn<>("Name");
        TableColumn<Ingredient, String> priceCol = new TableColumn<>("Price");
        TableColumn<Ingredient, String> packageCol = new TableColumn<>("Package");
        TableColumn<Ingredient, String> costCol = new TableColumn<>("Cost per unit");

        addBtn.setOnAction(e -> {
            try {
                String name = nameField.getText().trim();
                String strPrice = priceField.getText().trim();
                String unit = unitField.getText().trim();
                String strQuantity = quantityField.getText().trim();

                double price = Double.parseDouble(strPrice);
                double quantity = Double.parseDouble(strQuantity);

                Ingredient ingredient = new Ingredient(name, price, quantity, unit);
                kitchen.addIngredient(ingredient);
                table.getItems().add(ingredient);

                nameField.setText("");
                priceField.setText("");
                unitField.setText("");
                quantityField.setText("");
                nameField.requestFocus();
                errorLabel.setText("");
            } catch (NumberFormatException error) {
                errorLabel.setText("Price and package quantity must be numbers");
            } catch (IllegalArgumentException error) {
                errorLabel.setText(error.getMessage());
            }

        });

        removeBtn.setOnAction(e -> {
            Ingredient selectedRow = table.getSelectionModel().getSelectedItem();
            if (selectedRow == null) { errorLabel.setText("Select an ingredient first"); }
            else {
                try {
                    kitchen.removeIngredient(selectedRow);
                    table.getItems().remove(selectedRow);
                    errorLabel.setText("");
                } catch (IllegalArgumentException error) {
                    errorLabel.setText(error.getMessage());
                }
            }
        });

        updatePriceBtn.setOnAction(e -> {
            Ingredient selectedIngredient = table.getSelectionModel().getSelectedItem();
            if (selectedIngredient == null) { errorLabel.setText("Select an ingredient first"); }
            else {
                try {
                    String strPrice = priceField.getText().trim();
                    double newPrice = Double.parseDouble(strPrice);
                    selectedIngredient.setPurchasePrice(newPrice);
                    table.refresh();
                    errorLabel.setText("");
                } catch (NumberFormatException error) {
                    errorLabel.setText("Price must be a number");
                } catch (IllegalArgumentException error) {
                    errorLabel.setText(error.getMessage());
                }
            }
        });



        nameCol.setCellValueFactory(cell -> new SimpleStringProperty(cell.getValue().getName()));
        priceCol.setCellValueFactory(cell -> new SimpleStringProperty(String.format("$%.2f", cell.getValue().getPurchasePrice())));
        packageCol.setCellValueFactory(cell -> new SimpleStringProperty(cell.getValue().getPackageQty() + " " + cell.getValue().getUnitLabel()));
        costCol.setCellValueFactory(cell -> new SimpleStringProperty(String.format("$%.2f / %s", cell.getValue().getCostPerUnit(), cell.getValue().getUnitLabel())));

        table.getColumns().addAll(nameCol, priceCol, packageCol, costCol);

        VBox center = new VBox(15, recipeRow, inputRow, new HBox(20, updatePriceBtn, removeBtn), errorLabel, table);
        VBox.setVgrow(table, Priority.ALWAYS);
        // center.setBackground(new Background(new BackgroundFill(backgroundColor, CornerRadii.EMPTY, Insets.EMPTY)));
        center.setPadding(new Insets(15));

        BorderPane root = new BorderPane();
        root.setLeft(leftSidebar);
        root.setCenter(center);

        Scene scene = new Scene(root, 950, 550);

        primaryStage.setTitle("Plate Cost");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch();
    }

}
