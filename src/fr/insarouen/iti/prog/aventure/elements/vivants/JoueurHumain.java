package fr.insarouen.iti.prog.aventure.elements.vivants;

import fr.insarouen.iti.prog.aventure.ITIAventureException;
import fr.insarouen.iti.prog.aventure.Monde;
import fr.insarouen.iti.prog.aventure.NomDEntiteDejaUtiliseDansLeMondeException;
import fr.insarouen.iti.prog.aventure.elements.ActivationException;
import fr.insarouen.iti.prog.aventure.elements.objets.Objet;
import fr.insarouen.iti.prog.aventure.elements.objets.ObjetNonDeplacableException;
import fr.insarouen.iti.prog.aventure.elements.structure.ObjetAbsentDeLaPieceException;
import fr.insarouen.iti.prog.aventure.elements.structure.Piece;
import fr.insarouen.iti.prog.aventure.elements.structure.PorteFermeException;
import fr.insarouen.iti.prog.aventure.elements.structure.PorteInexistanteDansLaPieceException;

import java.io.Serializable;
import java.lang.reflect.InvocationTargetException;

import java.io.Reader;
import java.io.IOException;
import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;
import java.util.Collection;
import java.util.Arrays;

import java.lang.reflect.Method;

/**
 * La classe <code>JoueurHumain</code> représente un joueur humain dans le jeu d'aventure.
 * Un joueur humain peut exécuter des commandes pour interagir avec le monde du jeu.
 * Cette classe hérite de <code>Vivant</code> et implémente <code>Serializable</code> pour permettre
 * la sérialisation des instances de joueur humain.
 */
public class JoueurHumain extends Vivant implements Serializable {

    /**
     * L'ordre actuel que le joueur humain doit exécuter.
     */
    private String ordre;

    /**
     * Les objets que le joueur possède.
     */
    private ArrayList<Objet> objets;
    private static JoueurHumain instance = null;

    /**
     * Construit un nouveau joueur humain avec un nom, des points de vie, des points de force,
     * une pièce de départ et une liste d'objets possédés.
     *
     * @param nom Le nom du joueur humain.
     * @param monde Le monde auquel le joueur appartient.
     * @param pointsVie Les points de vie du joueur.
     * @param pointsForce Les points de force du joueur.
     * @param piece La pièce de départ du joueur.
     * @param objets Les objets possédés par le joueur.
     * @throws NomDEntiteDejaUtiliseDansLeMondeException Si le nom du joueur est déjà utilisé dans le monde.
     */
    private JoueurHumain(String nom, Monde monde, int pointsVie, int pointsForce, Piece piece, Objet... objets) throws NomDEntiteDejaUtiliseDansLeMondeException {
        super(nom, monde, pointsVie, pointsForce, piece, objets);
    }

    /**
     * Implémente de desing pattern singleton pour le joueur humain 
     * @see Singleton
     * @param nom
     * @param monde
     * @param pointsVie
     * @param pointsForce
     * @param piece
     * @param objets
     * @return
     * @throws NomDEntiteDejaUtiliseDansLeMondeException
     */
    public static JoueurHumain getInstance(String nom, Monde monde, int pointsVie, int pointsForce, Piece piece, Objet... objets) throws NomDEntiteDejaUtiliseDansLeMondeException{
        if ( instance == null){
            instance = new JoueurHumain(nom,monde,pointsVie,pointsForce,piece,objets);
        }
        return instance; // utilisation : JoureurHumain h = JoueurHumain.getinstance(params);
    }

    public static void setNullJoueurHumain(){
        instance =null;
    }

    /**
     * Renvoie l'ordre actuel du joueur humain.
     *
     * @return L'ordre actuel du joueur.
     */
    public String getOrdre() {
        return this.ordre;
    }

    /**
     * Définit l'ordre actuel du joueur humain.
     *
     * @param ordre L'ordre à exécuter par le joueur.
     */
    public void setOrdre(String ordre) {
        this.ordre = ordre;
    }

    /**
     * Exécute la commande "prendre" pour ramasser un objet dans la pièce.
     *
     * @param nomObjet Le nom de l'objet à prendre.
     * @throws ObjetNonDeplacableException Si l'objet n'est pas déplaçable.
     * @throws ObjetAbsentDeLaPieceException Si l'objet n'est pas présent dans la pièce.
     */
    private void commandePrendre(String nomObjet) throws ObjetNonDeplacableException, ObjetAbsentDeLaPieceException {
        this.prendre(nomObjet);
    }

