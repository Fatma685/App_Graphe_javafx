package model;



import java.util.ArrayList;
import java.util.List;

import javafx.scene.Group;
import javafx.scene.Node;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Shape;
import javafx.scene.text.Text;

public class Noeud implements Forme{
	 private double x, y;
	    private double radius = 25;
	    private String label;
	    private List<Fleche> flechesSortantes = new ArrayList<>();
	    public Noeud(double x, double y, String label) {
	    	
	        this.x = x;
	        this.y = y;
	        this.label = label;
	    }
	  
	    public void ajouterFlecheSortante(Fleche fleche) {
	        flechesSortantes.add(fleche);
	    }

	   
	    public List<Fleche> getFlechesSortantes() {
	        return flechesSortantes;
	    }

	    @Override
	    public Node dessiner() {
	        Group group = new Group();

	        Circle circle = new Circle(x, y, radius);
	        circle.setFill(Color.web("#84c1ff"));
	        circle.setStroke(Color.web("#003366"));
	        circle.setStrokeWidth(2);

	        Text text = new Text(x - 8, y + 5, label);
	        text.setStyle("-fx-font-weight: bold;");

	        group.getChildren().addAll(circle, text);
	        return group;
	    }

	    @Override
		public String toString() {
			return "Noeud [x=" + x + ", y=" + y + ", radius=" + radius + ", label=" + label + "]";
		}

		public void setPosition(double x, double y) {
	        this.x = x; this.y = y;
	    }

	    public String getLabel() {
	        return label;
	    }

	    public double getX() { return x; }
	    public double getY() { return y; } 
	    public double setX(double x ) { return this.x=x; }
	    public double setY(double y) { return this.y=y; }
	    

	

}
