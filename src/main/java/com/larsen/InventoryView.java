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

class InventoryView extends VBox {
    public InventoryView(Kitchen kitchen) {
        super(15);
        setPadding(new Insets(15));

        Label title = new Label("Inventory");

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
        HBox inputRow = new HBox(20, nameField, priceField, quantityField, unitField, addBtn);
        inputRow.setBorder(new Border(new BorderStroke(Color.WHITE, BorderStrokeStyle.DASHED, new CornerRadii(8), new BorderWidths(2))));
        inputRow.setPadding(new Insets(5));

        Label errorLabel = new Label();
        errorLabel.setTextFill(Color.RED);

        TableView<Ingredient> table = new TableView<>();
        TableColumn<Ingredient, String> nameCol = new TableColumn<>("Name");
        TableColumn<Ingredient, String> priceCol = new TableColumn<>("Price");
        TableColumn<Ingredient, String> packageCol = new TableColumn<>("Package");
        TableColumn<Ingredient, String> costCol = new TableColumn<>("Cost per unit");

        nameCol.setCellValueFactory(cell -> new SimpleStringProperty(cell.getValue().getName()));
        priceCol.setCellValueFactory(cell -> new SimpleStringProperty(String.format("$%.2f", cell.getValue().getPurchasePrice())));
        packageCol.setCellValueFactory(cell -> new SimpleStringProperty(cell.getValue().getPackageQty() + " " + cell.getValue().getUnitLabel()));
        costCol.setCellValueFactory(cell -> new SimpleStringProperty(String.format("$%.2f / %s", cell.getValue().getCostPerUnit(), cell.getValue().getUnitLabel())));

        table.getColumns().addAll(nameCol, priceCol, packageCol, costCol);

        Button removeBtn = new Button("Remove");
        Button updatePriceBtn = new Button("Update price");
        HBox bottomRow = new HBox(10, updatePriceBtn, removeBtn);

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

        getChildren().addAll(title, inputRow, errorLabel, table, bottomRow);
    }
}
