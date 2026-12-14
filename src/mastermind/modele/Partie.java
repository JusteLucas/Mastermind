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

}
