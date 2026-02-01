#!/bin/bash
echo deb
RESULTAT=0
((ls | grep src ) > /dev/null 2>&1) && RESULTAT=$((1+$RESULTAT))
((ls | grep classes ) > /dev/null 2>&1) && RESULTAT=$((1+$RESULTAT))

if [[ $RESULTAT -eq 2 ]] 
then 

    rm -rf classes/*
    javacc -OUTPUT_DIRECTORY=./src/fr/insarouen/iti/prog/compil/compilation/analyseurs ./src/fr/insarouen/iti/prog/compil/compilation/analyseurs/AnalyseurSyntaxique.jj
    javac -classpath ./classes -sourcepath ./src -d ./classes $(find ./src/ -name "*.java")
    echo fin
else
    echo "Tu ne te trouve pas à la racine du projet, vérifie les dossiers présents (repertoire classes et src indisponibles)"
fi
