package StrategyCalcul;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;

import model.Noeud;

public class SimplexStrategy implements CalculStrategy {

    @Override
    public Map<String, Object> calculer(List<Noeud> noeuds, Noeud depart, Noeud arrivee) {
        
        Queue<Noeud> queue = new LinkedList<>();
        Map<Noeud, Noeud> predecesseurs = new HashMap<>();
        Set<Noeud> visites = new HashSet<>();

        queue.add(depart);
        visites.add(depart);

        boolean trouve = false;

        while (!queue.isEmpty()) {
            Noeud courant = queue.poll();

            if (courant.equals(arrivee)) {
                trouve = true;
                break;
            }

            courant.getFlechesSortantes().forEach(fleche -> {
                Noeud voisin = fleche.getArrivee();
                if (!visites.contains(voisin)) {
                    visites.add(voisin);
                    predecesseurs.put(voisin, courant);
                    queue.add(voisin);
                }
            });
        }

        List<Noeud> chemin = new ArrayList<>();
        if (trouve) {
            Noeud step = arrivee;
            while (step != null) {
                chemin.add(0, step);
                step = predecesseurs.get(step);
            }
        } else {
            chemin = null;
        }

        int distance = (chemin == null) ? -1 : chemin.size() - 1;

        Map<String, Object> resultat = new HashMap<>();
        resultat.put("distance", distance);
        resultat.put("chemin", chemin);

        System.out.println("Nombre de flèches: " + distance);
        System.out.println("Chemin: " + afficherChemin(chemin));

        return resultat;
    }

    private String afficherChemin(List<Noeud> chemin) {
        if (chemin == null || chemin.isEmpty()) return "Aucun chemin trouvé.";

        return chemin.stream()
                .map(Noeud::getLabel)
                .reduce((a, b) -> a + " -> " + b)
                .orElse("");
    }
}
