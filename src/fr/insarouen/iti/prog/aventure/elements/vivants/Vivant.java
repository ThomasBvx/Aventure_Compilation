package fr.insarouen.iti.prog.aventure.elements.vivants;

import fr.insarouen.iti.prog.aventure.Monde;
import fr.insarouen.iti.prog.aventure.ITIAventureException;
import fr.insarouen.iti.prog.aventure.MondeException;
import fr.insarouen.iti.prog.aventure.elements.Entite;
import fr.insarouen.iti.prog.aventure.elements.objets.Objet;
import fr.insarouen.iti.prog.aventure.elements.structure.Piece;
import fr.insarouen.iti.prog.aventure.elements.structure.ObjetAbsentDeLaPieceException;
import fr.insarouen.iti.prog.aventure.elements.vivants.ObjetNonPossedeParLeVivantException;
import fr.insarouen.iti.prog.aventure.elements.objets.ObjetNonDeplacableException;
import java.lang.reflect.InvocationTargetException;
import fr.insarouen.iti.prog.aventure.elements.structure.VivantAbsentDeLaPieceException;

import java.util.List;
import java.util.ArrayList;
import java.util.Collection;

import fr.insarouen.iti.prog.aventure.elements.structure.Porte;
import fr.insarouen.iti.prog.aventure.elements.structure.PorteInexistanteDansLaPieceException;
import fr.insarouen.iti.prog.aventure.elements.structure.PorteFermeException;
import fr.insarouen.iti.prog.aventure.elements.Etat;
import fr.insarouen.iti.prog.aventure.elements.Executable;
import fr.insarouen.iti.prog.aventure.NomDEntiteDejaUtiliseDansLeMondeException;

/**
 * La classe <code>Vivant</code> représente un être vivant dans le monde d'aventure.
 * Elle permet de gérer les points de vie, la force, la pièce dans laquelle se trouve
 * le vivant ainsi que les objets qu'il possède.
 */
public abstract class Vivant extends Entite implements Executable{
    
    /**
     * Le nombre de points de vie du vivant.
     */
    protected int pointVie;

    /**
     * Le niveau de force du vivant.
     */
    protected int pointForce;

    /**
     * La pièce dans laquelle le vivant se trouve.
     */
    private Piece piece;

    /**
     * Les objets que le vivant possède.
     */
    private ArrayList<Objet> objets;

    /**
     * Constructeur permettant d'initialiser un vivant avec un nom, un monde, 
     * des points de vie, une force, une pièce et une liste d'objets.
     *
     * @param nom     Le nom du vivant.
     * @param monde   Le monde dans lequel le vivant évolue.
     * @param pointVie Le nombre de points de vie du vivant.
     * @param pointForce Le niveau de force du vivant.
     * @param piece   La pièce où le vivant se trouve.
     * @param objet   Les objets que le vivant possède.
     */
    public Vivant(String nom, Monde monde, int pointVie, int pointForce, Piece piece, Objet... objet) throws NomDEntiteDejaUtiliseDansLeMondeException{
        super(nom, monde);
        this.pointVie = pointVie;
        this.pointForce = pointForce;
        this.piece = piece;
        this.objets = new ArrayList<>();
        for(Objet o : objet){
            this.objets.add(o);
        }
        piece.vivants.add(this);
    }

    /**
     * Renvoie le nombre de points de vie du vivant.
     * 
     * @return Le nombre de points de vie du vivant.
     */
    public int getPointVie(){
        return this.pointVie;
    }

    /**
     * Renvoie le nombre de points de force du vivant.
     * 
     * @return Le nombre de points de force du vivant.
     */
    public int getPointForce(){
        return this.pointForce;
    }

    /**
     * Teste si le vivant est mort ou non.
     * 
     * @return Un bouléen, vrai si le vivant est mort faux sinon.
     */
    public boolean estMort(){
        return this.getPointVie() <= 0;
    }

