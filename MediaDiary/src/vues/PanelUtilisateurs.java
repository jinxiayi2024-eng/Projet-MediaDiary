package vues;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import modeles.*;

/**
 * Panneau représentant le profil d'un utilisateur.
 * Il permet de choisir un utilisateur, d'afficher ses listes de médias,
 * ses utilisateurs suivis, de créer une liste, d'ajouter un média dans une liste,
 * de marquer un média comme vu et de suivre un autre utilisateur.
 *
 * @author JiayaoLI
 * @author TianyiHUA
 */
public class PanelUtilisateurs extends JPanel implements ActionListener {

    private static final long serialVersionUID = 1L;

    private ArrayList<Utilisateur> utilisateurs;
    private ArrayList<Media> medias;

    private JComboBox<String> cbUtilisateur;
    private JComboBox<String> cbUtilisateurSuivi;
    private JComboBox<String> cbMediaAjouterListe;
    private JComboBox<String> cbListeAjouterMedia;

    private JTextField txtNomListe;

    private JButton btnSuivre;
    private JButton btnCreerListe;
    private JButton btnAjouterMediaListe;

    private JLabel lblNom;
    private JLabel lblNbMediasVus;
    private JLabel lblNbSuivis;
    private JLabel lblNbListes;
    private JLabel lblMessage;

    private JList<String> listeNomsListes;
    private DefaultListModel<String> modelNomsListes;

    private JTable tableContenuListe;
    private DefaultTableModel modelContenuListe;

    private JTable tablePersosSuivies;
    private DefaultTableModel modelPersosSuivies;

    public PanelUtilisateurs(ArrayList<Utilisateur> utilisateurs, ArrayList<Media> medias) {
        this.utilisateurs = utilisateurs;
        this.medias = medias;

        setLayout(new BorderLayout(10, 10));

        add(creerPanelHaut(), BorderLayout.NORTH);
        add(creerPanelCentre(), BorderLayout.CENTER);
        add(creerPanelBas(), BorderLayout.SOUTH);

        if (!utilisateurs.isEmpty()) {
            cbUtilisateur.setSelectedIndex(0);
            afficherUtilisateur(0);
        }
    }

    private JPanel creerPanelHaut() {
        JPanel panelHaut = new JPanel(new BorderLayout());

        JLabel titre = new JLabel("Utilisateur", JLabel.CENTER);
        titre.setFont(new Font("Arial", Font.BOLD, 20));

        JPanel panelChoix = new JPanel(new FlowLayout());

        panelChoix.add(new JLabel("Utilisateur :"));

        cbUtilisateur = new JComboBox<>();
        for (Utilisateur u : utilisateurs) {
            cbUtilisateur.addItem(u.toString());
        }

        cbUtilisateur.addActionListener(e -> {
            int index = cbUtilisateur.getSelectedIndex();
            if (index >= 0) {
                afficherUtilisateur(index);
            }
        });

        panelChoix.add(cbUtilisateur);

        panelHaut.add(titre, BorderLayout.NORTH);
        panelHaut.add(panelChoix, BorderLayout.CENTER);

        return panelHaut;
    }

    private JPanel creerPanelCentre() {
        JPanel panelCentre = new JPanel(new BorderLayout(10, 10));

        panelCentre.add(creerPanelProfil(), BorderLayout.NORTH);

        JPanel panelAffichage = new JPanel(new GridLayout(1, 2, 20, 0));
        panelAffichage.add(creerPanelListes());
        panelAffichage.add(creerPanelPersosSuivies());

        panelAffichage.setPreferredSize(new Dimension(0, 330));

        panelCentre.add(panelAffichage, BorderLayout.CENTER);

        return panelCentre;
    }

