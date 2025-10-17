package StrategyCalcul;

import model.Noeud;
import model.Fleche;
import java.util.*;

public class DijkstraStrategy implements CalculStrategy {


    @Override
    public Map<String, Object> calculer(List<Noeud> noeuds, Noeud depart, Noeud arrivee) {
        Map<Noeud, Integer> distances = new HashMap<>();
        Map<Noeud, Noeud> predecesseurs = new HashMap<>();
        Set<Noeud> visites = new HashSet<>();
        PriorityQueue<Noeud> queue = new PriorityQueue<>(Comparator.comparingInt(distances::get));

        // Initialisation des distances
        for (Noeud n : noeuds) {
            distances.put(n, Integer.MAX_VALUE);
        }
        distances.put(depart, 0);
        queue.add(depart);

        while (!queue.isEmpty()) {
            Noeud courant = queue.poll();

            if (!visites.add(courant))
                continue; 

            for (Fleche f : courant.getFlechesSortantes()) {
                Noeud voisin = f.getArrivee();

               
                int poids = (f.getPoids() > 0) ? f.getPoids() : 1;

                int nouvelleDistance = distances.get(courant) + poids;

                if (nouvelleDistance < distances.get(voisin)) {
                    distances.put(voisin, nouvelleDistance);
                    predecesseurs.put(voisin, courant);
                    queue.add(voisin);
                }
            }
        }

       
        List<Noeud> chemin = new ArrayList<>();
        Noeud step = arrivee;
        if (!predecesseurs.containsKey(arrivee) && !arrivee.equals(depart)) {
            
            chemin = null;
        } else {
            while (step != null) {
                chemin.add(0, step);
                step = predecesseurs.get(step);
            }
        }

        Map<String, Object> resultat = new HashMap<>();
        resultat.put("distance", distances.get(arrivee));
        resultat.put("chemin", chemin);

        // Affichage console propre
        System.out.println("Distance: " + distances.get(arrivee));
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