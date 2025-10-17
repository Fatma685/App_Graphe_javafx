package factory;

import model.Forme;

public interface FormeFactory {
    Forme creerForme(double x, double y);
}