    /**
     * Permet au vivant de prendre un objet spécifié.
     * 
     * @param objet L'objet à prendre.
     */
    public void prendre(Objet objet) throws ObjetAbsentDeLaPieceException, ObjetNonDeplacableException{
        Objet tempObjet = this.piece.retirer(objet);
        if (tempObjet != null) {
            this.objets.add(tempObjet);
        }
    }


    /**
     * Permet au vivant de prendre un objet en fonction de son nom.
     *
     * @param nom Le nom de l'objet à prendre.
     */
    public void prendre(String nom) throws ObjetAbsentDeLaPieceException, ObjetNonDeplacableException {
        Objet tempObjet = this.piece.retirer(nom);
        if (tempObjet != null) {
            this.objets.add(tempObjet);
        }
    }

    /**
     * Permet au vivant de déposer un objet qu'il possède dans la pièce.
     * 
     * @param objet L'objet à déposer.
     */
    public void deposer(Objet objet) throws ObjetNonPossedeParLeVivantException {
        if (!(this.possede(objet))) {
            throw new ObjetNonPossedeParLeVivantException(String.format("L'objet %s n'est pas possede par le vivant %s", objet.getNom(), this.getNom()));
        } else {
            this.piece.deposer(objet);
            int i = 0;
            boolean trouve = false;
            while (i < (this.objets.size()) && !trouve) {
                if(this.objets.get(i).equals(objet)){
                    this.objets.remove(i);
                    trouve = true;
                }
                i++;
            }
        }
    }

    /**
     * Permet au vivant de déposer un objet en fonction de son nom.
     *
     * @param nom Le nom de l'objet à déposer.
     */
    public void deposer(String nom) throws ObjetNonPossedeParLeVivantException {
        deposer(getObjet(nom));
    }

    /**
     * Vérifie si le vivant possède un objet spécifié.
     *
     * @param objet L'objet à vérifier.
     * @return <code>true</code> si l'objet est trouvé parmi les objets du vivant, sinon <code>false</code>.
     */
    public boolean possede(Objet objet) {
        boolean trouve = false;
        if (this.objets.size() != 0) {
            int i = 0;
            while ((i < this.objets.size()) && !(trouve)) {
                if (this.objets.get(i).equals(objet)) {
                    trouve = true;
                }
                i++;
            }
        }
        return trouve;
    }

    /**
     * Vérifie si le vivant possède un objet spécifié.
     *
     * @param nom Le nom de l'objet à vérifier.
     * @return <code>true</code> si l'objet est trouvé parmi les objets du vivant, sinon <code>false</code>.
     */
    public boolean possede(String nom){
        boolean trouve = false;
        if (this.objets.size() != 0) {
            int i = 0;
            while ((i < this.objets.size()) && !(trouve)) {
                if (this.objets.get(i).getNom().equals(nom)) {
                    trouve = true;
                }
                i++;
            }
        }
        return trouve;
    }

    /**
     * Définit la pièce dans laquelle se trouve l'objet courant. Si une nouvelle pièce est spécifiée,
     * l'objet courant est déplacé dans cette nouvelle pièce en appelant la méthode `entrer` de la pièce.
     * Si la pièce spécifiée est `null`, l'objet courant est retiré de la pièce actuelle en appelant
     * la méthode `sortir` de la pièce actuelle, à condition que l'objet courant soit effectivement
     * présent dans cette pièce.
     *
     * @param piece La nouvelle pièce dans laquelle déplacer l'objet courant. Si `null`, l'objet
     *              courant est retiré de la pièce actuelle.
     * @throws Error Si une exception de type `VivantAbsentDeLaPieceException` est levée lors de
     *               la tentative de retrait de l'objet courant de la pièce actuelle. Cette erreur
     *               indique une incohérence interne, car l'objet courant est supposé être présent
     *               dans la pièce actuelle avant d'être retiré.
     */
    public void setPiece(Piece piece) {
        if (piece != null) {
            piece.entrer(this);
        } else {
            Piece pieceCourante = this.piece;
            if ((pieceCourante != null) && (pieceCourante.contientVivant(this))) {
                try {
                    pieceCourante.sortir(this);
                } catch (VivantAbsentDeLaPieceException e) {
                    throw new Error("Ne devrait pas arriver", e);
                }
            }
        }
        this.piece = piece;
    }

