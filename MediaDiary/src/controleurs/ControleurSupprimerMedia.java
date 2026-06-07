package controleurs;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

import modeles.Media;

public class ControleurSupprimerMedia implements ActionListener {

    private JTable table;
    private ArrayList<Media> medias;
    private DefaultTableModel tableModel;

    public ControleurSupprimerMedia(JTable table, ArrayList<Media> medias, DefaultTableModel tableModel) {
        this.table = table;
        this.medias = medias;
        this.tableModel = tableModel;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        int ligne = table.getSelectedRow();

        if (ligne < 0) {
            JOptionPane.showMessageDialog(null, "Sélectionnez un média à supprimer.");
            return;
        }

        int choix = JOptionPane.showConfirmDialog(
                null,
                "Voulez-vous vraiment supprimer ce média ?",
                "Confirmation",
                JOptionPane.YES_NO_OPTION
        );

        if (choix == JOptionPane.YES_OPTION) {
            medias.remove(ligne);
            tableModel.removeRow(ligne);
            table.clearSelection();

            JOptionPane.showMessageDialog(null, "Média supprimé avec succès.");
        }
    }
}