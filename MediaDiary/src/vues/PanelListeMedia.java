package vues;
import controleurs.ControleurSupprimerMedia;
import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;
import java.util.ArrayList;
import modeles.*;
import controleurs.ControleurNote;

/**
 * Panneau affichant la liste des médias, le détail du média sélectionné
 * et les avis associés.
 * 
 * @author JiayaoLI
 */
public class PanelListeMedia extends JPanel {

    private static final long serialVersionUID = 1L;

    private JTable table;
    private DefaultTableModel tableModel;
    private ArrayList<Media> medias;
    private ArrayList<Utilisateur> utilisateurs;
    private JComboBox<String> cbUtilisateur;

    private JLabel lblTitreDetail;
    private JLabel lblAnneeDetail;
    private JLabel lblTypeDetail;
    private JLabel lblGenreDetail;
    private JLabel lblScoreDetail;

    private JTextArea zoneAvis;

    private JTextField txtNote;
    private JButton btnNoter;

    private JTextField txtAvis;
    private JButton btnAjouterAvis;
    
    private JButton btnSupprimer;

    
    public PanelListeMedia(ArrayList<Media> medias, ArrayList<Utilisateur> utilisateurs) {
        this.medias = medias;
        this.utilisateurs = utilisateurs;

        setLayout(new BorderLayout());

        add(creerZoneCentre(), BorderLayout.CENTER);
        add(creerPanelBas(), BorderLayout.SOUTH);

        ajouterSelectionTable();
        ajouterActionAvis();

        btnNoter.addActionListener(
            new ControleurNote(table, txtNote, medias, tableModel, cbUtilisateur, utilisateurs)
        );
        
        btnSupprimer.addActionListener(
        	new ControleurSupprimerMedia(table, medias, tableModel)
        );
    }

    
    private JPanel creerZoneCentre() {
        JPanel panelCentre = new JPanel(new GridLayout(1, 2));

        panelCentre.add(creerPanelTable());
        panelCentre.add(creerPanelDetail());

        return panelCentre;
    }

   
    private JPanel creerPanelTable() {
        JPanel panelTable = new JPanel(new BorderLayout());

        JLabel titre = new JLabel("Liste des médias", JLabel.CENTER);
        panelTable.add(titre, BorderLayout.NORTH);

        String[] colonnes = {"Titre", "Année", "Type", "Genre", "Score moyen"};
        tableModel = new DefaultTableModel(colonnes, 0);
        refreshTable();

        table = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(table);

        panelTable.add(scrollPane, BorderLayout.CENTER);

        return panelTable;
    }

   
    private JPanel creerPanelDetail() {
        JPanel panelDetail = new JPanel(new BorderLayout());

        JLabel titre = new JLabel("Détail du média", JLabel.CENTER);
        panelDetail.add(titre, BorderLayout.NORTH);

        JPanel panelInfos = new JPanel(new GridLayout(5, 1));

        lblTitreDetail = new JLabel("Titre : ");
        lblAnneeDetail = new JLabel("Année : ");
        lblTypeDetail = new JLabel("Type : ");
        lblGenreDetail = new JLabel("Genre : ");
        lblScoreDetail = new JLabel("Score moyen : ");

        panelInfos.add(lblTitreDetail);
        panelInfos.add(lblAnneeDetail);
        panelInfos.add(lblTypeDetail);
        panelInfos.add(lblGenreDetail);
        panelInfos.add(lblScoreDetail);

        panelDetail.add(panelInfos, BorderLayout.NORTH);

        zoneAvis = new JTextArea();
        zoneAvis.setEditable(false);
        zoneAvis.setLineWrap(true);
        zoneAvis.setWrapStyleWord(true);

        JScrollPane scrollAvis = new JScrollPane(zoneAvis);
        scrollAvis.setBorder(BorderFactory.createTitledBorder("Avis"));

        panelDetail.add(scrollAvis, BorderLayout.CENTER);

        return panelDetail;
    }

    
    private JPanel creerPanelBas() {
        JPanel panelBas = new JPanel(new GridLayout(2, 1, 2, 2));

        JPanel panelUser = new JPanel(new FlowLayout(FlowLayout.LEFT));
        cbUtilisateur = new JComboBox<>();
        for (Utilisateur u : utilisateurs) {
            cbUtilisateur.addItem(u.toString());
        }
        panelUser.add(new JLabel("Utilisateur :"));
        panelUser.add(cbUtilisateur);
        panelBas.add(panelUser);

        JPanel panelActions = new JPanel(new FlowLayout());
        txtNote = new JTextField(3);
        btnNoter = new JButton("Noter");
        btnSupprimer = new JButton("Supprimer");
        txtAvis = new JTextField(20);
        btnAjouterAvis = new JButton("Ajouter avis");

        panelActions.add(new JLabel("Note (0-5) :"));
        panelActions.add(txtNote);
        panelActions.add(btnNoter);
        panelActions.add(btnSupprimer);
        panelActions.add(new JLabel("Avis :"));
        panelActions.add(txtAvis);
        panelActions.add(btnAjouterAvis);
        panelBas.add(panelActions);

        return panelBas;
    }

    
    public void refreshUtilisateurs() {
        String selection = (String) cbUtilisateur.getSelectedItem();
        cbUtilisateur.removeAllItems();
        for (Utilisateur u : utilisateurs) {
            cbUtilisateur.addItem(u.toString());
        }
        if (selection != null) {
            cbUtilisateur.setSelectedItem(selection);
        }
    }

    
    private void ajouterSelectionTable() {
        table.getSelectionModel().addListSelectionListener(e -> {
            int ligne = table.getSelectedRow();

            if (ligne >= 0 && !e.getValueIsAdjusting()) {
                afficherDetail(ligne);
            }
        });
    }

    
    private void ajouterActionAvis() {
        btnAjouterAvis.addActionListener(e -> {
            int ligne = table.getSelectedRow();
            if (ligne < 0) {
                JOptionPane.showMessageDialog(this, "Sélectionnez un média.");
                return;
            }

            int indexUser = cbUtilisateur.getSelectedIndex();
            if (indexUser < 0) {
                JOptionPane.showMessageDialog(this, "Sélectionnez un utilisateur.");
                return;
            }

            String texteAvis = txtAvis.getText().trim();
            if (texteAvis.isBlank()) {
                JOptionPane.showMessageDialog(this, "Écrivez un avis.");
                return;
            }

            Media media = medias.get(ligne);
            Utilisateur utilisateur = utilisateurs.get(indexUser);

            utilisateur.voirMedia(media); 
            media.addAvis("[" + utilisateur.getPseudo() + "] " + texteAvis);

            txtAvis.setText("");
            afficherDetail(ligne);
        });
    }

   
    private void afficherDetail(int ligne) {
        Media media = medias.get(ligne);

        String type = (media instanceof Film) ? "Film" : "Série";

        lblTitreDetail.setText("Titre : " + media.getTitre());
        lblAnneeDetail.setText("Année : " + media.getAnnee());
        lblTypeDetail.setText("Type : " + type);
        lblGenreDetail.setText("Genre : " + media.getGenre());
        lblScoreDetail.setText("Score moyen : " + media.getAverageScore());

        afficherAvis(media);
    }

    
    private void afficherAvis(Media media) {
        String texte = "";

        if (media.getAvis().isEmpty()) {
            texte = "Aucun avis pour ce média.";
        } else {
            for (String avis : media.getAvis()) {
                texte += "- " + avis + "\n";
            }
        }

        zoneAvis.setText(texte);
    }

    
    public void refreshTable() {
        tableModel.setRowCount(0);
        medias.sort((m1, m2) -> Integer.compare(m1.getAnnee(), m2.getAnnee()));
        for (Media m : medias) {
            String type = (m instanceof Film) ? "Film" : "Série";
            tableModel.addRow(new Object[]{m.getTitre(),m.getAnnee(),type,m.getGenre(),m.getAverageScore()});
        }
    }

    public JTable getTable() {
        return table;
    }

    public DefaultTableModel getTableModel() {
        return tableModel;
    }

    public JTextField getTxtNote() {
        return txtNote;
    }

    public JButton getBtnNoter() {
        return btnNoter;
    }

    public JTextField getTxtAvis() {
        return txtAvis;
    }

    public JButton getBtnAjouterAvis() {
        return btnAjouterAvis;
    }
}