package fr.insarouen.iti.prog.aventure;

import fr.insarouen.iti.prog.aventure.elements.Entite;
import fr.insarouen.iti.prog.aventure.elements.Executable;
import java.util.List;
import java.util.ArrayList;
import java.util.Random;
import java.io.Serializable;
import java.util.Collection;

/**
 * La classe Monde représente un univers dans lequel évoluent des entités.
 * Elle permet d'ajouter des entités et de les récupérer par leur nom.
 */
public class Monde implements Serializable{

    /**
     * Le nom du monde.
     */
    private String nom;

    /**
     * Les entités présentes dans le mondes.
     */
    private ArrayList<Entite> entites;

    /**
     * Constructeur de la classe Monde.
     *
     * @param nom Le nom du monde.
     */
    public Monde(String nom) {
        this.nom = nom;
        this.entites = new ArrayList<>();
    }

    /**
     * Ajoute une entité au monde.
     *
     * @param entite L'entité à ajouter.
     */
    public void ajouterEntite(Entite entite) throws EntiteDejaDansUnAutreMondeException, NomDEntiteDejaUtiliseDansLeMondeException{
        if(!((entite.getMonde().getNom()).equals(this.getNom()))){
            throw new EntiteDejaDansUnAutreMondeException(String.format("L'entite %s est deja dans un autre monde de nom %s", entite.getNom(), this.getNom()));
        }
        for(Entite e : this.entites){
            if(entite.getNom().equals(e.getNom())){
                throw new NomDEntiteDejaUtiliseDansLeMondeException(String.format("Une entite avec ce nom : %s est deja dans ce monde : %s", entite.getNom(), this.getNom()));
            }
        }
        this.entites.add(0, entite);
    }

    /**
     * Retourne le nom du monde.
     *
     * @return Le nom du monde.
     */
    public String getNom() {
        return this.nom;
    }

    /**
     * Recherche une entité par son nom.
     *
     * @param nom Le nom de l'entité recherchée.
     * @return L'entité trouvée, ou null si aucune entité ne correspond.
     */
    public Entite getEntite(String nom) {
        for(Entite e : this.entites){
            if(e.getNom().equals(nom)){
                return e;
            }
        }
        return null;
    }

    /**
     * Retourne les entités du monde.
     *
     * @return Une collection d'entités.
     */
    public Collection<Entite> getEntites(){
        ArrayList<Entite> res = new ArrayList<>();
        for(Entite e : this.entites){
            res.add(e);
        }
        return res;
    }

    /**
     * Génère un nom qui n'appartient pas déjà à une entité aléatoirement à partir d'un préfixe.
     *
     * @param prefixe Le préfixe du nom généré.
     * @return Une chaîne de caractère correspondant au nom généré.
     */
    public String genererNom(String prefixe){
        Random rand = new Random();
        boolean trouve;
        String nomAlea;
        do{
            trouve = false;
            int nb = rand.nextInt(1000);
            nomAlea = prefixe + String.valueOf(nb);
            for(Entite e : this.entites){
                if(e.getNom().equals(nomAlea)){
                    trouve = true;
                }
            }
        } while(trouve);
        return nomAlea;
    }

    /**
     * Retourne les entités qui sont des exécutables.
     *
     * @return Une collection d'exécutables.
     */
    public Collection<Executable> getExecutables(){
        List<Executable> res = new ArrayList<>();
        for(Entite e : this.getEntites()){
            if(e instanceof Executable){
                res.add((Executable)e);
            }
        }
        return res;
    } 

    /**
     * Retourne une représentation textuelle du monde et de ses entités.
     *
     * @return Une chaîne de caractères représentant le monde et ses entités.
     */
    public String toString() {
        String res = this.getNom();
        res += "\nEntités :";
        for(Entite e : this.entites){
            res += "\n " + e.getNom();
        }
        return res;
    }
}
