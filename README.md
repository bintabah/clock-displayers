## Docker configs (A EXECUTER IMPERATIVEMENT)
docker compose run --rm maven mvn -q -DskipTests package
docker compose up --build app

## Quelques commandes (PAS BESOIN - JUSTE UTILITAIRES)
| But | Commande | Ce qu’elle fait |
|---|---|---|
| Compiler + générer le JAR | `docker compose run --rm maven mvn package` | Compile ton code, exécute les tests par défaut, produit le `.jar` |
| Exécuter les tests seuls | `docker compose run --rm maven mvn test` | Lance les tests unitaires (JUnit) |
| Exécuter le `main` via Maven | `docker compose run --rm maven mvn exec:java -Dexec.mainClass="main.java.aoc.Clock"` | (Si tu as configuré `exec-maven-plugin`) — ça lance ta classe avec `main(...)` directement via Maven. |
| Démarrer l’application via Docker | `docker compose up --build app` | Construire l’image + lancer le conteneur avec ton app exécutable |
