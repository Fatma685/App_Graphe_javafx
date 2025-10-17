package StrategyCalcul;
import model.Noeud;
import java.util.List;
import java.util.Map;

public interface CalculStrategy {
	 Map<String, Object> calculer(List<Noeud> noeuds, Noeud depart, Noeud arrivee);

}
