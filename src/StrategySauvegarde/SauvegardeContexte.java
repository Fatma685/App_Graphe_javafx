package StrategySauvegarde;

public class SauvegardeContexte {
	 private SauvegardeStrategy strategy;

	    public void setStrategy(SauvegardeStrategy strategy) {
	        this.strategy = strategy;
	    }

	    public void sauvegarder(String donnees) {
	        if (strategy != null) {
	            strategy.sauvegarder(donnees);
	        } else {
	            System.err.println("Aucune stratégie de sauvegarde définie !");
	        }
	    }
}
