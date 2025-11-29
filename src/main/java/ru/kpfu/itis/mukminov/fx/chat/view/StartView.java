package ru.kpfu.itis.mukminov.fx.chat.view;

import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;

public class StartView extends BaseView {

    private VBox root;
    private Button startButton;

    @Override
    public Parent getView() {
        if (root == null) {
            createView();
        }
        return root;
    }

    private void createView() {
        root = new VBox(15);
        root.setAlignment(Pos.CENTER);

        startButton = new Button("Старт");

        startButton.setOnAction(event -> {
            getChatApplication().setView(getChatApplication().getChatView());
        });

        root.getChildren().addAll(startButton);
    }
}
