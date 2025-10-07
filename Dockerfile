FROM maven:3.9.9-eclipse-temurin-23

<<<<<<< Updated upstream
# ---- RUN : JRE 23 ----
FROM eclipse-temurin:23-jre
=======
>>>>>>> Stashed changes
WORKDIR /app

COPY . /app

EXPOSE 8080

CMD ["mvn"]

