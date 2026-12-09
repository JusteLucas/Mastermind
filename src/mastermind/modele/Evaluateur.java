/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mastermind.modele;

/**
 *
 * @author lecomtelucas
 */
public class Evaluateur {

    public static Resultat evaluer(Combinaison secret, Combinaison proposition) {
        int bienPlaces = 0;
        int malPlaces = 0;
        int[] resteSecret = new int[6];
        int[] resteProp = new int[6];

        // 1er passage : bien placés, et on garde le reste
        for (int i = 0; i < 4; i++) {
            String s = secret.couleurA(i);
            String p = proposition.couleurA(i);
            if (s.equals(p)) {
                bienPlaces++;
            } else {
                resteSecret[Combinaison.COULEURS.indexOf(s)]++;
                resteProp[Combinaison.COULEURS.indexOf(p)]++;
            }
        }

        // 2e passage : mal placés
        for (int i = 0; i < 6; i++) {
            malPlaces += Math.min(resteSecret[i], resteProp[i]);
        }

        return new Resultat(bienPlaces, malPlaces);
    }

}
