/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package mastermind_lecomtelucas_priviteranicolas_assoulinealexander;

import mastermind.modele.Essai;

/**
 *
 * @author cl261
 */
public class Mastermind_LecomteLucas_PriviteraNicolas_AssoulineAlexander {

    /**
     * @param args the command line arguments
     */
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

}
