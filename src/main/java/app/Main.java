package app;

import javafx.application.Application;
import javafx.stage.Stage;
import view.AdminLoginView;

public class Main extends Application
{
    @Override
    public void start(Stage stage)
    {
        AdminLoginView.show(stage); // Login first
    }

    public static void main(String[] args)
    {
        launch();
    }
}