    /**
     * Exécute la commande "poser" pour déposer un objet dans la pièce.
     *
     * @param nomObjet Le nom de l'objet à poser.
     * @throws ObjetNonPossedeParLeVivantException Si le joueur ne possède pas l'objet.
     */
    private void commandePoser(String nomObjet) throws ObjetNonPossedeParLeVivantException {
        this.deposer(nomObjet);
    }

    /**
     * Exécute la commande "franchir" pour traverser une porte.
     *
     * @param nomPorte Le nom de la porte à franchir.
     * @throws PorteFermeException Si la porte est fermée.
     * @throws PorteInexistanteDansLaPieceException Si la porte n'existe pas dans la pièce.
     */
    private void commandeFranchir(String nomPorte) throws PorteFermeException, PorteInexistanteDansLaPieceException {
        this.franchir(nomPorte);
    }

    /**
     * Exécute la commande "ouvrir" pour ouvrir une porte sans utiliser d'objet.
     *
     * @param nomPorte Le nom de la porte à ouvrir.
     * @throws ActivationException Si l'activation de la porte échoue.
     * @throws PorteInexistanteDansLaPieceException Si la porte n'existe pas dans la pièce.
     */
    private void commandeOuvrirPorte(String nomPorte) throws ActivationException, PorteInexistanteDansLaPieceException {
        if (!this.getPiece().aLaPorte(nomPorte))
            throw new PorteInexistanteDansLaPieceException(String.format("%s ne possède pas %s", this.getPiece().getNom(), nomPorte));
        this.getPiece().getPorte(nomPorte).activer();
    }

    /**
     * Exécute la commande "ouvrir" pour ouvrir une porte en utilisant un objet.
     *
     * @param nomPorte Le nom de la porte à ouvrir.
     * @param nomObjet Le nom de l'objet à utiliser pour ouvrir la porte.
     * @throws ActivationException Si l'activation de la porte échoue.
     * @throws PorteInexistanteDansLaPieceException Si la porte n'existe pas dans la pièce.
     * @throws ObjetNonPossedeParLeVivantException Si le joueur ne possède pas l'objet.
     */
    private void commandeOuvrirPorte(String nomPorte, String nomObjet) throws ActivationException, PorteInexistanteDansLaPieceException, ObjetNonPossedeParLeVivantException {
        if (!this.possede(nomObjet))
            throw new ObjetNonPossedeParLeVivantException(String.format("%s ne possède pas %s", this.getNom(), nomObjet));
        if (!this.getPiece().aLaPorte(nomPorte))
            throw new PorteInexistanteDansLaPieceException(String.format("%s ne possède pas %s", this.getPiece().getNom(), nomPorte));
        this.getPiece().getPorte(nomPorte).activerAvec(this.getObjet(nomObjet));
    }

    /**
     * Exécute l'ordre actuel du joueur humain.
     * Cette méthode analyse l'ordre et appelle la méthode correspondante pour exécuter la commande.
     *
     * @throws ITIAventureException Si l'exécution de l'ordre échoue.
     */
    @Override
    public void executer() throws ITIAventureException {
        Scanner scanner = new Scanner(this.ordre);
        String methodeStr = "commande" + scanner.next();
        List<String> params = new ArrayList<>();
        while (scanner.hasNext()) {
            String token = scanner.next();
            if (!token.equals("avec")) {
                params.add(token);
            }
        }
        String[] args = params.toArray(new String[0]);
        Class<?>[] tabString = new Class<?>[params.size()];
        Arrays.fill(tabString, String.class);
        try {
            Method methode = this.getClass().getDeclaredMethod(methodeStr, tabString);
            methode.invoke(this, (Object[]) args);
        } catch (NoSuchMethodException e) {
            throw new ITIAventureException(String.format("Impossible de trouver la méthode " + methodeStr + params));
        } catch (InvocationTargetException e) {
            if (e.getMessage() == null){
                System.err.println(e.getCause().getMessage());
            }
            else {
                System.err.println(e.getMessage());
            }
        } catch (Exception e) {
            throw new CommandeImpossiblePourLeVivantException(String.format("Il n'est pas possible d'exécuter l'ordre " + methodeStr));
        }
    }

    /**
     * Renvoie une représentation sous forme de chaîne de caractères du joueur humain.
     *
     * @return Une chaîne de caractères représentant le joueur humain et ses attributs.
     */
    @Override
    public String toString() {
        String res = "";
        res += this.getNom() + " :\n";
        res += "Objets possédés : \n";
        for (Objet o : this.getObjets()) {
            res += "\t" + o.getNom() + "\n";
        }
        res += "Points de vie : " + this.getPointVie() + "\n";
        res += "Points de force : " + this.getPointForce() + "\n";
        res += "Pièce du joueur : " + this.getPiece().toString();
        return res;
    }
}