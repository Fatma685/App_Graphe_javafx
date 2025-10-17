package factory;

import model.Forme;
import model.Noeud;

public class NoeudFactory implements FormeFactory {
    private static int compteur = 1;
    @Override
    public Forme creerForme(double x, double y) {
        return new Noeud(x, y, "N" + (compteur++));
    }
    public static void resetCompteur() {
        compteur = 1;
    }
}
