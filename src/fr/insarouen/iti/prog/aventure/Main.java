package fr.insarouen.iti.prog.aventure;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Collection;
import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import fr.insarouen.iti.prog.aventure.conditions.ConditionDeFin;
import fr.insarouen.iti.prog.aventure.data.Enregistreur;
import fr.insarouen.iti.prog.aventure.data.EnregistreurSerialisation;
import fr.insarouen.iti.prog.aventure.data.Lecteur;
import fr.insarouen.iti.prog.aventure.data.LecteurDescription;
import fr.insarouen.iti.prog.aventure.data.LecteurSerialisation;
import fr.insarouen.iti.prog.aventure.data.DataSetter;
import fr.insarouen.iti.prog.aventure.data.LecteurSQL;

import fr.insarouen.iti.prog.compil.compilation.configuration.Configuration;
import fr.insarouen.iti.prog.compil.compilation.arbreSyntaxiqueAbstrait.Affectation;
import fr.insarouen.iti.prog.compil.compilation.analyseurs.ParseException;
import fr.insarouen.iti.prog.compil.compilation.compilateur.ExceptionCompilation;
import fr.insarouen.iti.prog.compil.compilation.compilateur.LecteurCompil;
import fr.insarouen.iti.prog.compil.compilation.compilateur.MauvaisTypeException;

public class Main {
    private static String nomFichier;
    private static Lecteur lecteur=null;
    private static Enregistreur enregistreur=null;
    private static Simulateur simulateur=null;
    private static Monde monde=null;
    private static Collection<ConditionDeFin> conditionsDeFin=null;
    private static Scanner scanner = new Scanner(System.in);
	private static DataSetter enregistreurBD = null;
	private static LecteurSQL lecteurSQL = null;

    public static void main(String[] args) {
	while (true) {
	    System.out.println();
	    System.out.println();
	    System.out.println("0/ jouer un tour");
	    System.out.println("1/ jouer jusqu'à la fin sans possibilité d'arrêter");
	    System.out.println("2/ charger fichier de description");
	    System.out.println("3/ sauvegarder une partie");
	    System.out.println("4/ charger une sauvegarde");
		System.out.println("5/ sauvegarder la partie en cours sur la base de donnee");
		System.out.println("6/ charger partie depuis base de donnee");
		System.out.println("7/ charger partie depuis un ficier compil");
	    System.out.println("8/ quitter");
	    try {
		switch (scanner.nextInt()) {
		case 0:
		    if (simulateur == null) {
			System.out.println("Vous n'avez pas de partie en cours");
		    } else {
			simulateur.executerUnTour();
		    }
		    break;
		case 1:
		    if (simulateur == null) {
			System.out.println("Vous n'avez pas de partie en cours");
		    } else {
			simulateur.executerJusquALaFin();
		    }
		    break;
		case 2:
		    chargerFichierDescription();
			break;
		case 3:
		    sauvegarderFichierSerialisation();
		    break;
		case 4:
		    chargerFichierSerialisation();
		    break;
		case 5:
			sauvegarderPartieDansBD();
			break;
		case 6:
			chargerBD();
			break;
		case 7:
			chargerCompil();
			break;
		case 8:
		    scanner.close();
		    System.exit(1);
		    break;
		default:
		    System.err.println("Choisissez une valeur entre 1 et 8.");
		}
	    } catch (java.util.InputMismatchException e) {
		System.out.println("Saisie incorrecte");
		scanner.nextLine();
	    }
	}
    }

    public static void chargerFichierDescription() {
	System.out.println("Chargement d'un fichier textuel de description");
	System.out.print("Veuillez saisir le nom du fichier : ");
	nomFichier = scanner.next();
	try {
	    lecteur = new LecteurDescription(new FileReader(nomFichier));
	    monde = lecteur.getMonde();
	    conditionsDeFin = lecteur.getConditionsDeFin();
	    simulateur = new Simulateur(monde, conditionsDeFin);
	} catch (Throwable e) {
	    lecteur = null;
	    System.err.println("La lecture de votre fichier a rencontré un problème");
	    System.err.println(String.format("---> %s ",e.getMessage()));
	}
    }

