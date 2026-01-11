package Ressources;

import java.sql.Date;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;


/**
 * Gère un Animal
 */
public class Animal implements IData 
{
    private static final LinkedHashMap<String, fieldType> types = new LinkedHashMap<>();
    private static int nextId = 1; // prochain id automatique

    private final LinkedHashMap<String, Object> values;

    static {
        types.put("id_animal", fieldType.INT4);
        types.put("nom", fieldType.VARCHAR);
        types.put("date_arrive", fieldType.DATE);
        types.put("type", fieldType.VARCHAR);
        types.put("numero_identifiant", fieldType.INT4);
        types.put("race", fieldType.VARCHAR);
        types.put("annee_naissance", fieldType.DATE);
        types.put("famille_officielle", fieldType.VARCHAR);
        types.put("statut", fieldType.VARCHAR);
        types.put("compatible_humains", fieldType.BOOLEAN);
        types.put("compatible_chiens", fieldType.BOOLEAN);
        types.put("compatible_chats", fieldType.BOOLEAN);
        types.put("compatible_bebes", fieldType.BOOLEAN);
        types.put("id_box", fieldType.INT4);
    }

    /**
     * Constructeur par défaut
     */
    public Animal() 
    {
        values = new LinkedHashMap<>();
        for (String key : types.keySet()) {
            values.put(key, null);
        }
    }

    /**
     * Récupère les données (valeurs) SQL 
     * */
    @Override
    public String getValues() 
    {
        StringBuilder sb = new StringBuilder();
        boolean first = true;

        for (String key : values.keySet()) 
        {
            if (!first) {
                sb.append(",");
            }
            Object val = values.get(key);

            if (val == null) {
                sb.append("NULL");
            } 
            else if (val instanceof String || val instanceof Date) {
                sb.append("'").append(val).append("'");
            } 
            else {
                sb.append(val);
            }
            first = false;
        }
        return sb.toString();
    }

    /**
     * Définit les valeurs via un Map<String,String> 
     */
    public String setValues(Map<String, String> input) 
    {
        LinkedHashMap<String, Object> tempValues = new LinkedHashMap<>();

        for (String key : types.keySet()) 
        {
            if (key.equals("id_animal")) continue;

            String raw = input.get(key);
            
            if (raw == null) {
                return "Valeur manquante pour " + key;
            }

            try {
                switch (types.get(key)) {
                    case DATE -> tempValues.put(key, Date.valueOf(raw));
                    case VARCHAR -> tempValues.put(key, raw);
                    case BOOLEAN -> {
                        if (!raw.equalsIgnoreCase("true") && !raw.equalsIgnoreCase("false")) {
                            return "Booléen invalid pour " + key;
                        }
                        tempValues.put(key, Boolean.valueOf(raw));
                    }
                    case FLOAT8 -> tempValues.put(key, Double.valueOf(raw));
                    case INT4 -> tempValues.put(key, Integer.valueOf(raw));
                }
            } 
            catch (Exception e) {
                return "valeur invalide pour " + key + " -> " + raw;
            }
        }

        // Tout est OK, on applique
        values.clear();
        values.put("id_animal", null);
        values.putAll(tempValues);

        return "Ajouté avec succès";
    }

    /** 
     * Définit l'id
     */
    public void setId(int id) 
    {
        values.put("id_animal", id);
    }

    /** 
     * Génère automatiquement un id unique
     */
    public int generateId() 
    {
        int id = nextId++;
        setId(id);
        return id;
    }

    /** 
     * Retourne le mapping des types pour la table
     */
    @Override
    public LinkedHashMap<String, fieldType> getMap() 
    {
        return types;
    }

    /** 
     * Vérifie que la structure de la table correspond
     */
    @Override
    public boolean check(HashMap<String, fieldType> tableStruct) 
    {
        for (Map.Entry<String, fieldType> e : tableStruct.entrySet()) {
            if (!types.containsKey(e.getKey()) || types.get(e.getKey()) != e.getValue()) {
                return false;
            }
        }
        return true;
    }

    /** 
     * Affichage (pour debug)
     */
    public void showMap() 
    {
        for (Map.Entry<String, fieldType> e : types.entrySet()) {
            System.out.println(e.getKey() + " -> " + e.getValue());
        }
    }

    /** 
     * Retourne toutes les valeurs en Map<String,Object>
     */
    public Map<String, Object> getValuesMap() 
    {
        return new LinkedHashMap<>(values);
    }
}