/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mastermind.modele;

import java.util.ArrayList;

/**
 *
 * @author cl261
 */
public class Partie {

    public static final int MAX_ESSAIS = 10;

    private final Combinaison secret;
    private final ArrayList<Essai> essais;
    private String etat;

    public Partie(Combinaison secret) {
        this.secret = secret;
        this.essais = new ArrayList<>();
        this.etat = "en cours";
    }

    public int getNombreEssais() {
        return essais.size();
    }

    public Essai getEssai(int i) {
        return essais.get(i);
    }

    public String getEtat() {
        return etat;
    }

    public boolean estTerminee() {
        return !"en cours".equals(etat);
    }

    public String getSecretRevele() {
        if (!estTerminee()) {
            return "????";
        }
        return secret.getCode();
    }

    public boolean proposer(String saisie) {
        if (estTerminee() || !Combinaison.estValide(saisie)) {
            return false;
        }

        Combinaison proposition = new Combinaison(Combinaison.normaliser(saisie));
        Resultat resultat = Evaluateur.evaluer(secret, proposition);
        essais.add(new Essai(proposition, resultat));

        if (resultat.getBienPlaces() == 4) {
            etat = "gagnee";
        } else if (essais.size() >= MAX_ESSAIS) {
            etat = "perdue";
        } else {
            etat = "en cours";
        }

        return true;
    }
}
