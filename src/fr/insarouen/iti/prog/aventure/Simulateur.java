package fr.insarouen.iti.prog.aventure;

import fr.insarouen.iti.prog.aventure.Monde;
import fr.insarouen.iti.prog.aventure.conditions.ConditionDeFin;
import fr.insarouen.iti.prog.aventure.EtatDuJeu;
import fr.insarouen.iti.prog.aventure.elements.vivants.JoueurHumain;
import fr.insarouen.iti.prog.aventure.elements.Entite;
import fr.insarouen.iti.prog.aventure.elements.Executable;
import java.util.Collection;
import java.util.List;
import java.util.Scanner;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;


/**
 * La classe <code>Simulateur</code> gère l'exécution du jeu d'aventure.
 * Elle permet de simuler les tours de jeu, d'exécuter les actions des entités exécutables,
 * et de vérifier les conditions de fin pour déterminer l'état du jeu.
 */
public class Simulateur {

    /**
     * Le monde dans lequel le jeu se déroule.
     */
    private Monde monde;

    /**
     * La collection des conditions de fin du jeu.
     */
    private Collection<ConditionDeFin> conditions;

    /**
     * L'état actuel du jeu (en cours, succès, échec).
     */
    private EtatDuJeu etat;

    /**
     * La collection des entités exécutables dans le monde.
     */
    private Collection<Executable> executables;

    /**
     * Constante pour la couleur verte dans la console.
     */
    private static final String GREEN = "\u001B[32m";

    /**
     * Constante pour la couleur rouge dans la console.
     */
    private static final String RED = "\u001B[31m";

    /**
     * Constante pour réinitialiser la couleur dans la console.
     */
    private static final String RESET = "\u001B[0m";

    /**
     * Construit un simulateur avec un monde et une collection de conditions de fin.
     *
     * @param monde Le monde dans lequel le jeu se déroule.
     * @param conditionsDeFin La collection des conditions de fin du jeu.
     */
    public Simulateur(Monde monde, Collection<ConditionDeFin> conditionsDeFin) {
        this.monde = monde;
        this.conditions = conditionsDeFin;
        this.etat = EtatDuJeu.ENCOURS;
        this.executables = this.monde.getExecutables();
    }

    /**
     * Exécute un tour de jeu.
     * Cette méthode demande les ordres aux joueurs humains, exécute les actions des entités exécutables,
     * et vérifie les conditions de fin pour mettre à jour l'état du jeu.
     *
     * @return L'état actuel du jeu après l'exécution du tour.
     */
    public EtatDuJeu executerUnTour() {
        if (this.etat.equals(EtatDuJeu.ENCOURS)) {
            for (Executable e : this.executables) {
                if (e instanceof JoueurHumain) {
                    System.out.println(((JoueurHumain) e).toString());
                    System.out.println("Ordre de " + ((JoueurHumain) e).getNom() + " :");
                    Scanner scanner = new Scanner(System.in);
                    String ordre = scanner.nextLine();
                    ((JoueurHumain) e).setOrdre(ordre);
                }
            }
            for (Executable e2 : this.executables) {
                try {
                    System.out.println("essaie d'exec\n\n");
                    e2.executer();
                } catch (ITIAventureException ex) {
                    System.out.println(ex.getMessage());
                }
            }
            for (ConditionDeFin c : this.conditions) {
                EtatDuJeu etatDeLaCondition = c.verifierCondition();
                if (!etatDeLaCondition.equals(EtatDuJeu.ENCOURS)) {
                    this.etat = etatDeLaCondition;
                }
                if (this.etat == EtatDuJeu.SUCCES) {
                    System.out.println(GREEN + "\nBravo, vous avez gagné!\n" + RESET);
                }
                if (this.etat == EtatDuJeu.ECHEC) {
                    System.out.println(RED + "\nDommage, vous avez perdu!\n" + RESET);
                }
            }
        }
        return this.etat;
    }

    /**
     * Exécute les tours de jeu jusqu'à ce que le jeu soit terminé (succès ou échec).
     */
    public void executerJusquALaFin() {
        do {
            executerUnTour();
        } while (this.etat.equals(EtatDuJeu.ENCOURS));
    }
}