package com.larsen;
import javafx.scene.control.TextField;
import java.util.ArrayList;
import javafx.geometry.Insets;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.beans.property.SimpleStringProperty;

class RecipesView extends VBox {
    private final Label nameLabel = new Label();
    private final ListView<Recipe> listView = new ListView<>();
    private final TableView<RecipeLine> table = new TableView<>();
    private final Label yieldLabel = new Label();
    private final Label totalLabel = new Label();

    public RecipesView(Kitchen kitchen) {
        super(15);
        setPadding(new Insets(15));

        Label title = new Label("Recipes");

        ArrayList<Recipe> recipes = kitchen.getRecipes();
        listView.getItems().addAll(kitchen.getRecipes());
        listView.setPrefWidth(200);

        TextField nameField = new TextField();
        nameField.setPromptText("Name");
        nameField.setPrefWidth(100);
        TextField quantityField = new TextField();
        quantityField.setPromptText("Quantity");
        quantityField.setPrefWidth(100);
        TextField UnitField = new TextField();
        UnitField.setPromptText("Unit");
        UnitField.setPrefWidth(100);

        Button newRecipeBtn = new Button("New recipe");
        Label errorLabel = new Label();
        errorLabel.setTextFill(Color.RED);
        HBox formRow = new HBox(15, nameField, quantityField, UnitField, newRecipeBtn);

        newRecipeBtn.setOnAction(e -> {
            try {
                String name = nameField.getText().trim();
                String strQuantity = quantityField.getText().trim();
                double quantity = Double.parseDouble(strQuantity);
                String unit = UnitField.getText().trim();

                Recipe recipe = new Recipe(name, quantity, unit);
                kitchen.addRecipe(recipe);
                listView.getItems().add(recipe);

                listView.getSelectionModel().select(recipe);
                showRecipe(recipe);

                nameField.setText("");
                quantityField.setText("");
                UnitField.setText("");
                errorLabel.setText("");
            } catch (NumberFormatException error) {
                errorLabel.setText("Quantity must be a number");
            } catch (IllegalArgumentException error) {
                errorLabel.setText(error.getMessage());
            }
        });

        TableColumn<RecipeLine, String> itemCol = new TableColumn<>("Item");
        TableColumn<RecipeLine, String> amountCol = new TableColumn<>("Amount");
        TableColumn<RecipeLine, String> costCol = new TableColumn<>("Cost");

        itemCol.setCellValueFactory(cell -> new SimpleStringProperty(cell.getValue().getMenuComponent().getName()));
        amountCol.setCellValueFactory(cell -> new SimpleStringProperty(cell.getValue().getAmount() + " " + cell.getValue().getMenuComponent().getUnitLabel()));
        costCol.setCellValueFactory(cell -> new SimpleStringProperty(String.format("$%.2f", cell.getValue().getCost())));

        table.getColumns().addAll(itemCol, amountCol, costCol);

        VBox information = new VBox(10, nameLabel, table);
        VBox.setVgrow(table, Priority.ALWAYS);

        HBox main = new HBox(15, listView, information);
        HBox.setHgrow(information, Priority.ALWAYS);
        VBox.setVgrow(main, Priority.ALWAYS);

        listView.setOnMouseClicked(e -> { showRecipe(listView.getSelectionModel().getSelectedItem()); });

        getChildren().addAll(title, information, formRow, errorLabel);
        listView.getSelectionModel().selectFirst();
    }

    private void showRecipe(Recipe recipe) {
        if (recipe == null) {
            nameLabel.setText("Select a recipe");
            table.getItems().clear();
            yieldLabel.setText("");
            totalLabel.setText("");
            return;
        }

        nameLabel.setText(recipe.getName());
        table.getItems().setAll(recipe.getLines());
        yieldLabel.setText("Makes " + recipe.getYieldQuantity() + " " + recipe.getUnitLabel());
        totalLabel.setText(String.format("Total: $%.2f ($%.2 / %s)", recipe.getTotalCost(), recipe.getCostPerUnit(), recipe.getUnitLabel()));
    }
}
