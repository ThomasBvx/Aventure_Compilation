#!/bin/bash
RESULTAT=0
((ls | grep src ) > /dev/null 2>&1) && RESULTAT=$((1+$RESULTAT))
((ls | grep doc ) > /dev/null 2>&1) && RESULTAT=$((1+$RESULTAT))

if [[ $RESULTAT -eq 2 ]] 
then 

    rm -rf doc/*
    javadoc -d doc \
        -sourcepath src \
        -subpackages fr.insarouen.iti.prog.aventure
    open doc/index.html

else
    echo "Tu ne te trouve pas à la racine du projet, vérifie les dossiers présents (repertoire classes et src indisponibles)"
fi