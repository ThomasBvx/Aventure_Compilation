package fr.insarouen.iti.prog.aventure.elements.structure;

import fr.insarouen.iti.prog.aventure.elements.objets.Objet;
import fr.insarouen.iti.prog.aventure.elements.objets.ObjetNonDeplacableException;
import fr.insarouen.iti.prog.aventure.Monde;
import fr.insarouen.iti.prog.aventure.MondeException;
import fr.insarouen.iti.prog.aventure.elements.vivants.Vivant;
import fr.insarouen.iti.prog.aventure.elements.structure.Porte;
import fr.insarouen.iti.prog.aventure.elements.structure.PorteInexistanteDansLaPieceException;
import fr.insarouen.iti.prog.aventure.elements.structure.PorteFermeException;
import fr.insarouen.iti.prog.aventure.elements.Etat;
import fr.insarouen.iti.prog.aventure.NomDEntiteDejaUtiliseDansLeMondeException;

import java.util.List;
import java.util.ArrayList;
import java.util.Collection;

/**
 * La classe Piece représente une pièce dans un monde.
 * Une pièce peut contenir des objets et des vivants.
 */
public class Piece extends ElementStructurel{

    /**
     * Les objets présents dans la pièce.
     */
    private ArrayList<Objet> objets;
    
    /**
     * Les vivants présents dans la pièce.
     */
    public ArrayList<Vivant> vivants;
    
    /**
     * Les portes présentes dans la pièce.
     */
    private ArrayList<Porte> portes;


    /**
     * Constructeur de la classe Piece.
     *
     * @param nom   Le nom de la pièce.
     * @param monde Le monde auquel appartient la pièce.
     */
    public Piece(String nom, Monde monde) throws NomDEntiteDejaUtiliseDansLeMondeException{
        super(nom, monde);
        this.objets = new  ArrayList<>();
        this.vivants = new ArrayList<>();
        this.portes = new ArrayList<>();
    }

    /**
     * Vérifie si la pièce contient un objet donné.
     *
     * @param objet L'objet à rechercher.
     * @return true si l'objet est présent, false sinon.
     */
    public boolean contientObjet(Objet objet){
        boolean trouve = false;
        if (this.objets.size() != 0){
            int i = 0;
            while((i < this.objets.size()) && !(trouve)){
                if (this.objets.get(i).equals(objet)) {
                    trouve = true;
                }
                i++;
            }
        }
        return trouve;
    }

    /**
     * Vérifie si la pièce contient un objet avec un nom donné.
     *
     * @param nomObjet Le nom de l'objet à rechercher.
     * @return true si un objet portant ce nom est présent, false sinon.
     */
    public boolean contientObjet(String nomObjet) {
        boolean trouve = false;
        if (this.objets.size() != 0){
            int i = 0;
            while((i < this.objets.size()) && !(trouve)){
                if ((this.objets.get(i).getNom()).equals(nomObjet)) {
                    trouve = true;
                }
                i++;
            }
        }
        return trouve;
    }

    /**
     * Dépose un objet dans la pièce.
     *
     * @param objet L'objet à ajouter à la pièce.
     */
    public void deposer(Objet objet) {
        this.objets.add(0, objet);
    }

    /**
     * Retire un objet spécifique de la pièce.
     *
     * @param objet L'objet à retirer.
     * @return L'objet retiré, ou null s'il n'était pas présent.
     */
    public Objet retirer(Objet objet) throws ObjetAbsentDeLaPieceException, ObjetNonDeplacableException {
        int index = this.objets.indexOf(objet);
        if (index == -1) {
            throw new ObjetAbsentDeLaPieceException(String.format("L'objet %s n'existe pas dans la piece %s", objet.getNom(), this.getNom()));
        } else if (!objet.estDeplacable()){
            throw new ObjetNonDeplacableException("Cet objet n'est pas deplacable");
        }
         else {
            this.objets.remove(index);
        }
        return objet;
    }

    /**
     * Retire un objet par son nom de la pièce.
     *
     * @param nom Le nom de l'objet à retirer.
     * @return L'objet retiré, ou null s'il n'était pas présent.
     */
    public Objet retirer(String nom) throws ObjetAbsentDeLaPieceException, ObjetNonDeplacableException {
        Objet res = null;
        if (!(contientObjet(nom))) {
            throw new ObjetAbsentDeLaPieceException(String.format("L'objet %s n'existe pas dans la piece %s", nom, this.getNom()));
        } else {
            int index = 0;
            while (!(this.objets.get(index).getNom()).equals(nom)) {
                index++;
            }
            res = this.objets.get(index);
            if (!res.estDeplacable()){
                throw new ObjetNonDeplacableException("Cet objet n'est pas deplacable");
            }
            this.objets.remove(index);
        }
        return res;
    }


    /**
     * Retourne la liste des objets présents dans la pièce.
     *
     * @return Un tableau contenant les objets de la pièce.
     */
    public Collection<Objet> getObjets(){
        ArrayList<Objet> obj = new ArrayList<>();
        for(Objet o : this.objets){
            obj.add(o);
        }
        return obj;
    }

