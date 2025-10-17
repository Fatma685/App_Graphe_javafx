package observerDessin;

import javafx.geometry.Insets;
import javafx.scene.Cursor;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Line;
import javafx.scene.shape.StrokeLineCap;
import javafx.scene.text.Text;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;


import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import model.TypeForme;

import java.util.ArrayList;
import java.util.List;


public class Palette extends VBox {
    private Circle cercleForme;
    private Line flecheForme;
    private List<Observateur> listeners = new ArrayList<>();

    public Palette() {
        setSpacing(20);
        setPadding(new Insets(20));
        setAlignment(Pos.TOP_CENTER);
        setStyle("-fx-background-color: linear-gradient(to bottom, #f9f9f9, #e0e0e0); "
               + "-fx-border-color: #ccc; -fx-border-width: 0 2px 0 0;");

        Text title = new Text("Palette");
        title.setFont(Font.font(20));
        getChildren().add(title);

    
        Button btnNoeud = new Button("● Nœud");
        btnNoeud.setPrefWidth(120);
        btnNoeud.setStyle("-fx-background-color: #d0ebff; -fx-font-size: 14px; -fx-font-weight: bold;");
        btnNoeud.setOnAction(e -> notifierSelection(TypeForme.NOEUD));

    
        Button btnFleche = new Button("➔ Flèche");
        btnFleche.setPrefWidth(120);
        btnFleche.setStyle("-fx-background-color: #e0ffe0; -fx-font-size: 14px; -fx-font-weight: bold;");
        btnFleche.setOnAction(e -> notifierSelection(TypeForme.FLECHE));

        getChildren().addAll(btnNoeud, btnFleche);
    }
    public void ajouterListener(Observateur listener) {
        listeners.add(listener);
    }

    private void notifierSelection(TypeForme forme) {
        for (Observateur listener : listeners) {
            listener.onFormeSelectionnee(forme);
        }
    }

    public Circle getCercleForme() {
        return cercleForme;
    }

    public Line getFlecheForme() {
        return flecheForme;
    }
}