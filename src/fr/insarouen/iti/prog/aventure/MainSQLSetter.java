package fr.insarouen.iti.prog.aventure;

import fr.insarouen.iti.prog.aventure.Monde;
//import fr.insarouen.iti.prog.aventure.data.LecteurSQL;
import fr.insarouen.iti.prog.aventure.data.DataSetter;

import fr.insarouen.iti.prog.aventure.NomDEntiteDejaUtiliseDansLeMondeException;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Collection;
import java.util.Scanner;
import java.util.*;

import fr.insarouen.iti.prog.aventure.conditions.ConditionDeFin;
import fr.insarouen.iti.prog.aventure.data.EnregistreurSerialisation;
import fr.insarouen.iti.prog.aventure.data.Lecteur;
import fr.insarouen.iti.prog.aventure.data.LecteurDescription;
import fr.insarouen.iti.prog.aventure.data.LecteurSerialisation;
import fr.insarouen.iti.prog.aventure.data.LecteurSQL;

import java.sql.*;

public class MainSQLSetter  {
    private static String nomFichier;
    private static Lecteur lecteur=null;
    private static DataSetter enregistreur=null;
    private static Simulateur simulateur=null;
    private static Monde monde=null;
    private static Collection<ConditionDeFin> conditionsDeFin=null;
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
	while (true) {
	    System.out.println();
	    System.out.println();
	    System.out.println("0/ jouer un tour");
	    System.out.println("1/ jouer jusqu'à la fin sans possibilité d'arrêter");
	    System.out.println("2/ charger fichier de description");
	    System.out.println("3/ sauvegarder une partie");
	    System.out.println("4/ charger une sauvegarde");
	    System.out.println("5/ quitter");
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
		    scanner.close();
		    System.exit(1);
		    break;
		default:
		    System.err.println("Choisissez une valeur entre 1 et 5.");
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
	    try {
		enregistreur = new DataSetter();
		enregistreur.enregistrer(monde);
	    } catch (Throwable e) {
		enregistreur = null;
		System.err.println("La sauvegarde a rencontré un problème");
		System.err.println(String.format("---> %s ",e.getMessage()));
	    }
	}
    }

    public static void chargerFichierSerialisation() {
		System.out.println("Chargement d'une sauvegarde");
	
		try {
			LecteurSQL lecteurSQL = null;
	
		    lecteurSQL = new LecteurSQL();
			monde = lecteurSQL.lecteurTables();
	
		    conditionsDeFin = new ArrayList<ConditionDeFin>();
		    simulateur = new Simulateur(monde, conditionsDeFin);
		} catch (Exception e) {
			System.err.println(e.getMessage());
		}
    }
			
}