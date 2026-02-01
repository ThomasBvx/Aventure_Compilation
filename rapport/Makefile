# pour les utilisateur du make file 
# commandes disponibles: 
#
#	all : génère le rapport Latex
#   doc : fait la même chose

all: Salle215_Grtt11_Bavoux_Bole-Feysot_Delaplace_Duqueh.pdf

doc: Salle215_Grtt11_Bavoux_Bole-Feysot_Delaplace_Duqueh.pdf

# on fait 2x la compilation vu que à la premiere compilation on créer le .out (definit les bookmark) et a la 2eme on l'utilise sinon on a pas de table des matière 
Salle215_Grtt11_Bavoux_Bole-Feysot_Delaplace_Duqueh.pdf : Salle215_Grtt11_Bavoux_Bole-Feysot_Delaplace_Duqueh.tex
	pdflatex Salle215_Grtt11_Bavoux_Bole-Feysot_Delaplace_Duqueh.tex
	pdflatex Salle215_Grtt11_Bavoux_Bole-Feysot_Delaplace_Duqueh.tex

clean:
	rm -f Salle215_Grtt11_Bavoux_Bole-Feysot_Delaplace_Duqueh.pdf
	rm -f Salle215_Grtt11_Bavoux_Bole-Feysot_Delaplace_Duqueh.aux
	rm -f Salle215_Grtt11_Bavoux_Bole-Feysot_Delaplace_Duqueh.log
	rm -f Salle215_Grtt11_Bavoux_Bole-Feysot_Delaplace_Duqueh.toc
	rm -f Salle215_Grtt11_Bavoux_Bole-Feysot_Delaplace_Duqueh.out
	
