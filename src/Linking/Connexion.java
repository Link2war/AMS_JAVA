package Linking;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class Connexion
{
	private static Connection connection;
	
	public static Connection connectR() 
	{
		if (connection != null) {
			return connection;
		}
		
	    try {
	    	Class.forName("org.postgresql.Driver");
	    	
	        String dataBase = "etd";
	        String url = "jdbc:postgresql://pedago.univ-avignon.fr:5432/" + dataBase;

	        Properties props = new Properties();
	        props.setProperty("user", "uapv2401601");
	        props.setProperty("password", "IdDejq");

	        connection = DriverManager.getConnection(url, props);
	        System.out.println("Connexion réussie");
	    }
	    catch (ClassNotFoundException e) {
	    	System.out.println("Erreur du chargement du Driver");
	    	e.printStackTrace();
	    }
	    catch (SQLException e) {
	        System.out.println("Erreur de connexion : " + e.getMessage());
	        e.printStackTrace();
	    }

	    return connection;
	}
	
	public static void disconnect()
	{
		if (connection != null) {
			try {
				connection.close();
				connection = null;
				System.out.println("Déconnexion réussie");
			}
			catch (SQLException e) {
				System.out.println("Erreur de déconnexion : " + e.getMessage());
				e.printStackTrace();
			}
		}
	}

}
