package JAVA.IHM.BIBLIOTHEQUE;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;
public class App extends Application
{
    @Override
    public void start(Stage primaryStage) throws Exception {
 
        Scene MonPremier = new Scene(new MainView(2.0));


        primaryStage.setScene(MonPremier);
        primaryStage.setTitle("Experience");
        primaryStage.show();
    }
    public static void main(String[] args )
    {
        launch(args);
    }
}
