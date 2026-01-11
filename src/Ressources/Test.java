package Ressources;

import java.awt.*;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.util.LinkedHashMap;
import java.util.Map;
import javax.swing.*;
import javax.swing.text.MaskFormatter;

import Linking.Connexion;


/**
 * Gère l'interface
 * Communique les actions de l'utilisateur à la classe Gestion
 */
public class Test 
{
    private final Gestion gestion = new Gestion();
    private final JFrame frame = new JFrame("SPA Val Miaou");

    private final JPanel addPanel = new JPanel();
    private final JPanel deletePanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
    private final JPanel researchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
    private final JPanel showPanel = new JPanel();
    private final JPanel show1 = new JPanel(new FlowLayout(FlowLayout.LEFT));
    private final JPanel show2 = new JPanel(new FlowLayout(FlowLayout.LEFT));

    private final JButton addButton = new JButton("Ajouter");
    private final JButton deleteButton = new JButton("Supprimer");
    private final JButton buttonResearch = new JButton("Rechercher");
    private final JButton reloadPage = new JButton("Actualisation");

    private final JLabel addLabel = new JLabel("");
    private final JLabel deleteLabel = new JLabel("");
    private final JLabel affichResearch = new JLabel("");
    private final JLabel tableValues = new JLabel("");
    private final JLabel structShow = new JLabel("");

    private final JTextField idValue = new JTextField(4);
    private final JTextField idResearch = new JTextField(4);

    private final String[] fieldNames = {
		"nom","date d'arrivée","type", "numéro Puce", 
		"race","année de naissance","famille officielle","statut",
		"compatible humains","compatible chiens","compatible chats","compatible bébés", "box"
	};

    private final Map<String, JTextField> fields = new LinkedHashMap<>();
	private final Map<String, JCheckBox> checkBoxes = new LinkedHashMap<>();

	private final Map<String, String> labelToField = Map.ofEntries (
		Map.entry("nom", "nom"),
		Map.entry("date d'arrivée", "date_arrive"),
		Map.entry("type", "type"),
		Map.entry("numéro Puce", "numero_identifiant"),
		Map.entry("race", "race"),
		Map.entry("année de naissance", "annee_naissance"),
		Map.entry("famille officielle", "famille_officielle"),
		Map.entry("statut", "statut"),
		Map.entry("compatible humains", "compatible_humains"),
		Map.entry("compatible chiens", "compatible_chiens"),
		Map.entry("compatible chats", "compatible_chats"),
		Map.entry("compatible bébés", "compatible_bebes"),
		Map.entry("box", "id_box")
	);


	/**
	 * Contructeur
	 * Initialise l'app
	 */
    public Test() 
	{
        setupFrameLayout();
        setupShowPanel();
        setupAddPanel();
        setupDeletePanel();
        setupResearchPanel();
        
    }

	/**
	 * Initialise le JFrame
	 */
	private void setupFrameLayout() 
	{
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.setSize(1200, 800);

		// Action de Fermeture d'écran, déconnecte de la base de donnée
		frame.addWindowListener(new WindowAdapter() {
			@Override
			public void windowClosing(WindowEvent e) 
			{
				Connexion.disconnect();
			}
		});

		// Panel principal horizontal (gauche, droite)
		JPanel mainPanel = new JPanel(new BorderLayout(5,5));

		// Rend le panneau d'ajout scollable (sur le coté gauche)
		JScrollPane addScroll = new JScrollPane(addPanel);
		addScroll.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
		addScroll.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
		mainPanel.add(addScroll, BorderLayout.CENTER);

		// Colonne droite : deletePanel, researchPanel, showPanel
		JPanel rightColumn = new JPanel();
		rightColumn.setLayout(new BoxLayout(rightColumn, BoxLayout.Y_AXIS));

		rightColumn.add(deletePanel);
		rightColumn.add(Box.createVerticalStrut(10)); // petit espace
		rightColumn.add(researchPanel);
		rightColumn.add(Box.createVerticalStrut(10));
		rightColumn.add(showPanel);

		mainPanel.add(rightColumn, BorderLayout.EAST);

		// Ajouter le panel principal au frame
		frame.add(mainPanel, BorderLayout.CENTER);
	}

	/**
	 * Initialise les JPanel
	 */
    private void setupShowPanel() 
	{
        showPanel.setLayout(new GridLayout(1, 2, 5, 5));

        show1.add(new JLabel("Table Animal:"));
        show1.add(reloadPage);
        show1.add(tableValues);

        show2.add(new JLabel("Struct Table:"));
        show2.add(structShow);

        showPanel.add(show1);
        showPanel.add(show2);
        showPanel.setBorder(BorderFactory.createTitledBorder("Afficher un animal"));
    }