    private JPanel creerPanelProfil() {
        JPanel panelProfil = new JPanel(new FlowLayout(FlowLayout.CENTER, 40, 5));
        panelProfil.setBorder(BorderFactory.createTitledBorder("Profil"));

        lblNom = new JLabel("Nom : ");
        lblNbMediasVus = new JLabel("Médias vus : ");
        lblNbSuivis = new JLabel("Utilisateurs suivis : ");
        lblNbListes = new JLabel("Listes créées : ");

        panelProfil.add(lblNom);
        panelProfil.add(lblNbMediasVus);
        panelProfil.add(lblNbSuivis);
        panelProfil.add(lblNbListes);

        return panelProfil;
    }

    private JPanel creerPanelListes() {
        JPanel panelListes = new JPanel(new GridLayout(1, 2, 10, 0));
        panelListes.setBorder(BorderFactory.createTitledBorder("Listes de médias"));

        JPanel panelGauche = new JPanel(new BorderLayout());
        JLabel titreGauche = new JLabel("Listes", JLabel.CENTER);
        panelGauche.add(titreGauche, BorderLayout.NORTH);

        modelNomsListes = new DefaultListModel<>();
        listeNomsListes = new JList<>(modelNomsListes);
        listeNomsListes.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        listeNomsListes.addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                afficherContenuListeSelectionnee();
            }
        });

        panelGauche.add(new JScrollPane(listeNomsListes), BorderLayout.CENTER);

        JPanel panelDroite = new JPanel(new BorderLayout());
        JLabel titreDroite = new JLabel("Contenu", JLabel.CENTER);
        panelDroite.add(titreDroite, BorderLayout.NORTH);

        String[] colonnes = {"Titre", "Année", "Type", "Genre", "Score moyen"};
        modelContenuListe = new DefaultTableModel(colonnes, 0);
        tableContenuListe = new JTable(modelContenuListe);

        panelDroite.add(new JScrollPane(tableContenuListe), BorderLayout.CENTER);

        panelListes.add(panelGauche);
        panelListes.add(panelDroite);

        return panelListes;
    }

    private JPanel creerPanelPersosSuivies() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createTitledBorder("Utilisateurs suivis"));

        String[] colonnes = {"Pseudo"};
        modelPersosSuivies = new DefaultTableModel(colonnes, 0);
        tablePersosSuivies = new JTable(modelPersosSuivies);

        panel.add(new JScrollPane(tablePersosSuivies), BorderLayout.CENTER);

        return panel;
    }

    private JPanel creerPanelBas() {
        JPanel panelBas = new JPanel(new GridLayout(3, 1, 5, 5));

        panelBas.add(creerPanelCreerListe());
        panelBas.add(creerPanelAjouterMediaListe());

        JPanel panelDerniereLigne = new JPanel(new BorderLayout());
        panelDerniereLigne.add(creerPanelSuivreUtilisateur(), BorderLayout.CENTER);

        lblMessage = new JLabel(" ");
        lblMessage.setHorizontalAlignment(JLabel.CENTER);
        lblMessage.setForeground(Color.BLUE);
        panelDerniereLigne.add(lblMessage, BorderLayout.SOUTH);

        panelBas.add(panelDerniereLigne);

        return panelBas;
    }

    private JPanel creerPanelCreerListe() {
        JPanel panel = new JPanel(new FlowLayout());
        panel.setBorder(BorderFactory.createTitledBorder("Créer une liste"));

        txtNomListe = new JTextField(15);
        btnCreerListe = new JButton("Créer liste");
        btnCreerListe.addActionListener(this);

        panel.add(new JLabel("Nom de la liste :"));
        panel.add(txtNomListe);
        panel.add(btnCreerListe);

        return panel;
    }

    private JPanel creerPanelAjouterMediaListe() {
        JPanel panel = new JPanel(new FlowLayout());
        panel.setBorder(BorderFactory.createTitledBorder("Ajouter un média dans une liste"));

        cbMediaAjouterListe = new JComboBox<>();
        for (Media m : medias) {
            cbMediaAjouterListe.addItem(m.getTitre());
        }

        cbListeAjouterMedia = new JComboBox<>();

        btnAjouterMediaListe = new JButton("Ajouter");
        btnAjouterMediaListe.addActionListener(this);

        panel.add(new JLabel("Média :"));
        panel.add(cbMediaAjouterListe);
        panel.add(new JLabel("Liste :"));
        panel.add(cbListeAjouterMedia);
        panel.add(btnAjouterMediaListe);

        return panel;
    }

    private JPanel creerPanelSuivreUtilisateur() {
        JPanel panel = new JPanel(new FlowLayout());
        panel.setBorder(BorderFactory.createTitledBorder("Suivre un utilisateur"));

        cbUtilisateurSuivi = new JComboBox<>();
        for (Utilisateur u : utilisateurs) {
            cbUtilisateurSuivi.addItem(u.toString());
        }

        btnSuivre = new JButton("Suivre");
        btnSuivre.addActionListener(this);

        panel.add(new JLabel("Utilisateur :"));
        panel.add(cbUtilisateurSuivi);
        panel.add(btnSuivre);

        return panel;
    }

    private void afficherUtilisateur(int indexUtilisateur) {
        Utilisateur utilisateur = utilisateurs.get(indexUtilisateur);

        lblNom.setText("Nom : " + utilisateur.getPseudo());
        lblNbMediasVus.setText("Médias vus : " + utilisateur.getMediaVus().getNombreMedias());
        lblNbSuivis.setText("Utilisateurs suivis : " + utilisateur.getPersoSuit().getNombrePersonnesSuivies());
        lblNbListes.setText("Listes créées : " + utilisateur.getListes().size());

        afficherListes(utilisateur);
        afficherPersosSuivies(utilisateur);
        rafraichirComboListes(utilisateur);
    }

    private void afficherListes(Utilisateur utilisateur) {
        modelNomsListes.clear();
        modelContenuListe.setRowCount(0);

        modelNomsListes.addElement("Médias vus");

        for (ListeMedia liste : utilisateur.getListes()) {
            modelNomsListes.addElement(liste.getNom());
        }

        listeNomsListes.setSelectedIndex(0);
    }

    private void rafraichirComboListes(Utilisateur utilisateur) {
        cbListeAjouterMedia.removeAllItems();

        cbListeAjouterMedia.addItem("Médias vus");

        for (ListeMedia liste : utilisateur.getListes()) {
            cbListeAjouterMedia.addItem(liste.getNom());
        }
    }

    private void afficherContenuListeSelectionnee() {
        int indexUtilisateur = cbUtilisateur.getSelectedIndex();
        int indexListe = listeNomsListes.getSelectedIndex();

        modelContenuListe.setRowCount(0);

        if (indexUtilisateur < 0 || indexListe < 0) {
            return;
        }

        Utilisateur utilisateur = utilisateurs.get(indexUtilisateur);

        ArrayList<Media> mediasAAfficher;

        if (indexListe == 0) {
            mediasAAfficher = utilisateur.getMediaVus().getMedias();
        } else {
            ListeMedia liste = utilisateur.getListes().get(indexListe - 1);
            mediasAAfficher = liste.getMedias();
        }

        for (Media m : mediasAAfficher) {
            String type = (m instanceof Film) ? "Film" : "Série";

            modelContenuListe.addRow(new Object[] {
                m.getTitre(),
                m.getAnnee(),
                type,
                m.getGenre(),
                m.getAverageScore()
            });
        }
    }

    private void afficherPersosSuivies(Utilisateur utilisateur) {
        modelPersosSuivies.setRowCount(0);

        for (Utilisateur u : utilisateur.getPersoSuit().getPersonnesSuivies()) {
            modelPersosSuivies.addRow(new Object[] { u.getPseudo() });
        }
    }

    private void rafraichirProfil() {
        int indexUtilisateur = cbUtilisateur.getSelectedIndex();

        if (indexUtilisateur >= 0) {
            afficherUtilisateur(indexUtilisateur);
        }
    }

    private ListeMedia chercherListe(Utilisateur utilisateur, String nomListe) {
        for (ListeMedia liste : utilisateur.getListes()) {
            if (liste.getNom().equalsIgnoreCase(nomListe)) {
                return liste;
            }
        }

        return null;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        int indexUtilisateur = cbUtilisateur.getSelectedIndex();

        if (indexUtilisateur < 0) {
            lblMessage.setText("Sélectionnez un utilisateur.");
            return;
        }

        Utilisateur utilisateur = utilisateurs.get(indexUtilisateur);

        if (e.getSource() == btnSuivre) {
            int indexSuivi = cbUtilisateurSuivi.getSelectedIndex();

            if (indexSuivi < 0) {
                lblMessage.setText("Sélectionnez un utilisateur à suivre.");
                return;
            }

            Utilisateur cible = utilisateurs.get(indexSuivi);

            if (cible == utilisateur) {
                lblMessage.setText("On ne peut pas se suivre soi-même.");
                return;
            }

            utilisateur.suitePerso(cible);

            lblMessage.setText("Utilisateur suivi.");
            rafraichirProfil();

        } else if (e.getSource() == btnCreerListe) {
            String nomListe = txtNomListe.getText().trim();

            if (nomListe.isEmpty()) {
                lblMessage.setText("Entrez un nom de liste.");
                return;
            }

            if (nomListe.equalsIgnoreCase("Médias vus")) {
                lblMessage.setText("La liste Médias vus existe déjà.");
                return;
            }

            ListeMedia listeTrouvee = chercherListe(utilisateur, nomListe);

            if (listeTrouvee != null) {
                lblMessage.setText("Cette liste existe déjà.");
                return;
            }

            ListeMedia nouvelleListe = new ListeMedia(nomListe, utilisateur);
            utilisateur.ajouterListe(nouvelleListe);

            txtNomListe.setText("");
            lblMessage.setText("Liste créée.");

            rafraichirProfil();

            int dernierIndex = modelNomsListes.getSize() - 1;
            listeNomsListes.setSelectedIndex(dernierIndex);
            cbListeAjouterMedia.setSelectedIndex(dernierIndex);

        } else if (e.getSource() == btnAjouterMediaListe) {
            int indexMedia = cbMediaAjouterListe.getSelectedIndex();
            int indexListe = cbListeAjouterMedia.getSelectedIndex();

            if (indexMedia < 0) {
                lblMessage.setText("Sélectionnez un média.");
                return;
            }

            if (indexListe < 0) {
                lblMessage.setText("Sélectionnez une liste.");
                return;
            }

            Media media = medias.get(indexMedia);

            if (indexListe == 0) {
                utilisateur.voirMedia(media);
                lblMessage.setText("Média ajouté dans Médias vus.");
            } else {
                ListeMedia liste = utilisateur.getListes().get(indexListe - 1);
                liste.addMedia(media);
                lblMessage.setText("Média ajouté dans la liste.");
            }

            rafraichirProfil();
            listeNomsListes.setSelectedIndex(indexListe);
            cbListeAjouterMedia.setSelectedIndex(indexListe);
            afficherContenuListeSelectionnee();
        }
    }

    public void refreshUtilisateurs() {
        String selectionActuelle = (String) cbUtilisateur.getSelectedItem();

        cbUtilisateur.removeAllItems();
        cbUtilisateurSuivi.removeAllItems();

        for (Utilisateur u : utilisateurs) {
            cbUtilisateur.addItem(u.toString());
            cbUtilisateurSuivi.addItem(u.toString());
        }

        if (selectionActuelle != null) {
            cbUtilisateur.setSelectedItem(selectionActuelle);
        }

        int index = cbUtilisateur.getSelectedIndex();

        if (index >= 0) {
            afficherUtilisateur(index);
        }
    }

    public JComboBox<String> getCbUtilisateur() {
        return cbUtilisateur;
    }

    public JTable getTableContenuListe() {
        return tableContenuListe;
    }

    public JTable getTablePersosSuivies() {
        return tablePersosSuivies;
    }

    public JButton getBtnSuivre() {
        return btnSuivre;
    }

    public JButton getBtnCreerListe() {
        return btnCreerListe;
    }

    public JButton getBtnAjouterMediaListe() {
        return btnAjouterMediaListe;
    }
}