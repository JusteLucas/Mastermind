/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mastermind.modele;

/**
 *
 * @author cl261
 */
public class Resultat {

    private final int bienPlaces;
    private final int malPlaces;

    //  le constructeur qui reçoit les deux nombres produits par l'évaluateur
    public Resultat(int bienPlaces, int malPlaces) {
        this.bienPlaces = bienPlaces;
        this.malPlaces = malPlaces;
    }

    // retourne le nombre de correspondances exactes bien placés
    public int getBienPlaces() {
        return bienPlaces;
    }

    // retourne le nombre de correspondances de couleur mal placés
    public int getMalPlaces() {
        return malPlaces;

    }
}
