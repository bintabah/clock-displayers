# Clock Displayers — Rendu de projet

**Module** : AOC — Architecture Orientée Composants
**Promotion** : M2 Informatique — ISTIC, Université de Rennes
**Enseignant** : Noël Plouzeau
**Année** : 2025–2026

## Auteurs

- AGBAHOLOU Romaric Armel
- Bah Hadja Sory Binta

---

## Description du projet

Implémentation d'un système d'afficheurs d'horloge basé sur les patterns de conception :

- **Observer** — le Capteur (sujet) notifie les Afficheurs (observateurs)
- **Proxy** — le Canal agit comme proxy asynchrone entre le Capteur et l'Afficheur
- **Strategy** — trois algorithmes de diffusion interchangeables (Atomique, Séquentielle, Par Époque)
- **Active Object** — le Canal exécute les mises à jour de façon asynchrone via un `ScheduledExecutorService`

---

## Livrables

| # | Livrable | Lien |
|---|----------|------|
| 1 | Document de conception | [docs/rendu/Document de conception.pdf](docs/rendu/Document%20de%20conception.pdf) |
| 2 | Document de validation (oracles pour les trois cohérences) | [VALIDATION_TESTS.md](VALIDATION_TESTS.md) |
| 3 | Code source Javadocé | [docs/index.html](docs/index.html) |
| 4 | Version exécutable (dépôt Git) | Ce dépôt — branche `develop` |

---

## Structure du projet

```
clock-displayers/
├── src/
│   └── fr/istic/aoc/clock/
│       ├── interfaces/     # Capteur, AlgoDiffusion, ObserverDeCapteur...
│       ├── classes/        # Canal, Afficheur, Clock, DiffusionAtomique...
│       └── tests/          # Tests JUnit (ClockTest, ClockTestSimple)
├── docs/
│   ├── rendu/              # Document de conception + diagramme de classes (PDF)
│   └── ...                 # JavaDoc générée
├── lib/
│   └── junit-platform-console-standalone-1.11.2.jar
├── VALIDATION_TESTS.md
└── README.md
```

---

## Compiler et lancer les tests

> **Prérequis** : Java [<!-- TODO: version Java utilisée -->] ou supérieur.

### Compilation

```bash
# Depuis la racine du projet
javac -cp lib/junit-platform-console-standalone-1.11.2.jar \
      -d out \
      $(find src -name "*.java")
```

### Exécution des tests

```bash
java -jar lib/junit-platform-console-standalone-1.11.2.jar \
     --class-path out \
     --scan-class-path
```

---

## Diagramme de classes

Voir [docs/rendu/Class Diagram AOC - Clock Displayers.pdf](docs/rendu/Class%20Diagram%20AOC%20-%20Clock%20Displayers.pdf)
