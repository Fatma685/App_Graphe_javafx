package model;

import javafx.scene.Group;
import javafx.scene.Node;
import javafx.scene.paint.Color;
import javafx.scene.shape.Line;
import javafx.scene.shape.Polygon;
import javafx.scene.shape.Shape;

public class Fleche {
	  private Noeud depart, arrivee;
	    private int poids;  

	    public Noeud getDepart() {
	        return depart;
	    }

	    public Noeud getArrivee() {
	        return arrivee;
	    }

	    public int getPoids() {
	        return poids;
	    }

	    public void setPoids(int poids) {
	        this.poids = poids;
	    }

	    public Fleche(Noeud depart, Noeud arrivee) {
	        this.depart = depart;
	        this.arrivee = arrivee;
	        this.poids = 1;   
	    }

	    @Override
	    public String toString() {
	        return "Fleche [depart=" + depart + ", arrivee=" + arrivee + ", poids=" + poids + "]";
	    }

	    public Node dessiner() {
	        double dx = arrivee.getX() - depart.getX();
	        double dy = arrivee.getY() - depart.getY();
	        double angle = Math.atan2(dy, dx);

	        double startX = depart.getX() + Math.cos(angle) * 20;
	        double startY = depart.getY() + Math.sin(angle) * 20;
	        double endX = arrivee.getX() - Math.cos(angle) * 20;
	        double endY = arrivee.getY() - Math.sin(angle) * 20;

	        Line line = new Line(startX, startY, endX, endY);
	        line.setStroke(Color.DARKGREEN);
	        line.setStrokeWidth(2);

	        double arrowLength = 12;
	        double arrowWidth = 7;

	        double x1 = endX - arrowLength * Math.cos(angle - Math.PI / 6);
	        double y1 = endY - arrowLength * Math.sin(angle - Math.PI / 6);

	        double x2 = endX - arrowLength * Math.cos(angle + Math.PI / 6);
	        double y2 = endY - arrowLength * Math.sin(angle + Math.PI / 6);

	        Polygon arrowHead = new Polygon(endX, endY, x1, y1, x2, y2);
	        arrowHead.setFill(Color.DARKGREEN);

	        Group group = new Group(line, arrowHead);
	        return group;
	    }
}
