package controleurs;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.event.*;
import java.util.ArrayList;
import modeles.*;
import modeles.Utilisateur;

/**
 * Contrôleur gérant l'action de notation d'un média.
 * Implémente {@link ActionListener} pour être branché directement sur un bouton.
 *
 * @author Tianyihua
 */
public class ControleurNote implements ActionListener {

    private JTable table;
    private JTextField txtNote;
    private ArrayList<Media> medias;
    private DefaultTableModel tableModel;
    private JComboBox<String> cbUtilisateur;
    private ArrayList<Utilisateur> utilisateurs;

    /**
     * Constructeur du contrôleur de note.
     *
     * @param table          le tableau affichant la liste des médias
     * @param txtNote        le champ de texte contenant la note saisie par l'utilisateur
     * @param medias         la liste des médias
     * @param tableModel     le modèle du tableau à mettre à jour après notation
     * @param cbUtilisateur  la liste déroulante de sélection de l'utilisateur
     * @param utilisateurs   la liste des utilisateurs
     */
    public ControleurNote(JTable table, JTextField txtNote,
                          ArrayList<Media> medias, DefaultTableModel tableModel,
                          JComboBox<String> cbUtilisateur, ArrayList<Utilisateur> utilisateurs) {
        this.table          = table;
        this.txtNote        = txtNote;
        this.medias         = medias;
        this.tableModel     = tableModel;
        this.cbUtilisateur  = cbUtilisateur;
        this.utilisateurs   = utilisateurs;
    }

    /**
     * Action déclenchée lors du clic sur le bouton "Noter".
     * Vérifie que la note est comprise entre 0 et 5, l'ajoute au média
     * sélectionné et met à jour la colonne "Score moyen" dans le tableau.
     *
     * @param e l'événement d'action
     */
    @Override
    public void actionPerformed(ActionEvent e) {
        int ligne = table.getSelectedRow();

        if (ligne < 0) {
            JOptionPane.showMessageDialog(null, "Sélectionnez un média.");
            return;
        }

        int indexUser = cbUtilisateur.getSelectedIndex();
        if (indexUser < 0) {
            JOptionPane.showMessageDialog(null, "Sélectionnez un utilisateur.");
            return;
        }

        try {
            String texteNote = txtNote.getText().trim().replace(",", ".");

            if (texteNote.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Veuillez saisir une note.");
                return;
            }

            double note = Double.parseDouble(texteNote);

            if (note < 0 || note > 5) {
                JOptionPane.showMessageDialog(null, "La note doit être comprise entre 0 et 5.");
                return;
            }

            Media media = medias.get(ligne);
            Utilisateur utilisateur = utilisateurs.get(indexUser);
            utilisateur.addnote(media, note); // marque le média comme vu + ajoute la note

            tableModel.setValueAt(
                String.format("%.2f", media.getAverageScore()),
                ligne,
                4
            );

            txtNote.setText("");

            JOptionPane.showMessageDialog(null,
                "Note ajoutée par " + utilisateur.getPseudo() + " avec succès.");

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(null, "Note invalide.");
        }
    }
}