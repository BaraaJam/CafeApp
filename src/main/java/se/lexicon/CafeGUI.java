package se.lexicon;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.scene.layout.HBox;
import javafx.scene.control.Button;
import javafx.scene.layout.FlowPane;

public class CafeGUI extends Application {

    @Override
    public void start(Stage primaryStage) throws Exception {
        final Order[] currentOrder = {null};

        VBox rootLayout = new VBox();
        rootLayout.setSpacing(15);
        rootLayout.setPadding(new Insets(15,15, 15,15));

        Label titleLabel = new Label("Welcome to the Lexicon Café System!");
        Label firstNameLabel = new Label("First Name: ");
        TextField firstNameField = new TextField();

        Label latNameLabel = new Label("Last Name: ");
        TextField lastNameField = new TextField();

        CheckBox loyaltyCheckBox = new CheckBox("Loyalty member? ");

        FlowPane menuButtonPane = new FlowPane();
        menuButtonPane.setHgap(10);
        menuButtonPane.setVgap(10);

        Label quantityLabel = new Label("Quantity: ");
        TextField quantityField = new TextField("1");
        quantityField.setPrefWidth(50);

        Label cartLabel = new Label("Current Order Cart: ");
        TextArea cartTextArea = new TextArea();
        cartTextArea.setEditable(false);
        cartTextArea.setPrefHeight(200);

        for (int i = 0; i < CafeApp.ITEM_NAMES.length; i++) {
            String itemName = CafeApp.ITEM_NAMES[i];
            double itemPrice = CafeApp.ITEM_PRICES[i];

            Button itemButton = new Button(itemName + "\n" + itemPrice + " SEK");
            itemButton.setPrefSize(120, 50);

            itemButton.setOnAction(e -> {
                if (currentOrder[0] == null){
                    String fName = firstNameField.getText();
                    String lName = lastNameField.getText();
                    boolean isMember = loyaltyCheckBox.isSelected();

                    currentOrder[0] = new Order(fName, lName, isMember);
                }

                int quantity = Integer.parseInt(quantityField.getText());

                LineItem newItem = new LineItem(itemName, itemPrice, quantity);

                currentOrder[0].addItem(newItem);

                cartTextArea.appendText(newItem.getItemName() + " x" + newItem.getUnitQuantity() + " added.\n");
            });

            menuButtonPane.getChildren().add(itemButton);

        }

        Button printReceiptButton = new Button("Finalize & Print Receipt");
        printReceiptButton.setPrefWidth(200);

        printReceiptButton.setOnAction(e -> {
            if (currentOrder[0] != null) {
                StringBuilder receipt = new StringBuilder();
                receipt.append("==============================\n");
                receipt.append("         LEXICON CAFE         \n");
                receipt.append("==============================\n");
                receipt.append("Customer: ")
                        .append(currentOrder[0].getCustomerName())
                        .append(" ")
                        .append(currentOrder[0].getCustomerLastName())
                        .append("\n");
                receipt.append("------------------------------\n");

                for (LineItem item : currentOrder[0].getItems()) {
                    receipt.append(String.format("%-11s x %d    %.2f SEK\n", item.getItemName(), item.getUnitQuantity(), item.getLineTotal()));
                }

                receipt.append("------------------------------\n");
                receipt.append(String.format("Subtotal:         %.2f SEK\n", currentOrder[0].getSubTotal()));
                receipt.append(String.format("VAT:              %.2f SEK\n", currentOrder[0].getVAT()));
                receipt.append(String.format("TOTAL:            %.2f SEK\n", currentOrder[0].getTotal()));
                receipt.append("==============================\n");

                cartTextArea.setText(receipt.toString());
                currentOrder[0] = null; // Fresh order slate
            }
        });

        HBox firstNameRow = new HBox();
        firstNameRow.setSpacing(10);
        firstNameRow.getChildren().addAll(firstNameLabel, firstNameField);

        HBox lastNameRow = new HBox();
        lastNameRow.setSpacing(10);
        lastNameRow.getChildren().addAll(latNameLabel, lastNameField);

        HBox loyaltyCheckBoxRow = new HBox();
        loyaltyCheckBoxRow.setSpacing(10);
        loyaltyCheckBoxRow.getChildren().addAll(loyaltyCheckBox);

        HBox quantityRow = new HBox(10);
        quantityRow.getChildren().addAll(quantityLabel, quantityField);

        rootLayout.getChildren().add(titleLabel);
        rootLayout.getChildren().add(firstNameRow);
        rootLayout.getChildren().add(lastNameRow);
        rootLayout.getChildren().add(loyaltyCheckBoxRow);
        rootLayout.getChildren().add(menuButtonPane);
        rootLayout.getChildren().add(quantityRow);
        rootLayout.getChildren().add(cartLabel);
        rootLayout.getChildren().add(cartTextArea);
        rootLayout.getChildren().add(printReceiptButton);


        Scene mainScene = new Scene(rootLayout, 800, 600);
        primaryStage.setTitle("Lexicon Café Management System");
        primaryStage.setScene(mainScene);
        primaryStage.show();
    }
}