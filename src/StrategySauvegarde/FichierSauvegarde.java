package StrategySauvegarde;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;
import model.Noeud;
public class FichierSauvegarde implements SauvegardeStrategy{
	 private final String cheminFichier;

	    public FichierSauvegarde(String cheminFichier) {
	        this.cheminFichier = cheminFichier;
	    }

	    @Override
	    public void sauvegarder(String donnees) {
	        try (FileWriter writer = new FileWriter(cheminFichier)) {
	            writer.write(donnees);
	            System.out.println("✅ Données sauvegardées dans le fichier : " + cheminFichier);
	        } catch (IOException e) {
	            System.err.println("❌ Erreur lors de la sauvegarde fichier : " + e.getMessage());
	        }
	    }
}
