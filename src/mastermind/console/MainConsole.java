/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mastermind.console;

import mastermind.modele.Essai;
import mastermind.modele.Partie;

/**
 *
 * @author alex nico lucas premiere console qui permet d'afficher le tableau
 *
 */
public class MainConsole {

    public static void afficherLigne(int numero, Essai essai) {
        if (essai == null) {
            System.out.println(numero + "|....| - | - ");
            return;
        }
        String code = essai.getProposition().getCode();
        int bp = essai.getResultat().getBienPlaces();
        int mp = essai.getResultat().getMalPlaces();

        System.out.println(numero + " | " + code + " | " + bp + " | " + mp);

    }

    public static void afficherPlateau(Partie partie) {
        System.out.println("Essai | Proposition |BP | MP");
        for (int i = 0; i < Partie.MAX_ESSAIS; i ++) {
            Essai essai;
            if (i < partie.getNombreEssais()) {
                essai = partie.getEssai(i);
            } else {
                essai = null;
            }
            afficherLigne(i + 1, essai);
        }
    }
}
