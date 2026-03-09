#!/bin/bash

# ==========================================================
#   Build automatique des classes Java + génération du WAR
#   Projet : LOCATION (location/*.java)
#   Auteur : Script généré par ChatGPT
# ==========================================================

echo "🔧 Compilation des classes Java..."

# Compilation des classes tools (si tu en as)
javac -d WEB-INF/classes -cp "lib/*:WEB-INF/classes" src/tools/*.java

# Compilation des classes LOCATION
javac -d WEB-INF/classes -cp "lib/*:WEB-INF/classes" src/backoffice/*.java

javac -d WEB-INF/classes -cp "lib/*:WEB-INF/classes" src/shop/*.java


echo "✔ Compilation terminée."

# Création du fichier WAR
echo "📦 Création de kiraro.war..."
jar -cvf kiraro.war *
    
echo "✔ gestion.war généré avec succès."

# Déploiement automatique dans Tomcat
echo "🚀 Déploiement du WAR dans Tomcat..."

TOMCAT_PATH="/home/brandy-allan/Documents/BOSY/RaTa/S2/apache-tomcat-9.0.104/webapps"

cp kiraro.war "$TOMCAT_PATH"

echo "✔ Déployé dans : $TOMCAT_PATH/kiraro.war"

echo "🎉 Build & déploiement terminés avec succès."
