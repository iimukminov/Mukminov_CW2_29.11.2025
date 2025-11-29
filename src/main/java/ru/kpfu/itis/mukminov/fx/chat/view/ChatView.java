package ru.kpfu.itis.mukminov.fx.chat.view;

import javafx.scene.Parent;
import javafx.scene.control.TextArea;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.AnchorPane;
import ru.kpfu.itis.mukminov.fx.chat.service.ChatService;


public class ChatView extends BaseView {

    private AnchorPane root;
    private TextArea conversation;
    private TextArea input;

    @Override
    public Parent getView() {
        if (root == null) {
            createView();
        }
        return root;
    }

    public void append(String message) {
        if (message != null) {
            conversation.appendText(message + System.lineSeparator());
        }
    }

    private void createView() {
        root = new AnchorPane();

        conversation = new TextArea();
        conversation.setEditable(false);
        conversation.setWrapText(true);

        AnchorPane.setLeftAnchor(conversation, 10.0);
        AnchorPane.setRightAnchor(conversation, 10.0);
        AnchorPane.setTopAnchor(conversation, 10.0);

        input = new TextArea();
        input.setMaxHeight(50);

        AnchorPane.setLeftAnchor(input, 10.0);
        AnchorPane.setRightAnchor(input, 10.0);
        AnchorPane.setBottomAnchor(input, 10.0);

        input.addEventHandler(KeyEvent.KEY_PRESSED, event -> {
            if (event.getCode() == KeyCode.ENTER) {
                String message = input.getText();
                conversation.appendText("you" + ": " + message + "\n");
                if (message.startsWith("/")) {
                    if (message.equals("/quit")) {
                        getChatApplication().setView(getChatApplication().getStartView());
                    } else {
                        String answer = ChatService.makeCommand(message.substring(1));
                        conversation.appendText(answer + "\n");
                    }
                }

                input.clear();
                event.consume();
            }
        });
        root.getChildren().addAll(conversation, input);
    }


}