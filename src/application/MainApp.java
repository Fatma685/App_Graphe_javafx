package application;

import java.util.List;
import java.util.Map;

import StrategyCalcul.CalculStrategy;
import StrategyCalcul.DijkstraStrategy;
import StrategyCalcul.SimplexStrategy;
import StrategySauvegarde.*;
import factory.NoeudFactory;
import javafx.application.Application;
import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import model.Noeud;
import model.ActionHistorique;
import observerDessin.Palette;
import observerDessin.ZoneDessin;

public class MainApp extends Application {
    private ZoneDessin zoneDessin;
    private SauvegardeContexte contexteSauvegarde;

    @Override
    public void start(Stage primaryStage) {
        
        Palette palette = new Palette();
        zoneDessin = new ZoneDessin();
        contexteSauvegarde = new SauvegardeContexte();

        
        palette.ajouterListener(forme -> {
            if (forme == model.TypeForme.NOEUD) {
                zoneDessin.setFactory(new NoeudFactory());
            } else if (forme == model.TypeForme.FLECHE) {
                zoneDessin.activerModeFleche();
            }
        });

   
        MenuBar menuBar = new MenuBar();
        menuBar.setStyle("-fx-background-color: #1fa7cf ; -fx-text-fill: white;");

        
        Menu menuFichier = new Menu("🗂 Fichier");

        MenuItem itemNouveau = new MenuItem("🆕 Nouveau");
        itemNouveau.setOnAction(e -> zoneDessin.clear());

        MenuItem itemQuitter = new MenuItem("❌ Quitter");
        itemQuitter.setOnAction(e -> quitter());

        menuFichier.getItems().addAll(itemNouveau, itemQuitter);

       
        Menu menuSauvegarder = new Menu("💾 Sauvegarder");

        MenuItem saveConsole = new MenuItem("🖥 Console");
        saveConsole.setOnAction(e -> {
            contexteSauvegarde.setStrategy(new ConsoleSauvegarde());
            contexteSauvegarde.sauvegarder(extraireDessinEnTexte());
            zoneDessin.afficherHistoriqueConsole();
        });

        MenuItem saveFile = new MenuItem("📁 Fichier");
        saveFile.setOnAction(e -> {
            contexteSauvegarde.setStrategy(new FichierSauvegarde("C:\\Users\\Fatma\\Desktop\\sauvegarde\\sauvegarde.txt"));
            contexteSauvegarde.sauvegarder(extraireDessinEnTexte());
        });

        MenuItem saveDB = new MenuItem("🗄 Base de Données");
        saveDB.setOnAction(e -> {
            contexteSauvegarde.setStrategy(new BDSauvegarde());
            contexteSauvegarde.sauvegarder(extraireDessinEnTexte());
        });

        menuSauvegarder.getItems().addAll(saveConsole, saveFile, saveDB);

        menuBar.getMenus().addAll(menuFichier, menuSauvegarder);

     
        VBox calculPane = creerCalculPane();

        BorderPane root = new BorderPane();
        root.setTop(menuBar);
        root.setLeft(palette);
        root.setCenter(zoneDessin);
        root.setRight(calculPane);

        Scene scene = new Scene(root, 1100, 600);
        primaryStage.setScene(scene);
        primaryStage.setTitle("🎨 Éditeur de Graphe Décisionnel");
        primaryStage.show();
    }

    private VBox creerCalculPane() {
        VBox pane = new VBox(10);
        pane.setPadding(new Insets(10));

        Label labelAlgo = new Label("Algorithme :");
        ComboBox<String> algoBox = new ComboBox<>();
        algoBox.getItems().addAll("Dijkstra", "Simplex");
        algoBox.getSelectionModel().selectFirst();

        Label labelDepart = new Label("Noeud Départ:");
        TextField departField = new TextField();

        Label labelArrivee = new Label("Noeud Arrivée:");
        TextField arriveeField = new TextField();

        Button btnCalculer = new Button("Calculer");
        Label resultatLabel = new Label();
        resultatLabel.setWrapText(true);

        btnCalculer.setOnAction(e -> {
            String algoChoisi = algoBox.getValue();
            String nomDepart = departField.getText().trim();
            String nomArrivee = arriveeField.getText().trim();

            Noeud depart = zoneDessin.getNoeudParNom(nomDepart);
            Noeud arrivee = zoneDessin.getNoeudParNom(nomArrivee);

            if (depart == null || arrivee == null) {
                resultatLabel.setText("⚠ Noeuds non trouvés.");
                return;
            }

            CalculStrategy strategy;
            if (algoChoisi.equals("Dijkstra")) {
                strategy = new DijkstraStrategy();
            } else {
                strategy = new SimplexStrategy(); 
            }

            Map<String, Object> res = strategy.calculer(zoneDessin.getNoeuds(), depart, arrivee);
            int distance = (int) res.get("distance");
            @SuppressWarnings("unchecked")
            List<Noeud> chemin = (List<Noeud>) res.get("chemin");

            String cheminTexte = afficherChemin(chemin);

            resultatLabel.setText("Distance: " + distance + "\nChemin: " + cheminTexte);
        });

        pane.getChildren().addAll(labelAlgo, algoBox, labelDepart, departField, labelArrivee, arriveeField, btnCalculer, resultatLabel);
        return pane;
    }

   
    private String afficherChemin(List<Noeud> chemin) {
        if (chemin == null || chemin.isEmpty()) {
            return "Aucun chemin trouvé.";
        }

        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < chemin.size(); i++) {
            sb.append(chemin.get(i).getLabel());
            if (i < chemin.size() - 1) {
                sb.append(" -> ");
            }
        }
        return sb.toString();
    }

    private void quitter() {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("Quitter");
        alert.setHeaderText("Voulez-vous vraiment quitter l'application ?");
        alert.setContentText("Toute progression non sauvegardée sera perdue.");

        ButtonType oui = new ButtonType("Oui");
        ButtonType non = new ButtonType("Non");
        alert.getButtonTypes().setAll(oui, non);

        alert.showAndWait().ifPresent(response -> {
            if (response == oui) {
                Platform.exit();
            }
        });
    }

    private String extraireDessinEnTexte() {
        StringBuilder sb = new StringBuilder();
        sb.append("=== HISTORIQUE DES ACTIONS ===\n");
        for (ActionHistorique action : zoneDessin.getHistorique()) {
            sb.append(action).append("\n");
        }
        return sb.toString();
    }

    public static void main(String[] args) {
        launch(args);
    }
}