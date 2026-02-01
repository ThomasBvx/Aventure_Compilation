/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package fr.insarouen.iti.prog.compil.compilation;

import fr.insarouen.iti.prog.compil.compilation.configuration.Configuration;
import fr.insarouen.iti.prog.compil.compilation.arbreSyntaxiqueAbstrait.Affectation;
import fr.insarouen.iti.prog.compil.compilation.analyseurs.ParseException;
import fr.insarouen.iti.prog.compil.compilation.compilateur.ExceptionCompilation;
import fr.insarouen.iti.prog.compil.compilation.compilateur.LecteurCompil;
import fr.insarouen.iti.prog.compil.compilation.compilateur.MauvaisTypeException;

// import fr.insarouen.iti.compilation.pidoo.automate.LettreException;
// import fr.insarouen.iti.compilation.pidoo.expressionRationnelle.Intervalle;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.List;
import java.util.stream.Collectors;

public class Main {
    
    private static boolean parametresOK(String[] args) {
        if (args.length != 1)
            return false;
        File f = new File(args[0]);
        return f.exists();
    }
    
    private static void traiterFichier(String nomFichierTexte) throws ExceptionCompilation, Throwable{
        // List<Intervalle> positionsAffectation;
        try {
            // ExpressionRationnelle expressionRationnelle = new ExpressionRationnelle(expRationnelle);
            BufferedReader fluxTexte = new BufferedReader(new FileReader(nomFichierTexte));
            String txt = fluxTexte.lines().collect(Collectors.joining("\n"));
            Configuration cf = new Configuration(txt);
            System.out.println("nb affects : "+ cf.getAffectations().size());
            for(Affectation a: cf.getAffectations()){
                System.out.println(a);
            }
            fluxTexte.close();
            // while (ligne != null) {
            //     positionsExpressionRationnelle = expressionRationnelle.presences(ligne);
            //     if (!positionsExpressionRationnelle.isEmpty())
            //         System.out.println(ligne);
            //     ligne = fluxTexte.readLine();
            // }
            System.out.println("\n\nDebut tests lecteur \n\n");
            LecteurCompil l = new LecteurCompil(cf);
            System.out.println("apres instanciation lecteur");
            l.startLecture();
            System.out.println("apres startlecture");
            System.out.println(l.getMonde());
            System.out.println("la");
            System.out.println(l.getVariables());
            System.out.println("Debut tests cdf \n\n");
            System.out.println(l.getConditionsDeFin());
        } catch (FileNotFoundException e) {
            e.printStackTrace();    
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
    
    private static void afficherAide(){
        System.out.println("Utilisation : nomFichier");
    }
    
    /**
     * Programme principal
     * @param args : l'expression rationnelle et le nom du fichier
     * @throws ParseException
     */
    public static void main(String[] args) throws ParseException, ExceptionCompilation, Throwable{
        if (parametresOK(args)) 
            traiterFichier(args[0]);
        else
            afficherAide();
    }
}
