/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mastermind.modele;

import java.util.Random;

/**
 *
 * @author lecomtelucas
 */
public class Verification {

    public static void main(String[] args) {

        // le test 1
        System.out.println(Combinaison.COULEURS.charAt(0));
        System.out.println(Combinaison.COULEURS.charAt(5));
        System.out.println(Combinaison.COULEURS.indexOf('B'));
        System.out.println(Combinaison.COULEURS.indexOf('M'));
        System.out.println(Combinaison.COULEURS.indexOf('X'));

        //  le test 2 : accepter ou refuser
        System.out.println(Combinaison.estValide("rbrv"));  // true
        System.out.println(Combinaison.estValide("RRRR"));  // true
        System.out.println(Combinaison.estValide("RBR"));   // false
        System.out.println(Combinaison.estValide("RBRVX")); // false
        System.out.println(Combinaison.estValide("R?RV"));  // false
        System.out.println(Combinaison.estValide(""));      // false

        //  le test 3 : lire les positions (Page 8)
        String norm = Combinaison.normaliser(" r b r v ");
        Combinaison c = new Combinaison(norm);
        System.out.println(c.couleurA(0) + " " + c.couleurA(1) + " " + c.couleurA(2) + " " + c.couleurA(3));

        // test 4 : tirage aleatoire
        Combinaison alea = Combinaison.tirer(new Random(42));
        System.out.println("Tirage aleatoire : " + alea.getCode());

        // test 5 : l'évaluateur
        Resultat res1 = Evaluateur.evaluer(new Combinaison("RBRV"), new Combinaison("RBRV"));
        System.out.println("Victoire (4/0) -> BP: " + res1.getBienPlaces() + " | MP: " + res1.getMalPlaces());

        Resultat res2 = Evaluateur.evaluer(new Combinaison("RBRV"), new Combinaison("BRRR"));
        System.out.println("Doublons (1/2) -> BP: " + res2.getBienPlaces() + " | MP: " + res2.getMalPlaces());
    }

}