    public static void sauvegarderFichierSerialisation() {
	System.out.println("Sauvegarde de la partie en cours");
	if (monde == null) {
	    System.out.println("Vous n'avez pas de partie en cours");
	} else {
	    System.out.print("Veuillez saisir le nom du fichier : ");
	    nomFichier = scanner.next();
	    try {
		enregistreur = new EnregistreurSerialisation(new ObjectOutputStream(new FileOutputStream(nomFichier)));
		enregistreur.enregistrer(monde,conditionsDeFin);
	    } catch (Throwable e) {
		enregistreur = null;
		System.err.println("La sauvegarde a rencontré un problème");
		System.err.println(String.format("---> %s ",e.getMessage()));
	    }
	}
    }

    public static void chargerFichierSerialisation() {
	System.out.println("Chargement d'une sauvegarde");
	System.out.print("Veuillez saisir le nom du fichier : ");
	nomFichier = scanner.next();
	try {
	    lecteur = new LecteurSerialisation(new ObjectInputStream(new FileInputStream(nomFichier)));
	    monde = lecteur.getMonde();
	    conditionsDeFin = lecteur.getConditionsDeFin();
	    simulateur = new Simulateur(monde, conditionsDeFin);
	} catch (Exception e) {
		switch (scanner.nextInt()) {
		case 0:
		    if (simulateur == null) {
			System.out.println("Vous n'avez pas de partie en cours");
		    } else {
			simulateur.executerUnTour();
		    }
		    break;
		case 1:
		    if (simulateur == null) {
			System.out.println("Vous n'avezencontré un problème");
	    System.err.println(e.getMessage());
	}
    }
	}
	}

	public static void sauvegarderPartieDansBD() {
	System.out.println("Sauvegarde de la partie en cours dans une base de donnee");
	if (monde == null) {
	    System.out.println("Vous n'avez pas de partie en cours");
	} else {
	    try {
		enregistreurBD = new DataSetter();
		enregistreurBD.enregistrer(monde);
	    } catch (Throwable e) {
		enregistreur = null;
		System.err.println("La sauvegarde a rencontré un problème");
		System.err.println(String.format("---> %s ",e.getMessage()));
	    }
	}
    }

	public static void chargerBD() {
		System.out.println("Chargement des donnees de la base de donnee");
		try {
		    LecteurSQL lecteurSQL = new LecteurSQL();
			monde = lecteurSQL.lecteurTables();
	
		    ArrayList<ConditionDeFin> conditionsDeFin = new ArrayList<ConditionDeFin>();
		    simulateur = new Simulateur(monde, conditionsDeFin);
		} catch (Exception e) {
			System.err.println(e.getMessage());
		}
	}

	private static void traiterFichier(String nomFichierTexte) throws ExceptionCompilation, Throwable{
        // List<Intervalle> positionsAffectation;
        try {
            // ExpressionRationnelle expressionRationnelle = new ExpressionRationnelle(expRationnelle);
            BufferedReader fluxTexte = new BufferedReader(new FileReader(nomFichierTexte));
            String txt = fluxTexte.lines().collect(Collectors.joining("\n"));
            Configuration cf = new Configuration(txt);
            System.out.println("nb affects : "+ cf.getAffectations().size());
            // for(Affectation a: cf.getAffectations()){
            //     System.out.println(a);
            // }
            fluxTexte.close();
            // while (ligne != null) {
            //     positionsExpressionRationnelle = expressionRationnelle.presences(ligne);
            //     if (!positionsExpressionRationnelle.isEmpty())
            //         System.out.println(ligne);
            //     ligne = fluxTexte.readLine();
            // }
            LecteurCompil l = new LecteurCompil(cf);
            l.startLecture();
            monde = l.getMonde();
            conditionsDeFin = l.getConditionsDeFin();
            simulateur = new Simulateur(monde, conditionsDeFin);
        } catch (FileNotFoundException e) {
            e.printStackTrace();    
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

	public static void chargerCompil(){

		System.out.println("Chargement d'une sauvegarde compil");
		System.out.print("Veuillez saisir le nom du fichier : ");
		nomFichier = scanner.next();
		try {
			traiterFichier(nomFichier);
			System.out.print("Fichier chargé avec succès");
		}
		catch (Exception e) {
			System.err.println(e.getMessage());
		}
		catch (Throwable e ){
			System.err.println(e.getMessage());
		}
		
	}
			
}