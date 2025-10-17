package StrategySauvegarde;
import java.sql.*;
import java.util.List;
import model.Noeud;

import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
public class BDSauvegarde implements SauvegardeStrategy  {
	  private static final String URL = "jdbc:mysql://localhost:3306/dessins_db";
	    private static final String USER = "root";
	    private static final String PASSWORD = ""; 
	    public BDSauvegarde() {
	    	  try {
	              Class.forName("com.mysql.cj.jdbc.Driver");
	          } catch (ClassNotFoundException e) {
	              System.err.println("❌ Pilote MySQL non trouvé !");
	              e.printStackTrace();
	          }
	    }

	    @Override
	    public void sauvegarder(String data) {
	    	  try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD)) {
	              String insert = "INSERT INTO sauvegarde (contenu) VALUES (?)";
	              PreparedStatement ps = conn.prepareStatement(insert);
	              ps.setString(1, data);
	              ps.executeUpdate();

	              System.out.println("✅ Données sauvegardées dans MySQL !");
	          } catch (Exception e) {
	              System.err.println("❌ Erreur DB : " + e.getMessage());
	          }
	    }
}
