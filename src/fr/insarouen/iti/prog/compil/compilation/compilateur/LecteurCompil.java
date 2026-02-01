package fr.insarouen.iti.prog.compil.compilation.compilateur;

import fr.insarouen.iti.prog.compil.patronsConception.visiteur.Visiteur;
import fr.insarouen.iti.prog.aventure.Monde;
import fr.insarouen.iti.prog.aventure.MondeException;
import fr.insarouen.iti.prog.aventure.NomDEntiteDejaUtiliseDansLeMondeException;
import fr.insarouen.iti.prog.aventure.conditions.ConditionDeFin;
import fr.insarouen.iti.prog.aventure.conditions.ConditionDeFinVivantDansPiece;
import fr.insarouen.iti.prog.aventure.conditions.ConditionDeFinVivantPossedeObjets;
import fr.insarouen.iti.prog.aventure.elements.Entite;
import fr.insarouen.iti.prog.aventure.elements.Etat;
import fr.insarouen.iti.prog.aventure.elements.objets.serrurerie.Serrure;
import fr.insarouen.iti.prog.aventure.elements.objets.Objet;
import fr.insarouen.iti.prog.aventure.elements.objets.PiedDeBiche;
import fr.insarouen.iti.prog.aventure.elements.objets.serrurerie.Cle;
import fr.insarouen.iti.prog.aventure.elements.structure.Piece;
import fr.insarouen.iti.prog.aventure.elements.structure.Porte;
import fr.insarouen.iti.prog.aventure.elements.vivants.JoueurHumain;
import fr.insarouen.iti.prog.aventure.elements.vivants.Monstre;
import fr.insarouen.iti.prog.aventure.elements.vivants.Vivant;
import fr.insarouen.iti.prog.compil.compilation.arbreSyntaxiqueAbstrait.Affectation;
import fr.insarouen.iti.prog.compil.compilation.arbreSyntaxiqueAbstrait.AppelFonction;
import fr.insarouen.iti.prog.compil.compilation.arbreSyntaxiqueAbstrait.Parametre;
import fr.insarouen.iti.prog.compil.compilation.arbreSyntaxiqueAbstrait.Constante;
import fr.insarouen.iti.prog.compil.compilation.configuration.Configuration;
import fr.insarouen.iti.prog.aventure.EtatDuJeu;
import fr.insarouen.iti.prog.aventure.conditions.ConjonctionConditionDeFin;

import java.util.HashMap;
import java.util.Stack;
import java.util.List;
import java.util.ArrayList;

public class LecteurCompil implements Visiteur{

    private Configuration config;

    private Monde monde;

    private List<ConditionDeFin> conditions;

    private Stack<String> currentIds;

    private Stack<String> currentNFs;

    private Stack<List<Parametre>> currentParamLists;

    private HashMap<String, Object> variables;

    public LecteurCompil(Configuration config){
        this.config = config;
        this.monde = null;
        this.conditions = new ArrayList<ConditionDeFin>();
        this.currentIds = new Stack<String>();
        this.currentNFs = new Stack<String>();
        this.currentParamLists = new Stack<List<Parametre>>();
        this.variables = new HashMap<String, Object>();
    }

    public Monde getMonde(){
        return this.monde;
    }

    public List<ConditionDeFin> getConditionsDeFin(){
        return this.conditions;
    }

    public HashMap<String, Object> getVariables(){
        return this.variables;
    }

    public void startLecture() throws Throwable, ExceptionCompilation{
        this.visiter(this.config);
    }

    public void visiter(Configuration config) throws Throwable, ExceptionCompilation{
        for(Affectation aff: this.config.getAffectations()){
            aff.accepter(this);
            this.traiterCurrentAffectation();
        }
    }

