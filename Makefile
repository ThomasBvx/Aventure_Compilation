#make seulement pour la partie compilation

SRC=src
CLASSES_DEST=classes

PACKAGE_RACINE=fr/insarouen/iti/prog/compil
PACKAGE_COMPILATEUR=$(PACKAGE_RACINE)/compilation/compilateur
PACKAGE_AST=$(PACKAGE_RACINE)/compilation/arbreSyntaxiqueAbstrait
PACKAGE_ANALYSEURS=$(PACKAGE_RACINE)/compilation/analyseurs
PACKAGE_EXP=$(PACKAGE_RACINE)/compilation/configuration
PACKAGE_PAT=$(PACKAGE_RACINE)/patronsConception/visiteur

all: javacc javac

javacc: $(SRC)/$(PACKAGE_ANALYSEURS)/AnalyseurSyntaxique.java

javac: analyseurs ast compilateur configuration main

patrons: $(CLASSES_DEST)/$(PACKAGE_PAT)/Visitable.class $(CLASSES_DEST)/$(PACKAGE_PAT)/Visiteur.class 

main: $(CLASSES_DEST)/$(PACKAGE_RACINE)/compilation/Main.class

analyseurs: $(CLASSES_DEST)/$(PACKAGE_ANALYSEURS)/AnalyseurSyntaxique.class $(CLASSES_DEST)/$(PACKAGE_ANALYSEURS)/AnalyseurSyntaxiqueTokenManager.class $(CLASSES_DEST)/$(PACKAGE_ANALYSEURS)/ParseException.class $(CLASSES_DEST)/$(PACKAGE_ANALYSEURS)/SimpleCharStream.class $(CLASSES_DEST)/$(PACKAGE_ANALYSEURS)/Token.class $(CLASSES_DEST)/$(PACKAGE_ANALYSEURS)/TokenMgrError.class $(CLASSES_DEST)/$(PACKAGE_ANALYSEURS)/AnalyseurSyntaxiqueConstants.class

ast:  $(CLASSES_DEST)/$(PACKAGE_AST)/Concatenation.class $(CLASSES_DEST)/$(PACKAGE_AST)/Constante.class  $(CLASSES_DEST)/$(PACKAGE_AST)/Parametre.class  $(CLASSES_DEST)/$(PACKAGE_AST)/AppelFonction.class  $(CLASSES_DEST)/$(PACKAGE_AST)/Affectation.class

compilateur: $(CLASSES_DEST)/$(PACKAGE_COMPILATEUR)/LecteurCompil.class

configuration: $(CLASSES_DEST)/$(PACKAGE_EXP)/Configuration.class

$(SRC)/$(PACKAGE_ANALYSEURS)/AnalyseurSyntaxique.java: $(SRC)/$(PACKAGE_ANALYSEURS)/AnalyseurSyntaxique.jj
	javacc -OUTPUT_DIRECTORY=$(SRC)/$(PACKAGE_ANALYSEURS)/ $<

$(CLASSES_DEST)/%.class: $(SRC)/%.java
	javac -d $(CLASSES_DEST) -cp $(CLASSES_DEST) -sourcepath src $<

clean:
	rm -f $(SRC)/$(PACKAGE_ANALYSEURS)/*.java
	rm -rf $(CLASSES_DEST)/*