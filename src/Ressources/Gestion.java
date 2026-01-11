package Ressources;

import Linking.Connexion;
import java.sql.*;
import java.util.LinkedHashMap;
import java.util.Map;
import javax.swing.JLabel;


/**
 * Gère toutes les requêtre SQL entre l'utilisateur et la base de donnée
 */
public class Gestion 
{
    private final Connection connect = Connexion.connectR();
    private static int Animalid = 0;
    private final LinkedHashMap<Integer, Animal> animals;

    public Gestion() 
	{
        animals = new LinkedHashMap<>();
    }

    /**
	 * Création par défaut de la table Animal
	 */
    public void createAnimalTable() 
	{
        Animal animal = new Animal();
        createTable(animal.getMap(), "Animal");
    }

	/**
	 * Création de la table Animal
	 */
    private void createTable(LinkedHashMap<String, fieldType> table, String name) 
	{
        try (Statement statement = connect.createStatement()) {

            StringBuilder sql = new StringBuilder("CREATE TABLE IF NOT EXISTS " + name + " (");
            int i = 0;
            int size = table.size();

            for (Map.Entry<String, fieldType> entry : table.entrySet()) 
			{
                sql.append(entry.getKey()).append(" ").append(getSQLType(entry.getValue()));

                if (i == 0) sql.append(" PRIMARY KEY");
                if (++i < size) sql.append(",");
            }

            sql.append(");");
            statement.executeUpdate(sql.toString());
            System.out.println("Table " + name + " created");

        }
		catch (SQLException e) {
            e.printStackTrace();
        }
    }

    /**
	 * Ajout d'un Animal
	 */
    public String addAnimal(Map<String, String> values) 
	{
        Animalid++;
        Animal animal = new Animal();
        String res = animal.setValues(values);

        if ("Ajouté avec succès".equals(res)) {
            animal.setId(Animalid);
            animals.put(Animalid, animal);
            addAnimalToBDD(animal);
        }
        return res;
    }

    private void addAnimalToBDD(Animal a) 
	{
        try (Statement statement = connect.createStatement()) {
            statement.executeUpdate("INSERT INTO Animal VALUES(" + a.getValues() + ");");
        } 
		catch (SQLException e) {
            e.printStackTrace();
        }
    }

    /**
	 * Suppression d'un Animal
	 */
    public String deleteAnimal(Map<String, String> criteria) 
    {
        if (criteria.isEmpty()) {
            return "Erreur : aucun critère valide pour la suppression";
        }

        StringBuilder request = new StringBuilder("DELETE FROM Animal WHERE ");
        int count = 0;

        for (Map.Entry<String, String> entry : criteria.entrySet()) {

            if (count > 0) request.append(" AND ");

            String col = entry.getKey();
            String val = entry.getValue();

            // si c'est un entier
            if (col.equals("id_animal") || col.equals("id_box")) {
                request.append(col).append("=").append(val);
            }
            else {
                request.append(col).append("='").append(val).append("'");
            }

            count++;
        }

        System.out.println("DEBUG SQL : " + request);

        try (Statement stmt = connect.createStatement()) {
            int rows = stmt.executeUpdate(request.toString());

            if (rows == 0) {
                return "Aucun animal correspondant";
            }
            return rows + " animal(s) supprimé(s)";
        }
        catch (SQLException e) {
            e.printStackTrace();
            return "Erreur SQL : " + e.getMessage();
        }
    }

    /**
	 * Récupère tous les animaux
	 */
    public String selectAll(String table) 
	{
        StringBuilder t = new StringBuilder("<html>");

        try (Statement statement = connect.createStatement();
			ResultSet rs = statement.executeQuery("SELECT * FROM " + table)) 
		{
            ResultSetMetaData meta = rs.getMetaData();
            int clcount = meta.getColumnCount();

            while (rs.next()) 
			{
                for (int i = 1; i <= clcount; i++) {
					t.append(rs.getObject(i)).append(" ");
				}
                t.append("<br>");
            }
            t.append("</html>");
        } 
		catch (SQLException e) {
            e.printStackTrace();
        }
        return t.toString();
    }

    /**
	 * Récupère l'Animal ayant l'id ou les anilaux si plusieurs on le meme id correspondant
	 */
    public void selectSpec(String id, JLabel display) 
	{
        String request = "SELECT * FROM Animal WHERE id_animal = " + id;
        StringBuilder tab = new StringBuilder();

        try (Statement statement = connect.createStatement(); 
			ResultSet rs = statement.executeQuery(request)) 
		{
            ResultSetMetaData meta = rs.getMetaData();
            int cols = meta.getColumnCount();

            while (rs.next()) 
			{
                for (int i = 1; i <= cols; i++) {
					tab.append(rs.getObject(i)).append("|");
				}
                tab.append("\n");
            }
            display.setText(tab.toString());
        } 
		catch (SQLException e) {
            e.printStackTrace();
        }
    }

    /**
	 * Récupère la structure de la table Animal
	 */
    public String getStruct() 
	{
        Animal p = new Animal();
        StringBuilder i = new StringBuilder("<html>");

        for (String j : p.getMap().keySet()) {
            i.append(j).append("|").append(getSQLType(p.getMap().get(j))).append("<br>");
        }
        return i.toString();
    }

    /**
	 * Récupère le type SQL en String
	 */
    private static String getSQLType(fieldType f) 
	{
        return switch (f) {
            case DATE -> "DATE";
            case FLOAT8 -> "FLOAT";
            case VARCHAR -> "VARCHAR(255)";
            case INT4 -> "INTEGER";
            case BOOLEAN -> "BOOLEAN";
        };
    }
}