    /**
     * Renvoie la piece dans laquelle se trouve le vivant.
     * 
     * @return la piece dans laquelle se trouve le vivant.
     */
    public Piece getPiece() {
        return this.piece;
    }

    /**
     * Récupère un objet par son nom parmi les objets du vivant.
     *
     * @param nomObjet Le nom de l'objet à récupérer.
     * @return L'objet correspondant au nom spécifié, ou <code>null</code> si aucun objet n'est trouvé.
     */
    public Objet getObjet(String nomObjet) throws ObjetNonPossedeParLeVivantException{
        for (Objet o : this.objets){
            if(o.getNom().equals(nomObjet)){
                return o;
            }
        }
        throw new ObjetNonPossedeParLeVivantException(String.format("L'objet %s n'est pas possede par le vivant %s", nomObjet, this.getNom()));
        
    }

    /**
     * Renvoie les objets que possède le vivant.
     * 
     * @return Une collection d'objets que possède le vivant.
     */
    public Collection<Objet> getObjets(){
        ArrayList<Objet> obj = new ArrayList<>();
        for(Objet o : this.objets){
            obj.add(o);
        }
        return obj;
    }

    /**
     * Permet au vivant de franchir une porte.
     *
     * @param porte La porte à franchir.
     * @throws PorteInexistanteDansLaPieceException Si la porte n'existe pas dans la pièce ou se trouve le vivant.
     * @throws PorteFermeException Si la porte à franchir est fermée ou vérouillée.
     */
    public void franchir(Porte porte) throws PorteInexistanteDansLaPieceException, PorteFermeException{
        if (!this.getPiece().aLaPorte(porte)) {
            throw new PorteInexistanteDansLaPieceException(String.format("Il n'existe pas de porte entre %s et %s", this.getPiece().getNom(), porte.getPieceAutreCote(this.getPiece())));
        }
        if(porte.getEtat() == Etat.FERME || porte.getEtat() == Etat.VERROUILLE) {
            throw new PorteFermeException("La porte reliant les deux pieces est fermée ou verrouillée");
        }
        porte.getPieceAutreCote(this.getPiece()).entrer(this);
    }

    /**
     * Permet au vivant de franchir une porte à partir du nom de la porte.
     *
     * @param nom Le nom de la porte à franchir.
     * @throws PorteInexistanteDansLaPieceException Si la porte n'existe pas dans la pièce ou se trouve le vivant.
     * @throws PorteFermeException Si la porte à franchir est fermée ou vérouillée.
     */
    public void franchir(String nom) throws PorteInexistanteDansLaPieceException, PorteFermeException{
        if (!this.getPiece().aLaPorte(nom)) {
            throw new PorteInexistanteDansLaPieceException(String.format("Il n'existe pas de porte %s", nom));
        }
        Porte porte = null;
        for (Porte p : this.getPiece().getPortes()) {
            if ((p.getNom()).equals(nom)) {
                porte = p;
            }
        }
        if((porte.getEtat()).equals(Etat.FERME)) {
            throw new PorteFermeException("La porte reliant les deux pieces est fermée");
        }
        porte.getPieceAutreCote(this.getPiece()).entrer(this);
    }

    /**
     * Retourne une chaîne de caractères représentant l'état du vivant.
     *
     * @return Une chaîne contenant les informations sur les points de vie, la force, la pièce et les objets du vivant.
     */
    public String toString() {
        String res = super.toString();
        res += String.format("\npointVie : %d\npointForce : %d\npiece : %s", this.pointVie, this.pointForce, this.piece.getNom());
        res += "\nObjets :";
        for(Objet o : this.objets){
            res += "\n  " + o.getNom();
        }
        return res;
    }

}
