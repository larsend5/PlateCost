package com.larsen;
import javafx.scene.control.TextField;
import java.util.ArrayList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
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
    private final Kitchen kitchen;
    private final Label nameLabel = new Label();
    private final ListView<Recipe> listView = new ListView<>();
    private final TableView<RecipeLine> table = new TableView<>();
    private final Label yieldLabel = new Label();
    private final Label totalLabel = new Label();
    private final Label errorLabel = new Label();
    private final ComboBox<MenuComponent> componentBox = new ComboBox<>();
    private final TextField amountField = new TextField();
    private final Label unitLabel = new Label();

    public RecipesView(Kitchen kitchen) {
        super(15);
        setPadding(new Insets(15));
        this.kitchen = kitchen;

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

        listView.getItems().addAll(kitchen.getRecipes());
        listView.setPrefWidth(200);
        listView.setPlaceholder(new Label("No recipes yet"));

        table.getColumns().addAll(itemCol, amountCol, costCol);
        table.setPlaceholder(new Label("No lines in this recipe"));

        componentBox.setPromptText("Ingredient or recipe");
        componentBox.setPrefWidth(180);
        amountField.setPromptText("Amount");
        amountField.setPrefWidth(80);
        unitLabel.setMinWidth(50);
        Button addLineBtn = new Button("Add line");
        HBox addLineRow = new HBox(10, componentBox, amountField, unitLabel, addLineBtn);
        addLineRow.setAlignment(Pos.CENTER_LEFT);

        VBox information = new VBox(10, nameLabel, yieldLabel, table, addLineRow, totalLabel);
        VBox.setVgrow(table, Priority.ALWAYS);

        HBox main = new HBox(15, listView, information);
        HBox.setHgrow(information, Priority.ALWAYS);
        VBox.setVgrow(main, Priority.ALWAYS);

        listView.setOnMouseClicked(e -> { showRecipe(listView.getSelectionModel().getSelectedItem()); });

        componentBox.setOnAction(e -> {
            MenuComponent chosen = componentBox.getValue();
            if (chosen == null) { unitLabel.setText(""); }
            else { unitLabel.setText(chosen.getUnitLabel()); }
        });

        addLineBtn.setOnAction(e -> {
            Recipe recipe = listView.getSelectionModel().getSelectedItem();
            MenuComponent component = componentBox.getValue();

            if (recipe == null) { errorLabel.setText("Select a recipe first"); return; }
            if (component == null) { errorLabel.setText("Pick an igredient or recipe"); return; }
            if (component == recipe) { errorLabel.setText("A recipe cant contain itself"); return; }

            try {
                double amount = Double.parseDouble(amountField.getText().trim());
                recipe.addLine(component, amount);
                showRecipe(recipe);
                amountField.clear();
                errorLabel.setText("");
            } catch (NumberFormatException error) {
                errorLabel.setText("Amount must be a number");
            } catch (IllegalArgumentException error) {
                errorLabel.setText(error.getMessage());
            }
        });

        getChildren().addAll(title, information, formRow, errorLabel);
        refreshChoices();
        listView.getSelectionModel().selectFirst();
        showRecipe(listView.getSelectionModel().getSelectedItem());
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

    private void refreshChoices() {
        componentBox.getItems().setAll(kitchen.getIngredients());
        componentBox.getItems().addAll(kitchen.getRecipes());
        componentBox.setValue(null);
        unitLabel.setText("");
    }

    public void refresh() {
        refreshChoices();
        showRecipe(listView.getSelectionModel().getSelectedItem());
        table.refresh();
    }
}
