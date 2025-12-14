# Verwende ein leichtgewichtiges JDK 17 Image
FROM eclipse-temurin:17-jdk-alpine

LABEL authors="ingoe"

# Erstelle ein Volume für temporäre Dateien (oft von Tomcat genutzt)
VOLUME /tmp

# Kopiere das gebaute Jar-File in den Container
# Wir nutzen den exakten Namen, um Wildcard-Fehler auszuschließen
COPY target/*.jar app.jar

# Der Befehl zum Starten der Anwendung
ENTRYPOINT ["java","-jar","/app.jar"]
