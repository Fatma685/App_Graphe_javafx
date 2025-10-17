package observerDessin;

import javafx.scene.Node;


import javafx.scene.input.MouseEvent;
import javafx.scene.layout.Pane;
import model.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import factory.FormeFactory;
import factory.NoeudFactory;

public class ZoneDessin extends Pane {
	 private FormeFactory factory;
	    private boolean arrowMode = false;
	    private List<Noeud> noeuds = new ArrayList<>();
	    private List<Fleche> fleches = new ArrayList<>();
	    private final Map<Node, Noeud> noeudsMap = new HashMap<>();
	    private Noeud noeudDepart = null;
	    private List<ActionHistorique> historique = new ArrayList<>();

	    public void enregistrerAction(String action, String details) {
	        historique.add(new ActionHistorique(action, details));
	    }

	    public List<ActionHistorique> getHistorique() {
	        return historique;
	    }

	    public ZoneDessin() {
	        setStyle("-fx-background-color: #fdfdfd; -fx-border-color: #cccccc;");
	        setPrefSize(800, 600);

	        setOnMouseClicked(this::gererClic);
	    }

	    private void gererClic(MouseEvent event) {
	        if (factory != null && !arrowMode) {
	            // Créer un nœud
	            Forme forme = factory.creerForme(event.getX(), event.getY());
	            if (forme instanceof Noeud noeud) {
	                Node node = noeud.dessiner();
	                getChildren().add(node);

	                noeuds.add(noeud);
	                noeudsMap.put(node, noeud);
	                enregistrerAction("Création de nœud", noeud.getLabel() + " à (" + noeud.getX() + ", " + noeud.getY() + ")");

	               
	                node.setOnMouseClicked(e -> {
	                    if (arrowMode) {
	                        handleArrowClick(node);
	                        e.consume(); 
	                    }
	                });
	            }
	        }
	    }

	    public void activerModeFleche() {
	        arrowMode = true;
	        factory = null;
	        noeudDepart = null;
	    }

	    private void handleArrowClick(Node nodeClique) {
	        Noeud noeudClique = noeudsMap.get(nodeClique);

	        if (noeudDepart == null) {
	            noeudDepart = noeudClique;
	        } else {
	            if (noeudDepart != noeudClique) {
	                Fleche fleche = new Fleche(noeudDepart, noeudClique);
	                Node arrow = fleche.dessiner();
	                getChildren().add(arrow);

	                fleches.add(fleche);

	    
	                noeudDepart.ajouterFlecheSortante(fleche);

	                enregistrerAction("Création de flèche", "De " + noeudDepart.getLabel() + " vers " + noeudClique.getLabel());
	            }
	            noeudDepart = null;
	            arrowMode = false;
	        }
	    }

	    public void setFactory(FormeFactory factory) {
	        this.factory = factory;
	        arrowMode = false;
	        noeudDepart = null;
	        setOnMouseClicked(this::gererClic);
	    }

	    public void clear() {
	        getChildren().clear();
	        noeudsMap.clear();
	        noeuds.clear();
	        fleches.clear();
	        noeudDepart = null;
	        factory = new NoeudFactory();
	        NoeudFactory.resetCompteur();
	        arrowMode = false;
	        setOnMouseClicked(this::gererClic);
	        enregistrerAction("Réinitialisation", "L'utilisateur a vidé le plan.");
	    }

	    public List<Noeud> getNoeuds() {
	        return new ArrayList<>(noeuds);
	    }

	    public List<Fleche> getFleches() {
	        return new ArrayList<>(fleches);
	    }

	    public void afficherHistoriqueConsole() {
	        System.out.println("=== HISTORIQUE DES ACTIONS ===");
	        for (ActionHistorique action : historique) {
	            System.out.println(action);
	        }
	    }

	    public Noeud getNoeudParNom(String nomArrivee) {
	        for (Noeud n : noeuds) {
	            if (n.getLabel().equalsIgnoreCase(nomArrivee)) {
	                return n;
	            }
	        }
	        return null;
	    }
}