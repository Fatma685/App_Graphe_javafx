package StrategySauvegarde;

import java.util.List;

import model.Noeud;

public class ConsoleSauvegarde implements SauvegardeStrategy{
	 @Override
	    public void sauvegarder(String donnees) {
	        System.out.println("📤 Sauvegarde vers console :\n" + donnees);
	    }
}