    private String traiterCurrentAffectation() throws ExceptionCompilation, MondeException{
        List<Parametre> currentParamList = this.currentParamLists.peek();
        Entite currentEntite = null;
        Boolean succesCreationEntite = false;
        String currentNF = this.currentNFs.peek();
        String currentId = this.currentIds.peek();
        String idARetourner = null;
        // this.checkNbParamEtTypeParam();

        if(currentNF.equals("monde")){
            this.monde = new Monde(((String)((Constante)currentParamList.get(0).getParametre()).getConstante()));
            this.variables.put(currentId, this.monde);

        } else if(currentNF.startsWith("cdf")){
            if(!(currentNF.endsWith("conjonction")))
            {
                EtatDuJeu etatCondition = (EtatDuJeu)((Constante)currentParamList.get(0).getParametre()).getConstante();
                Object vivantCondition = this.variables.get((String)currentParamList.get(1).getParametre());
                if(vivantCondition == null){
                    throw new IdentifiantInconnuException("le vivant n existe pas pour la condition de fin");
                }
                Vivant vivantConditionVivant = (Vivant)vivantCondition;
                if(currentNF.endsWith("piece")){
                    Object pieceCondition = this.variables.get((String)currentParamList.get(2).getParametre());
                    if(pieceCondition == null){
                        throw new IdentifiantInconnuException("la piece n existe pas pour la cdf");
                    }
                    Piece pieceConditionPiece = (Piece)pieceCondition;
                    ConditionDeFinVivantDansPiece cdfVdp = new ConditionDeFinVivantDansPiece(etatCondition, vivantConditionVivant, pieceConditionPiece);
                    this.conditions.add(cdfVdp);
                    this.variables.put(currentId, cdfVdp);
                } else if(currentNF.endsWith("possede")){
                    Object objetCondition = this.variables.get((String)currentParamList.get(2).getParametre());
                    if(objetCondition == null){
                        throw new IdentifiantInconnuException("l objet n existe pas pour la cdf");
                    }
                    Objet objetConditionObjet = (Objet)objetCondition;
                    ConditionDeFinVivantPossedeObjets cdfVpo = new ConditionDeFinVivantPossedeObjets(etatCondition, vivantConditionVivant, objetConditionObjet);
                    this.conditions.add(cdfVpo);
                    this.variables.put(currentId, cdfVpo);
                }
            } else{
                EtatDuJeu etatCondition = (EtatDuJeu)((Constante)currentParamList.get(0).getParametre()).getConstante();
                ArrayList<ConditionDeFin> lConditionDeFins = new ArrayList<>();
                for(int i = 1; i < currentParamList.size(); i++){
                    Object cond = this.variables.get((String)currentParamList.get(i).getParametre());
                    if(cond == null){
                        throw new IdentifiantInconnuException("la condition n existe pas pour conjonction");
                    }
                    lConditionDeFins.add((ConditionDeFin)cond);
                }
                ConjonctionConditionDeFin ccdf = new ConjonctionConditionDeFin(etatCondition, lConditionDeFins.toArray(new ConditionDeFin[0]));
                this.conditions.add(ccdf);
                this.variables.put(currentId, ccdf);
            }

        } else{
            Monde mdChercheMonde = null;
            switch(currentNF){
                case "piece":
                    mdChercheMonde = this.checkMondeExiste();
                    String nomPiece = (String)((Constante)currentParamList.get(1).getParametre()).getConstante();
                    currentEntite = new Piece(nomPiece, mdChercheMonde);
                    succesCreationEntite = true;
                    break;
                case "porte":
                    mdChercheMonde = this.checkMondeExiste();
                    Boolean avecSerrure = false;
                    Serrure serrureSerr = null;
                    String nomPorte = (String)((Constante)currentParamList.get(1).getParametre()).getConstante();
                    Object piece1 = this.variables.get((String)currentParamList.get(2).getParametre());
                    Object piece2 = this.variables.get((String)currentParamList.get(3).getParametre());
                    if(piece1 == null || piece2 == null){
                        throw new IdentifiantInconnuException("Cet identifiant n'existe pas");
                    }
                    if(currentParamList.size() == 5){
                        avecSerrure = true;
                        Object serrure = this.variables.get((String)currentParamList.get(4).getParametre());
                        if(serrure == null){
                            throw new IdentifiantInconnuException("Cet identifiant n'existe pas");
                        }
                        serrureSerr = (Serrure)serrure;
                    }
                    Piece piece1Piece = (Piece)piece1;
                    Piece piece2Piece = (Piece)piece2;
                    if(avecSerrure){
                        currentEntite = new Porte(nomPorte, mdChercheMonde, serrureSerr, piece1Piece, piece2Piece);
                    } else{
                        currentEntite = new Porte(nomPorte, mdChercheMonde, piece1Piece, piece2Piece);
                    }
                    succesCreationEntite = true;
                    break;
                case "serrure":
                    mdChercheMonde = this.checkMondeExiste();
                    if(currentParamList.size() == 1){
                        currentEntite = new Serrure(mdChercheMonde);
                    } else{
                        currentEntite = new Serrure((String)currentParamList.get(1).getParametre(), mdChercheMonde);
                    }
                    succesCreationEntite = true;
                    break;
                case "cle":
                    Object porteCle = this.variables.get((String)currentParamList.get(0).getParametre());
                    Object pieceCle = this.variables.get((String)currentParamList.get(1).getParametre());
                    if(porteCle == null || pieceCle == null){
                        throw new IdentifiantInconnuException("Cet identifiant pour la cle n existe pas");
                    }
                    Porte porteClePorte = (Porte)porteCle;
                    Piece pieceClePiece = (Piece)pieceCle;
                    Cle laCle = porteClePorte.getSerrure().creerCle(currentId);
                    pieceClePiece.deposer(laCle);
                    currentEntite = laCle;
                    succesCreationEntite = true;
                    break;
                case "pied_de_biche":
                    mdChercheMonde = this.checkMondeExiste();
                    String nomPDB = (String)((Constante)currentParamList.get(1).getParametre()).getConstante();
                    currentEntite = new PiedDeBiche(nomPDB, mdChercheMonde);
                    succesCreationEntite = true;
                    break;
                case "humain":
                    mdChercheMonde = this.checkMondeExiste();
                    JoueurHumain joueurHumain = null;
                    Boolean aDesObjets = false;
                    String nomHumain = (String)((Constante)currentParamList.get(1).getParametre()).getConstante();
                    Integer pvHumain = (Integer)((Constante)currentParamList.get(2).getParametre()).getConstante();
                    Integer pfHumain = (Integer)((Constante)currentParamList.get(3).getParametre()).getConstante();
                    Object pieceHumain = this.variables.get((String)currentParamList.get(4).getParametre());
                    if(pieceHumain == null){
                        throw new IdentifiantInconnuException("piece n existe pas pour humain");
                    }
                    Piece pieceHumainPiece = (Piece)pieceHumain;
                    if(currentParamList.size() > 5){
                        aDesObjets = true;
                    }
                    ArrayList<Objet> objetsHumain = new ArrayList<Objet>();
                    for(Integer i = 5; i < currentParamList.size(); i++){
                        Object objetHumain = this.variables.get((String)currentParamList.get(i).getParametre());
                        if(objetHumain == null){
                            throw new IdentifiantInconnuException("objet n existe pas pour humain");
                        }
                        Objet objetHumainObjet = (Objet)objetHumain;
                        objetsHumain.add(objetHumainObjet);
                    }
                    if(aDesObjets){
                        joueurHumain = joueurHumain.getInstance(nomHumain, mdChercheMonde, pvHumain, pfHumain, pieceHumainPiece, objetsHumain.toArray(new Objet[0]));
                    } else{
                        joueurHumain = joueurHumain.getInstance(nomHumain, mdChercheMonde, pvHumain, pfHumain, pieceHumainPiece);
                    }
                    currentEntite = joueurHumain;
                    succesCreationEntite = true;
                    break;
                case "monstre":
                    mdChercheMonde = this.checkMondeExiste();
                    Boolean aDesObjetsM = false;
                    String nomMonstre = (String)((Constante)currentParamList.get(1).getParametre()).getConstante();
                    Integer pvMonstre = (Integer)((Constante)currentParamList.get(2).getParametre()).getConstante();
                    Integer pfMonstre = (Integer)((Constante)currentParamList.get(3).getParametre()).getConstante();
                    Object pieceMonstre = this.variables.get((String)currentParamList.get(4).getParametre());
                    if(pieceMonstre == null){
                        throw new IdentifiantInconnuException("piece n existe pas pour monstre");
                    }
                    Piece pieceMonstrePiece = (Piece)pieceMonstre;
                    if(currentParamList.size() > 5){
                        aDesObjetsM = true;
                    }
                    ArrayList<Objet> objetsMonstre = new ArrayList<Objet>();
                    for(Integer i = 5; i < currentParamList.size(); i++){
                        Object objetHumain = this.variables.get((String)currentParamList.get(i).getParametre());
                        if(objetHumain == null){
                            throw new IdentifiantInconnuException("objet n existe pas pour humain");
                        }
                        Objet objetHumainObjet = (Objet)objetHumain;
                        objetsMonstre.add(objetHumainObjet);
                    }
                    if(aDesObjetsM){
                        currentEntite = new Monstre(nomMonstre, mdChercheMonde, pvMonstre, pfMonstre, pieceMonstrePiece, objetsMonstre.toArray(new Objet[0]));
                    } else{
                        currentEntite = new Monstre(nomMonstre, mdChercheMonde, pvMonstre, pfMonstre, pieceMonstrePiece);
                    }
                    succesCreationEntite = true;
                    break;

            }
            if(succesCreationEntite){
                if(currentId == null){
                    this.variables.put(currentEntite.getNom(), currentEntite);
                    idARetourner = currentEntite.getNom();
                } else{
                    this.variables.put(currentId, currentEntite);
                }
                this.currentParamLists.pop();
                this.currentNFs.pop();
                this.currentIds.pop();
            }
        }
        return idARetourner;
    }

