package ru.kpfu.itis.mukminov.fx.chat;


import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;
import ru.kpfu.itis.mukminov.fx.chat.view.BaseView;
import ru.kpfu.itis.mukminov.fx.chat.view.ChatView;
import ru.kpfu.itis.mukminov.fx.chat.view.StartView;

public class ChatApplication extends Application {
    private BorderPane root;
    private StartView startView;
    private ChatView chatView;


    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage) throws Exception {
        stage.setTitle("Chat");
        stage.setOnCloseRequest(event -> System.exit(0));
        BaseView.setChatApplication(this);

        startView = new StartView();
        chatView = new ChatView();


        root = new BorderPane();

        Scene scene = new Scene(root, 400, 400);
        stage.setScene(scene);
        stage.show();

        setView(startView);
    }

    public BorderPane getRoot() {
        return root;
    }

    public void setRoot(BorderPane root) {
        this.root = root;
    }

    public StartView getStartView() {
        return startView;
    }

    public void setStartView(StartView startView) {
        this.startView = startView;
    }

    public ChatView getChatView() {
        return chatView;
    }

    public void setChatView(ChatView chatView) {
        this.chatView = chatView;
    }

    public void setView(BaseView view) {
        root.setCenter(view.getView());
    }
}