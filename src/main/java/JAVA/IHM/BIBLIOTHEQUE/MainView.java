package JAVA.IHM.BIBLIOTHEQUE;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;

public class MainView extends VBox {

    public MainView(double Spacing){
        super(Spacing);

        ObservableList<String> mangas = FXCollections.observableArrayList("Naruto", "one piece", "boruto");
        ListView<String> affichageMangas = new ListView<> (mangas);


        Label Nom = new Label("Nom: ");
        TextField nom = new TextField();

        Label Prenom = new Label("Prenom: ");
        TextField prenom = new TextField();

        Label Email = new Label("Email: ");
        TextField email = new TextField();

        Button btn = new Button("Ajouter");

        
        this.getChildren().addAll(affichageMangas,Nom,nom,Prenom,prenom,Email,email,btn);

    }
}