    private Monde checkMondeExiste() throws MondeInexistantException{
        String mdParam = (String)this.currentParamLists.peek().get(0).getParametre();
        Object mdCherche = this.variables.get(mdParam);
        if(mdCherche == null){
            throw new MondeInexistantException("Le monde nommé " + mdParam + " n'existe pas");
        }
        Monde mdChercheMonde = (Monde)mdCherche;
        return mdChercheMonde;
    }

    private void checkNbParamEtTypeParam() throws NombreParametreIncorrectException, MauvaisTypeException{
        List<Parametre> currentParamList = this.currentParamLists.peek();
        String currentNF = this.currentNFs.peek();
        Integer CPLsize = currentParamList.size();
        switch (currentNF){

            case "monde":
                if(CPLsize != 1){
                    throw new NombreParametreIncorrectException("La méthode monde n a pas eu le bon nombre de parametres, attendu : 1, a eu : " + CPLsize);
                }
                if(!(currentParamList.get(0).getParametre() instanceof Constante)){
                    throw new MauvaisTypeException("La méthode monde n pas eu le bon type de parametre 1, attendu : Constante, a eu : " + currentParamList.get(0).getParametre().getClass().getName());
                }
                if(!(((Constante)(currentParamList.get(0).getParametre())).getConstante() instanceof String)){
                    throw new MauvaisTypeException("La méthode monde n pas eu le bon type de parametre 1, attendu : String, a eu : " + ((Constante)(currentParamList.get(0).getParametre())).getConstante().getClass().getName());
                }
                break;

            case "piece":
                if (CPLsize < 2) {
                    throw new NombreParametreIncorrectException("La méthode piece n a pas eu le bon nombre de parametres, attendu : 2, a eu : " + CPLsize);
                }
                if (!(currentParamList.get(0).getParametre() instanceof Monde)) {
                    throw new MauvaisTypeException("La méthode piece n pas eu le bon type de parametre 1, attendu : Monde, a eu : " + currentParamList.get(0).getParametre().getClass().getName());
                }
                if (!(currentParamList.get(1).getParametre() instanceof Constante)) {
                    throw new MauvaisTypeException("La méthode piece n pas eu le bon type de parametre 2, attendu : Constante, a eu : " + currentParamList.get(1).getParametre().getClass().getName());
                }
                if (!(((Constante)(currentParamList.get(1).getParametre())).getConstante() instanceof String)) {
                    throw new MauvaisTypeException("La méthode piece n pas eu le bon type de parametre 2, attendu : String, a eu : " + ((Constante)(currentParamList.get(1).getParametre())).getConstante().getClass().getName());
                }
                for (Integer i = 2; i < CPLsize; i++) {
                    if (!(currentParamList.get(i).getParametre() instanceof Objet)) {
                        throw new MauvaisTypeException("La méthode piece n pas eu le bon type de parametre " + i + ", attendu : Objet, a eu : " + currentParamList.get(i).getParametre().getClass().getName());
                    }
                }
                break;

            case "serrure":
                if ((CPLsize == 1) || (CPLsize == 2)) {
                    if (!(currentParamList.get(0).getParametre() instanceof Monde)) {
                        throw new MauvaisTypeException("La méthode serrure n pas eu le bon type de parametre 1, attendu : Monde, a eu : " + currentParamList.get(0).getParametre().getClass().getName());
                    }
                } else {
                    if (CPLsize == 1) {
                        if (!(currentParamList.get(1).getParametre() instanceof Constante)) {
                            throw new MauvaisTypeException("La méthode serrure n pas eu le bon type de parametre 2, attendu : Constante, a eu : " + currentParamList.get(1).getParametre().getClass().getName());
                        }
                        if (!(((Constante)(currentParamList.get(1).getParametre())).getConstante() instanceof String)) {
                            throw new MauvaisTypeException("La méthode serrure n pas eu le bon type de parametre 2, attendu : String, a eu : " + ((Constante)(currentParamList.get(1).getParametre())).getConstante().getClass().getName());
                        }
                    } else {
                        throw new NombreParametreIncorrectException("La méthode serrure n a pas eu le bon nombre de parametres, attendu : 1 ou 2, a eu : " + CPLsize);
                    }
                }
                break;

            case "porte":
                if ((CPLsize == 4) || (CPLsize == 5)) {
                    if (!(currentParamList.get(0).getParametre() instanceof Monde)) {
                        throw new MauvaisTypeException("La méthode porte n pas eu le bon type de parametre 1, attendu : Monde, a eu : " + currentParamList.get(0).getParametre().getClass().getName());
                    }
                    if (!(currentParamList.get(1).getParametre() instanceof Constante)) {
                            throw new MauvaisTypeException("La méthode porte n pas eu le bon type de parametre 2, attendu : Constante, a eu : " + currentParamList.get(1).getParametre().getClass().getName());
                        }
                    if (!(((Constante)(currentParamList.get(1).getParametre())).getConstante() instanceof String)) {
                        throw new MauvaisTypeException("La méthode porte n pas eu le bon type de parametre 2, attendu : String, a eu : " + ((Constante)(currentParamList.get(1).getParametre())).getConstante().getClass().getName());
                    }
                    if (!(currentParamList.get(2).getParametre() instanceof Piece)) {
                        throw new MauvaisTypeException("La méthode porte n pas eu le bon type de parametre 3, attendu : Monde, a eu : " + currentParamList.get(2).getParametre().getClass().getName());
                    }
                    if (!(currentParamList.get(3).getParametre() instanceof Piece)) {
                        throw new MauvaisTypeException("La méthode porte n pas eu le bon type de parametre 4, attendu : Monde, a eu : " + currentParamList.get(3).getParametre().getClass().getName());
                    }
                    if (CPLsize == 5) {
                        if (!(currentParamList.get(4).getParametre() instanceof Serrure)) {
                            throw new MauvaisTypeException("La méthode porte n pas eu le bon type de parametre 5, attendu : Monde, a eu : " + currentParamList.get(4).getParametre().getClass().getName());
                        }
                    }
                } else {
                    throw new NombreParametreIncorrectException("La méthode porte n a pas eu le bon nombre de parametres, attendu : 4 ou 5, a eu : " + CPLsize);
                }
                break;

            case "pied_de_biche":
                if (CPLsize != 2) {
                    throw new NombreParametreIncorrectException("La méthode pied_de_biche n a pas eu le bon nombre de parametres, attendu : 2, a eu : " + CPLsize);
                }
                if (!(currentParamList.get(0).getParametre() instanceof Monde)) {
                    throw new MauvaisTypeException("La méthode pied_de_biche n pas eu le bon type de parametre 1, attendu : Monde, a eu : " + currentParamList.get(0).getParametre().getClass().getName());
                }
                if (!(currentParamList.get(1).getParametre() instanceof Constante)) {
                    throw new MauvaisTypeException("La méthode pied_de_biche n pas eu le bon type de parametre 2, attendu : Constante, a eu : " + currentParamList.get(1).getParametre().getClass().getName());
                }
                if (!(((Constante)(currentParamList.get(1).getParametre())).getConstante() instanceof String)) {
                    throw new MauvaisTypeException("La méthode pied_de_biche n pas eu le bon type de parametre 2, attendu : String, a eu : " + ((Constante)(currentParamList.get(1).getParametre())).getConstante().getClass().getName());
                }
                break;
            
            case "cle":
                if (CPLsize != 2) {
                    throw new NombreParametreIncorrectException("La méthode cle n a pas eu le bon nombre de parametres, attendu : 2, a eu : " + CPLsize);
                }
                if (!(currentParamList.get(0).getParametre() instanceof Porte)) {
                    throw new MauvaisTypeException("La méthode cle n pas eu le bon type de parametre 1, attendu : Porte, a eu : " + currentParamList.get(0).getParametre().getClass().getName());
                }
                if (!(currentParamList.get(1).getParametre() instanceof Piece)) {
                    throw new MauvaisTypeException("La méthode cle n pas eu le bon type de parametre 2, attendu : Piece, a eu : " + currentParamList.get(1).getParametre().getClass().getName());
                }
                break;
            
            case "monstre":
                if (CPLsize < 5) {
                    throw new NombreParametreIncorrectException("La méthode monstre n a pas eu le bon nombre de parametres, attendu : au moins 5, a eu : " + CPLsize);
                }
                if (!(currentParamList.get(0).getParametre() instanceof Monde)) {
                    throw new MauvaisTypeException("La méthode monstre n pas eu le bon type de parametre 1, attendu : Monde, a eu : " + currentParamList.get(0).getParametre().getClass().getName());
                }
                if (!(currentParamList.get(1).getParametre() instanceof Constante)){
                    throw new MauvaisTypeException("La méthode monstre n pas eu le bon type de parametre 2, attendu : Constante, a eu : " + currentParamList.get(1).getParametre().getClass().getName());
                }
                if (!(((Constante)(currentParamList.get(1).getParametre())).getConstante() instanceof String)) {
                    throw new MauvaisTypeException("La méthode monstre n pas eu le bon type de parametre 2, attendu : String, a eu : " + ((Constante)(currentParamList.get(1).getParametre())).getConstante().getClass().getName());
                }
                if (!(currentParamList.get(2).getParametre() instanceof Constante)){
                    throw new MauvaisTypeException("La méthode monstre n pas eu le bon type de parametre 3, attendu : Constante, a eu : " + currentParamList.get(2).getParametre().getClass().getName());
                }
                if (!(((Constante)(currentParamList.get(2).getParametre())).getConstante() instanceof Integer)) {
                    throw new MauvaisTypeException("La méthode monstre n pas eu le bon type de parametre 3, attendu : Integer, a eu : " + ((Constante)(currentParamList.get(2).getParametre())).getConstante().getClass().getName());
                }
                if (!(currentParamList.get(3).getParametre() instanceof Constante)){
                    throw new MauvaisTypeException("La méthode monstre n pas eu le bon type de parametre 4, attendu : Constante, a eu : " + currentParamList.get(3).getParametre().getClass().getName());
                }
                if (!(((Constante)(currentParamList.get(3).getParametre())).getConstante() instanceof Integer)) {
                    throw new MauvaisTypeException("La méthode monstre n pas eu le bon type de parametre 4, attendu : Integer, a eu : " + ((Constante)(currentParamList.get(3).getParametre())).getConstante().getClass().getName());
                }
                if (!(currentParamList.get(4).getParametre() instanceof Piece)) {
                    throw new MauvaisTypeException("La méthode monstre n pas eu le bon type de parametre 5, attendu : Piece, a eu : " + currentParamList.get(4).getParametre().getClass().getName());
                }
                for (Integer i = 5; i < CPLsize; i++) {
                    if (!(currentParamList.get(i).getParametre() instanceof Objet)) {
                        throw new MauvaisTypeException("La méthode monstre n pas eu le bon type de parametre " + i + ", attendu : Objet, a eu : " + currentParamList.get(i).getParametre().getClass().getName());
                    }
                }
                break;
            
            case "humain":
                if (CPLsize < 5) {
                    throw new NombreParametreIncorrectException("La méthode monstre n a pas eu le bon nombre de parametres, attendu : au moins 5, a eu : " + CPLsize);
                }
                if (!(currentParamList.get(0).getParametre() instanceof Monde)) {
                    throw new MauvaisTypeException("La méthode monstre n pas eu le bon type de parametre 1, attendu : Monde, a eu : " + currentParamList.get(0).getParametre().getClass().getName());
                }
                if (!(currentParamList.get(1).getParametre() instanceof Constante)){
                    throw new MauvaisTypeException("La méthode monstre n pas eu le bon type de parametre 2, attendu : Constante, a eu : " + currentParamList.get(1).getParametre().getClass().getName());
                }
                if (!(((Constante)(currentParamList.get(1).getParametre())).getConstante() instanceof String)) {
                    throw new MauvaisTypeException("La méthode monstre n pas eu le bon type de parametre 2, attendu : String, a eu : " + ((Constante)(currentParamList.get(1).getParametre())).getConstante().getClass().getName());
                }
                if (!(currentParamList.get(2).getParametre() instanceof Constante)){
                    throw new MauvaisTypeException("La méthode monstre n pas eu le bon type de parametre 3, attendu : Constante, a eu : " + currentParamList.get(2).getParametre().getClass().getName());
                }
                if (!(((Constante)(currentParamList.get(2).getParametre())).getConstante() instanceof Integer)) {
                    throw new MauvaisTypeException("La méthode monstre n pas eu le bon type de parametre 3, attendu : Integer, a eu : " + ((Constante)(currentParamList.get(2).getParametre())).getConstante().getClass().getName());
                }
                if (!(currentParamList.get(3).getParametre() instanceof Constante)){
                    throw new MauvaisTypeException("La méthode monstre n pas eu le bon type de parametre 4, attendu : Constante, a eu : " + currentParamList.get(3).getParametre().getClass().getName());
                }
                if (!(((Constante)(currentParamList.get(3).getParametre())).getConstante() instanceof Integer)) {
                    throw new MauvaisTypeException("La méthode monstre n pas eu le bon type de parametre 4, attendu : Integer, a eu : " + ((Constante)(currentParamList.get(3).getParametre())).getConstante().getClass().getName());
                }
                if (!(currentParamList.get(4).getParametre() instanceof Piece)) {
                    throw new MauvaisTypeException("La méthode monstre n pas eu le bon type de parametre 5, attendu : Piece, a eu : " + currentParamList.get(4).getParametre().getClass().getName());
                }
                for (Integer i = 5; i < CPLsize; i++) {
                    if (!(currentParamList.get(i).getParametre() instanceof Objet)) {
                        throw new MauvaisTypeException("La méthode monstre n pas eu le bon type de parametre " + i + ", attendu : Objet, a eu : " + currentParamList.get(i).getParametre().getClass().getName());
                    }
                }
                break;
            
            case "cdf_vivant_dans_piece":
                if (CPLsize != 3) {
                    throw new NombreParametreIncorrectException("La méthode cdf_vivant_dans_piece n a pas eu le bon nombre de parametres, attendu : 3, a eu : " + CPLsize);
                }
                if (!(currentParamList.get(0).getParametre() instanceof Constante)) {
                    throw new MauvaisTypeException("La méthode cdf_vivant_dans_piece n pas eu le bon type de parametre 1, attendu : Constante, a eu : " + currentParamList.get(0).getParametre().getClass().getName());
                }
                if (!(((Constante)(currentParamList.get(0).getParametre())).getConstante() instanceof EtatDuJeu)) {
                    throw new MauvaisTypeException("La méthode cdf_vivant_dans_piece n pas eu le bon type de parametre 1, attendu : EtatDuJeu, a eu : " + ((Constante)(currentParamList.get(0).getParametre())).getConstante().getClass().getName());
                }
                if (!(currentParamList.get(1).getParametre() instanceof Vivant)) {
                    throw new MauvaisTypeException("La méthode cdf_vivant_dans_piece n pas eu le bon type de parametre 2, attendu : Vivant, a eu : " + currentParamList.get(1).getParametre().getClass().getName());
                }
                if (!(currentParamList.get(2).getParametre() instanceof Piece)) {
                    throw new MauvaisTypeException("La méthode cdf_vivant_dans_piece n pas eu le bon type de parametre 3, attendu : Piece, a eu : " + currentParamList.get(2).getParametre().getClass().getName());
                }
                break;
            
            case "cdf_vivant_possede":
                if (CPLsize != 3) {
                    throw new NombreParametreIncorrectException("La méthode cdf_vivant_possede n a pas eu le bon nombre de parametres, attendu : 3, a eu : " + CPLsize);
                }
                if (!(currentParamList.get(0).getParametre() instanceof Constante)) {
                    throw new MauvaisTypeException("La méthode cdf_vivant_possede n pas eu le bon type de parametre 1, attendu : Constante, a eu : " + currentParamList.get(0).getParametre().getClass().getName());
                }
                if (!(((Constante)(currentParamList.get(0).getParametre())).getConstante() instanceof EtatDuJeu)) {
                    throw new MauvaisTypeException("La méthode cdf_vivant_possede n pas eu le bon type de parametre 1, attendu : EtatDuJeu, a eu : " + ((Constante)(currentParamList.get(0).getParametre())).getConstante().getClass().getName());
                }
                if (!(currentParamList.get(1).getParametre() instanceof Vivant)) {
                    throw new MauvaisTypeException("La méthode cdf_vivant_possede n pas eu le bon type de parametre 2, attendu : Vivant, a eu : " + currentParamList.get(1).getParametre().getClass().getName());
                }
                if (!(currentParamList.get(2).getParametre() instanceof Objet)) {
                    throw new MauvaisTypeException("La méthode cdf_vivant_possede n pas eu le bon type de parametre 3, attendu : Objet, a eu : " + currentParamList.get(2).getParametre().getClass().getName());
                }
                break;
            
            case "cdf_conjonction":
                if (CPLsize < 2) {
                    throw new NombreParametreIncorrectException("La méthode cdf_conjonction n a pas eu le bon nombre de parametres, attendu : au moins 2, a eu : " + CPLsize);
                }
                for (Integer i = 0; i < CPLsize; i++) {
                    if (!(currentParamList.get(1).getParametre() instanceof Constante)) {
                        throw new MauvaisTypeException("La méthode cdf_conjonction n pas eu le bon type de parametre " + i + ", attendu : Constante, a eu : " + currentParamList.get(i).getParametre().getClass().getName());
                    }
                    if (!(((Constante)(currentParamList.get(i).getParametre())).getConstante() instanceof ConditionDeFin)) {
                        throw new MauvaisTypeException("La méthode cdf_conjonction n pas eu le bon type de parametre " + i +", attendu : EtatDuJeu, a eu : " + ((Constante)(currentParamList.get(i).getParametre())).getConstante().getClass().getName());
                    }
                }
                break;
        }
    }

    public void visiter(Affectation aff) throws Throwable{
        this.currentIds.push(aff.getIdentifiant());
        aff.getAppelFonction().accepter(this);

    }

    public void visiter(AppelFonction appelFonction) throws Throwable{
        this.currentNFs.push(appelFonction.getNomFonction());
        this.currentParamLists.push(new ArrayList<Parametre>());
        for(Parametre p : appelFonction.getParams()){
            p.accepter(this);
        }
    }

    public void visiter(Parametre param) throws MondeInexistantException, NomDEntiteDejaUtiliseDansLeMondeException, Throwable{
        Object p = param.getParametre();
        // System.out.println(currentIds);
        // System.out.println(currentNFs);
        // System.out.println(currentParamLists);
        // System.out.println("\n\n");
        if(p instanceof String){
            this.currentParamLists.peek().add(param);
        } else if(p instanceof Constante){
            ((Constante)p).accepter(this);
        } else{
            ((AppelFonction)p).accepter(this);
            this.currentIds.push(null);
            String idFonctionAnonyme = this.traiterCurrentAffectation();
            this.currentParamLists.peek().add(new Parametre(idFonctionAnonyme));
            }
        }

    public void visiter(Constante cte){
        this.currentParamLists.peek().add(cte);
    }
}
