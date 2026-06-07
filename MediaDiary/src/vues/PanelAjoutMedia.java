package vues;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import modeles.*;

/**
 * Panneau permettant d'ajouter un nouveau média (Film ou Série) à la liste.
 * Les champs de saisie sont réinitialisés après chaque ajout réussi.
 * 
 * @author jiayaoli
 */
public class PanelAjoutMedia extends JPanel {
    public PanelAjoutMedia(ArrayList<Media> medias, PanelListeMedia panelListeMedia) {

    
        setLayout(new GridLayout(7, 2, 5, 5));

        JTextField txtTitre   = new JTextField();
        JTextField txtAnnee   = new JTextField();
        JTextField txtDuree   = new JTextField();
        JTextField txtReal    = new JTextField();
        JTextField txtGenre   = new JTextField();
        JComboBox<String> cbType = new JComboBox<>(new String[]{"Film", "Série"});
        JButton btnAjouter    = new JButton("Ajouter");
        JLabel lblResultat    = new JLabel("");

        add(new JLabel("Titre:")); add(txtTitre);
        add(new JLabel("Année:")); add(txtAnnee);
        add(new JLabel("Durée:")); add(txtDuree);
        add(new JLabel("Réalisateur:")); add(txtReal);
        add(new JLabel("Genre:")); add(txtGenre);
        add(new JLabel("Type:")); add(cbType);
        add(btnAjouter); add(lblResultat);

        btnAjouter.addActionListener(e -> {
            try {
                //String titre = txtTitre.getText();
            	String titre = txtTitre.getText().trim();
            	
            	if (titre.isEmpty()) {
            	    lblResultat.setText("Veuillez saisir un titre.");
            	    return;
            	}
            	
                int annee    = Integer.parseInt(txtAnnee.getText());
                float duree  = Float.parseFloat(txtDuree.getText());
                String real  = txtReal.getText().trim();
                String genre = txtGenre.getText().trim();

                if (titre.isEmpty() || real.isEmpty() || genre.isEmpty()) {
                    lblResultat.setText("Veuillez remplir tous les champs.");
                    return;
                }
                
                if (annee < 1900 || duree <= 0) {
                    lblResultat.setText("Valeurs invalides.");
                    return;
                }
                
                Media nouveau;
                if (cbType.getSelectedItem().equals("Film")) {
                    nouveau = new Film(titre, annee, duree, real, genre);
                } else {
                    nouveau = new Serie(0, titre, annee, duree, real, genre);
                }

                medias.add(nouveau);
                panelListeMedia.refreshTable();
                lblResultat.setText("✓ " + titre + " ajouté !");
                txtTitre.setText("");
                txtAnnee.setText("");
                txtDuree.setText("");
                txtReal.setText("");
                txtGenre.setText("");
            } catch (NumberFormatException ex) {
                lblResultat.setText("Erreur : vérifier les champs numériques.");
            }
        });
    }
}