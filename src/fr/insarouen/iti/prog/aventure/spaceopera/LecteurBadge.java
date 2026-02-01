package fr.insarouen.iti.prog.aventure.spaceopera;

import fr.insarouen.iti.prog.aventure.NomDEntiteDejaUtiliseDansLeMondeException;
import fr.insarouen.iti.prog.aventure.elements.ActivationImpossibleAvecObjetException;
import fr.insarouen.iti.prog.aventure.elements.ActivationImpossibleException;
import fr.insarouen.iti.prog.aventure.elements.Etat;
import fr.insarouen.iti.prog.aventure.elements.objets.Objet;
import fr.insarouen.iti.prog.aventure.elements.objets.serrurerie.Cle;
import fr.insarouen.iti.prog.aventure.elements.objets.serrurerie.Serrure;
import fr.insarouen.iti.prog.aventure.spaceopera.Badge;

public class LecteurBadge extends Serrure {
    
    private Badge cle;

    /**
     * Construit un nouveau lecteur badge avec un nom donné et l'associe à une galaxie.
     * Le lecteur badge est initialement verrouillée.
     *
     * @param monde Le monde auquel le lecteur badge appartient.
     * @throws NomDEntiteDejaUtiliseDansLeMondeException Si le nom du lecteur badge est déjà utilisé dans une galaxie.
     */
    public LecteurBadge(Galaxie g) throws NomDEntiteDejaUtiliseDansLeMondeException{
        super(g);
    }

    /**
     * Construit un nouveau lecteur badge avec un nom donné et l'associe à une galaxie.
     * Le lecteur badge est initialement verrouillée.
     *
     * @param nom Le nom du lecteur badge.
     * @param monde Le monde auquel le lecteur badge appartient.
     * @throws NomDEntiteDejaUtiliseDansLeMondeException Si le nom du lecteur badge est déjà utilisé dans une galaxie.
     */
    public LecteurBadge(String nom,Galaxie g) throws NomDEntiteDejaUtiliseDansLeMondeException{
        super(nom,g);
    }

    /**
     * Active le lecteur badge de manière autonome.
     * Cette méthode lève une exception car une lecteur badge ne peut pas être activée sans badge.
     *
     * @throws ActivationImpossibleException Si l'activation autonome n'est pas possible.
     */
    @Override
    public void activer() throws ActivationImpossibleException {
        throw new ActivationImpossibleException("On ne peut pas activer un LecteurBadge sans badge");
    }

    /**
     * Active le lecteur badge en utilisant un objet spécifique.
     * Si l'objet est le badge associée, le lecteur badge change d'état (verrouillée/déverrouillée).
     *
     * @param obj L'objet utilisé pour activer le lecteur badge.
     * @throws ActivationImpossibleAvecObjetException Si l'objet n'est pas le bon pour le lecteur badge.
     */
    @Override
    public void activerAvec(Objet obj) throws ActivationImpossibleAvecObjetException {
        if (obj.equals(this.cle)) {
            if (this.getEtat() == Etat.VERROUILLE) {
                this.setEtat(Etat.DEVERROUILLE);
            } else {
                this.setEtat(Etat.VERROUILLE);
            }
        } else {
            throw new ActivationImpossibleAvecObjetException("Ce n'est pas le bon badge pour ce lecteurBadge");
        }
    }

    /**
     * Vérifie si le lecteur badge peut être activée avec un objet spécifique.
     *
     * @param obj L'objet à vérifier.
     * @return <code>true</code> si l'objet est le badge associée au lecteur badge, <code>false</code> sinon.
     */
    @Override
    public boolean activableAvec(Objet obj) {
        return (obj != null && obj.equals(this.cle));
    }

    /**
     * Crée un badge pour ce lecteur de badge si il n'en a pas déjà un.
     *
     * @return Le badge créée, ou <code>null</code> si le lecteur badge a déjà un badge.
     * @throws NomDEntiteDejaUtiliseDansLeMondeException Si le nom généré pour le badge est déjà utilisé dans la galaxie.
     */
    @Override
    public Badge creerCle() throws NomDEntiteDejaUtiliseDansLeMondeException {
        if (this.cle == null) {
            this.cle = new Badge(this.getMonde().genererNom("badge"), (Galaxie)this.getMonde());
            return this.cle;
        } else {
            return null;
        }
    }

    /**
     * Renvoie le Badge associée à ce Lecteur badge.
     *
     * @return La clé associée, ou <code>null</code> si le Lecteur badge n'a pas de badge.
     */
    @Override
    public Badge getCle() {
        return this.cle;
    }
}
