package vues;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import modeles.*;

public class PanelAjoutUtilisateur extends JPanel {

    public PanelAjoutUtilisateur(ArrayList<Utilisateur> utilisateurs,
                                  PanelUtilisateurs panelUtilisateurs,
                                  PanelListeMedia panelListeMedia) {
    	setLayout(new FlowLayout(FlowLayout.CENTER, 20, 40));

        JLabel lblPseudo = new JLabel("Pseudo :");

        JTextField txtPseudo = new JTextField();
        txtPseudo.setPreferredSize(new Dimension(200, 30));
        JButton btnAjouter   = new JButton("Ajouter");
        btnAjouter.setPreferredSize(new Dimension(120, 40));
        JLabel lblResultat   = new JLabel("");

        add(new JLabel("Pseudo :")); add(txtPseudo);
        add(btnAjouter);             add(lblResultat);

        btnAjouter.addActionListener(e -> {
            String pseudo = txtPseudo.getText().trim();

            if (pseudo.isEmpty()) {
                lblResultat.setText("Veuillez saisir un pseudo.");
                return;
            }

            for (Utilisateur u : utilisateurs) {
                if (u.getPseudo().equalsIgnoreCase(pseudo)) {
                    lblResultat.setText("Ce pseudo existe déjà.");
                    return;
                }
            }

            utilisateurs.add(new Utilisateur(pseudo));
            panelUtilisateurs.refreshUtilisateurs();
            panelListeMedia.refreshUtilisateurs();
            lblResultat.setText("✓ " + pseudo + " ajouté !");
            txtPseudo.setText("");
        });
    }
}
