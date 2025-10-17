package observerCalcul;
import StrategyCalcul.CalculStrategy;
import StrategyCalcul.DijkstraStrategy;
import StrategyCalcul.SimplexStrategy;
import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;

public class CalculPane extends VBox {

    private ComboBox<String> algoCombo;
    private TextField noeudDepartField;
    private TextField noeudArriveeField;
    private Button calculerBtn;
    private CalculListener listener;

    public CalculPane() {
        setSpacing(10);
        setPadding(new Insets(10));

        Label algoLabel = new Label("Algorithme:");
        algoCombo = new ComboBox<>();
        algoCombo.getItems().addAll("Dijkstra", "Simplex");
        algoCombo.getSelectionModel().selectFirst();

        Label departLabel = new Label("Noeud Départ:");
        noeudDepartField = new TextField();

        Label arriveeLabel = new Label("Noeud Arrivée:");
        noeudArriveeField = new TextField();

        calculerBtn = new Button("Calculer");
        calculerBtn.setOnAction(e -> notifierCalcul());

        getChildren().addAll(algoLabel, algoCombo, departLabel, noeudDepartField,
                arriveeLabel, noeudArriveeField, calculerBtn);
    }

    private void notifierCalcul() {
        if (listener != null) {
            String algo = algoCombo.getValue();
            String depart = noeudDepartField.getText();
            String arrivee = noeudArriveeField.getText();

            listener.onCalcul(algo, depart, arrivee);
        }
    }

    public void setCalculListener(CalculListener listener) {
        this.listener = listener;
    }

}