	/**
	 * Initialise le JPanel d'ajout
	 */
    private void setupAddPanel() 
	{
		addPanel.setLayout(new BoxLayout(addPanel, BoxLayout.Y_AXIS));
		addPanel.setBorder(BorderFactory.createTitledBorder("Ajouter un animal"));

		// Champs date pour le formatage
		String[] dateFields = {"date d'arrivée", "année de naissance"};

		for (String label : fieldNames) 
		{
			JPanel line = new JPanel(new FlowLayout(FlowLayout.LEFT));
			JLabel jLabel = new JLabel(label + " : ");
			jLabel.setPreferredSize(new Dimension(150, 25));
			line.add(jLabel);

			// Checkbox pour les compatibilités
			if (label.startsWith("compatible")) {
				JCheckBox cb = new JCheckBox();
				checkBoxes.put(label, cb);
				line.add(cb);
			} 
			else if (java.util.Arrays.asList(dateFields).contains(label)) {
				// Champ date formaté
				try {
					MaskFormatter dateMask = new MaskFormatter("####-##-##");
					dateMask.setPlaceholderCharacter('_');
					JFormattedTextField dateField = new JFormattedTextField(dateMask);
					dateField.setColumns(10);
					dateField.setText("AAAA-MM-JJ"); // placeholder visible
					fields.put(label, dateField);
					line.add(dateField);
				} 
				catch (Exception e) {
					e.printStackTrace();
				}

			} 
			else {
				// Champ texte normal
				JTextField tf = new JTextField(13);
				setupPlaceholder(tf, label);
				tf.setMaximumSize(tf.getPreferredSize());
				fields.put(label, tf);
				line.add(tf);
			}

			addPanel.add(line);
		}

		// Ligne des boutons
		JPanel buttonLine = new JPanel(new FlowLayout(FlowLayout.LEFT));
		buttonLine.add(addButton);
		buttonLine.add(addLabel);
		addPanel.add(buttonLine);
	}

	/**
	 * Initialise le JPanel de suppression
	 */
    private void setupDeletePanel() 
	{
        deletePanel.add(new JLabel("id : "));
        setupPlaceholder(idValue, "id");
        deletePanel.add(idValue);
        deletePanel.add(deleteButton);
        deletePanel.add(deleteLabel);
        deletePanel.setBorder(BorderFactory.createTitledBorder("Supprimer un animal"));
    }

	/**
	 * Initialise le JPanel de Recherche
	 */
    private void setupResearchPanel() 
	{
        researchPanel.add(new JLabel("ID à rechercher : "));
        researchPanel.add(idResearch);
        researchPanel.add(buttonResearch);
        researchPanel.add(affichResearch);
        researchPanel.setBorder(BorderFactory.createTitledBorder("Rechercher un animal"));
    }

	/**
	 * Initialise les champs vide de JTextField
	 */
    private void setupPlaceholder(JTextField field, String text) 
	{
        field.setText(text);
        field.setForeground(Color.GRAY);

        field.addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) 
			{
                if (field.getText().equals(text)) {
                    field.setText("");
                    field.setForeground(Color.BLACK);
                }
            }

            @Override
            public void focusLost(FocusEvent e) 
			{
                if (field.getText().isBlank()) {
                    field.setText(text);
                    field.setForeground(Color.GRAY);
                }
            }
        });
    }

	/**
	 * Vide les JTextField
	 */
    private String getCleanText(JTextField field, String placeholder) 
	{
        String txt = field.getText().trim();
        if (txt.equals(placeholder)) {
			return "";
		}
		else {
			return txt;
		}
    }

	/**
	 * Boucle principale de l'application
	 */
    public void run() 
	{
		frame.setVisible(true);

		// affiche la structure de la table
		structShow.setText(gestion.getStruct());

		// actualisation de la table
		reloadPage.addActionListener(e ->
			tableValues.setText(gestion.selectAll("Animal"))
		);

		// Action ajout : transmet les valeurs à Gestion pour ajouter un Animal
		addButton.addActionListener(e -> 
		{
			Map<String, String> values = new LinkedHashMap<>();

			// Champs texte
			for (Map.Entry<String, JTextField> entry : fields.entrySet()) 
			{
				String value = getCleanText(entry.getValue(), entry.getKey());

				if (!value.isEmpty()) {
					String field = labelToField.get(entry.getKey()); // clé correcte pour Animal
					values.put(field, value);
				}
			}
			// Cases à cocher
			for (Map.Entry<String, JCheckBox> entry : checkBoxes.entrySet()) 
			{
				String field = labelToField.get(entry.getKey());
				values.put(field, String.valueOf(entry.getValue().isSelected()));
			}

			String res = gestion.addAnimal(values);
			addLabel.setText(res);
		});


		// Action supprimer : transmet l'id à Gestion pour supprimer l'Animal ayant cet id
		deleteButton.addActionListener(e -> 
		{
		    Map<String, String> criteria = new LinkedHashMap<>();

		    // Champs texte
		    for (Map.Entry<String, JTextField> entry : fields.entrySet()) 
			{
		        String value = getCleanText(entry.getValue(), entry.getKey());

		        if (!value.isEmpty() && !value.matches("_+[-_]__[-_]__")) { // ignore placeholder date
		            String columnName = labelToField.get(entry.getKey());

		            if (columnName != null) {
		                criteria.put(columnName, value);
		            }
		        }
		    }

		    // Récupération de l'id
		    String id = getCleanText(idValue, "id");
		    if (!id.isEmpty()) {
		        criteria.put("id_animal", id);
		    }

		    String res = gestion.deleteAnimal(criteria);
		    deleteLabel.setText(res);
		});


		// Action Recherche : Récupère l'Animal correspondant à l'id
		buttonResearch.addActionListener(e -> 
		{
			String temp = getCleanText(idResearch, "id");
			
			if (!temp.isEmpty()) {
				gestion.selectSpec(temp, affichResearch);
			}
		});
	}

}