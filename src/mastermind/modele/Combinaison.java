/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mastermind.modele;

/**
 *
 * @author cl261
 */
import java.util.Random;

public class Combinaison {

    //Les 6 couleurs autorisées 
    public static final String COULEURS = "RBVJOM";

    // Le code mastermind de 4 lettres ( on le met en private pour qu il ne soit pas changer apres creation)
    private final String code;

    //ici c'est le constructeur qui enregistre le code 
    public Combinaison(String code) {
        this.code = code;
    }

    //Ca retourne les 4 lettres dans l'ordre
    public String getCode() {
        return code;
    }

    //retourn la lettre a la position précise (0 à 3)
    public String couleurA(int position) {
        return String.valueOf(code.charAt(position));
    }

    //méthode valide, les gars elle sert a retourner rien si ya rien et elle met tout en masjuscule 
    public static String normaliser(String saisie) {
        if (saisie == null) {
            return "";
        }
        return saisie.replaceAll("\\s+", "").toUpperCase();
    }

    //methode qui regarde si la propo du joueur est OK, posez moi des questions si vous avez pas compris
    // j'ai pas compris la partie mais bon 
    public static boolean estValide(String saisie) {
        String norm = normaliser(saisie);
        if (norm.length() != 4) {
            return false;
        }
        for (int i = 0; i < 4; i++) {
            if (COULEURS.indexOf(norm.charAt(i)) == -1) {
                return false;
            }
        }
        return true;
    }
     

    // Méthode tirer
    public static Combinaison tirer(Random hasard) {
       String codeTire = ""; // la methode prends et choisi aleatoirement les couleurs pour les ranger dnas 
       for(int i = 0; i < 4; i++){
         int index = hasard.nextInt(COULEURS.length());
         codeTire += COULEURS.charAt(index);
       }
    
        return new Combinaison(codeTire);
    }
}
   
        
    
      
            
     