    /**
     * Vérifie si la pièce contient un vivant donné.
     *
     * @param vivant Le vivant à rechercher.
     * @return true si le vivant est présent, false sinon.
     */
    public boolean contientVivant(Vivant vivant){
        for(Vivant v : this.vivants){
            if(v.equals(vivant)){
                return true;
            }
        }
        return false;
    }

    /**
     * Vérifie si la pièce contient un vivant avec un nom donné.
     *
     * @param nomVivant Le nom du vivant à rechercher.
     * @return true si un vivant portant ce nom est présent, false sinon.
     */
    public boolean contientVivant(String nomVivant){
        for(Vivant v : this.vivants){
            if((v.getNom()).equals(nomVivant)){
                return true;
            }
        }
        return false;
    }

    /**
     * Fait entrer un vivant dans la pièce.
     *
     * @param vivant Le vivant entrant dans la pièce.
     */
    public void entrer(Vivant vivant){
        //rajouter le vivant dans la piece quand appelé par le constructeur

        if(!(this.contientVivant(vivant))){
            if(vivant.getPiece() != null){
                try{
                    //System.out.println(vivant.getPiece());
                    vivant.getPiece().sortir(vivant);
                } catch (VivantAbsentDeLaPieceException ex){
                    throw new Error("Ne devrait pas arriver ici", ex);
                }
            }
        this.vivants.add(vivant);
        vivant.setPiece(this);
        }
    }

    /**
     * Fait sortir un vivant de la pièce.
     *
     * @param vivant Le vivant à faire sortir.
     * @return Le vivant retiré, ou null s'il n'était pas présent.
     */
    public Vivant sortir(Vivant vivant) throws VivantAbsentDeLaPieceException{
        return this.sortir(vivant.getNom());
    }

    /**
     * Fait sortir un vivant de la pièce par son nom.
     *
     * @param nom Le nom du vivant à retirer.
     * @return Le vivant retiré, ou null s'il n'était pas présent.
     */
    public Vivant sortir(String nom) throws VivantAbsentDeLaPieceException {
        if (!(this.contientVivant(nom))) {
            throw new VivantAbsentDeLaPieceException(String.format("Le vivant %s n'est pas dans la piece %s.", nom, this.getNom()));
        } else {
            int index = 0;
            while (!(this.vivants.get(index).getNom()).equals(nom)) {
                index++;
            }
            Vivant res = this.vivants.get(index);
            this.vivants.remove(index);
            res.setPiece(null);
            return res;
        }
    }


    /**
     * Retourne la liste des vivants présents dans la pièce.
     *
     * @return Un tableau contenant les vivants présents dans la pièce.
     */
    public ArrayList<Vivant> getVivants(){
        ArrayList<Vivant> viv = new ArrayList<>();
        for(Vivant v : this.vivants){
            viv.add(v);
        }
        return viv;
    }

    /**
     * Ajoute une porte à la pièce.
     *
     * @param porte La porte à ajouter à la pièce.
    */
    protected void addPorte(Porte porte) {
        this.portes.add(porte);
    }

    /**
     * Teste si la pièce possède une porte particulière.
     *
     * @param porte La porte à tester.
     * @return Un bouléen, vrai si la pièce possède la porte, faux sinon.
     */
    public boolean aLaPorte(Porte porte) {
        for(Porte p : this.portes) {
            if(p.equals(porte)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Teste si la pièce possède une porte particulière à partir du nom de la porte.
     *
     * @param nomPorte Le nom de la porte à tester.
     * @return Un bouléen, vrai si la pièce possède la porte, faux sinon.
     */
    public boolean aLaPorte(String nomPorte) {
        for(Porte p : this.portes) {
            if(p.getNom().equals(nomPorte)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Retourne une porte de la pièce à partir du nom de la porte.
     *
     * @param nomPorte Le nom de la porte.
     * @return La porte, ou null si la porte n'existe pas dans la pièce.
     */
    public Porte getPorte(String nomPorte){
        for(Porte p : this.portes){
            if((p.getNom()).equals(nomPorte)){
                return p;
            }
        }
        return null;
    }

    /**
     * Retourne les portes de la pièce.
     *
     * @return Une collection de portes.
     */
    public Collection<Porte> getPortes() {
        ArrayList<Porte> res = new ArrayList<>();
        for(Porte p : this.portes){
            res.add(p);
        }
        return res;
    }

    /**
     * Retourne une représentation textuelle de la pièce avec ses objets et vivants.
     *
     * @return Une chaîne de caractères représentant la pièce.
     */
    public String toString() {
        String res = "";
        res += this.getNom() + " :\n";
        res += "Objets dans la piece :\n";
        for(Objet o : this.objets){
            res += "\t" + o.getNom() + "\n";
        }
        res += "Vivants dans la piece :\n";
        for(Vivant v : this.vivants){
            res += "\t" + v.getNom() + "\n";
        }
        res += "Portes dans la piece :\n";
        for(Porte p : this.portes){
            res += "\t" + p.getNom() + " " +p.getEtat() + "\n";
        }
        return res;
    }
}
