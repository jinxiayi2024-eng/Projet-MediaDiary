package vues;

import javax.swing.*;

import java.awt.*;
import java.awt.event.*;
import java.io.*;
import modeles.*;
import java.util.ArrayList;

/**
 * Fenêtre principale de l'application MediaDiary.
 * Initialise les données (depuis le fichier de sauvegarde ou la factory),
 * affiche les différents panneaux et sauvegarde les données à la fermeture.
 *
   @author jiayaoli
 */
public class VuePrincipale extends JFrame {

    private ArrayList<Media> medias;
    private ArrayList<Utilisateur> utilisateurs;

    private PanelListeMedia panelListeMedia;
    private PanelUtilisateurs panelUtilisateurs;
    private PanelAjoutMedia panelAjoutMedia;
    private PanelAjoutUtilisateur panelAjoutUtilisateur;
    
    private static final String FICHIER_SAUVEGARDE = "diary.dat";

    /**
     * Constructeur de la fenêtre principale.
     * Charge les données depuis {@value #FICHIER_SAUVEGARDE} si le fichier existe,
     * sinon initialise avec les données par défaut de la factory.
     */
    public VuePrincipale() {
        // Charger ou initialiser les données
        if (!chargerDonnees()) {
            medias = FactoryMedia.createMediaListe();
            utilisateurs = FactoryMedia.createUtilisateur();
        }

        setTitle("MediaDiary");
        setSize(900, 600);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        
        // Création des panels
        panelListeMedia = new PanelListeMedia(medias, utilisateurs);
        panelUtilisateurs = new PanelUtilisateurs(utilisateurs, medias);
        panelAjoutMedia = new PanelAjoutMedia(medias, panelListeMedia);
        panelAjoutUtilisateur = new PanelAjoutUtilisateur(utilisateurs, panelUtilisateurs, panelListeMedia);

        // Onglets principaux
        JTabbedPane onglets = new JTabbedPane();
        onglets.addTab("Médias", panelListeMedia);
        onglets.addTab("Utilisateurs", panelUtilisateurs);
        onglets.addTab("Ajouter Média", panelAjoutMedia);
        onglets.addTab("Ajouter Utilisateur", panelAjoutUtilisateur);
        
        
        onglets.addChangeListener(e -> {
            if (onglets.getSelectedComponent() == panelListeMedia) {
            	panelListeMedia.refreshTable();
            }
        });

        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                sauvegarderDonnees();
                dispose();
                System.exit(0);
            }
        });

        add(onglets);
        setVisible(true);
    }

    /**
     * Tente de lire {@value #FICHIER_SAUVEGARDE} et d'en extraire
     * les listes de médias et d'utilisateurs.
     *
     * @return {@code true} si le chargement a réussi, {@code false} sinon
     */
    @SuppressWarnings("unchecked")
    private boolean chargerDonnees() {
        try (ObjectInputStream ois = new ObjectInputStream(
                new FileInputStream(FICHIER_SAUVEGARDE))) {
            medias       = (ArrayList<Media>)       ois.readObject();
            utilisateurs = (ArrayList<Utilisateur>) ois.readObject();
            return true;
        } catch (IOException | ClassNotFoundException e) {
            return false;
        }
    }

    /**
     * Sérialise les listes de médias et d'utilisateurs dans
     * diary.dat Affiche un message d'erreur si
     * la sauvegarde échoue.
     
    @author TianyiHUA
     */
    private void sauvegarderDonnees() {
        try (ObjectOutputStream oos = new ObjectOutputStream(
                new FileOutputStream(FICHIER_SAUVEGARDE))) {
            oos.writeObject(medias);
            oos.writeObject(utilisateurs);
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this,
                "Erreur lors de la sauvegarde : " + e.getMessage());
        }
    }
}
