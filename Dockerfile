FROM eclipse-temurin:21-jre-jammy
WORKDIR /app

# Mise a jour de securite des paquets systeme (corrige les CVE signalees par Trivy)
RUN apt-get update \
 && apt-get upgrade -y --no-install-recommends \
 && apt-get clean \
 && rm -rf /var/lib/apt/lists/*

# Utilisateur non-root (regle Sonar S6471 : ne pas executer le conteneur en root)
RUN groupadd --system app && useradd --system --gid app --no-create-home app

COPY --chown=app:app target/chrono-0.0.1-SNAPSHOT.jar app.jar
USER app

EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]

# Image de base : Linux jammy + JRE 21 (plus legere que le JDK, suffisante pour executer)
# WORKDIR /app : dossier de travail dans le conteneur
# RUN apt-get upgrade : installe les correctifs de securite Ubuntu (Trivy)
# COPY : copie le JAR genere par Maven dans l'image et le renomme en app.jar
# USER app : l'application tourne avec un utilisateur sans privileges
# EXPOSE 8080 : l'application ecoute sur le port 8080
# ENTRYPOINT : commande lancee au demarrage du conteneur (java -jar app.jar)