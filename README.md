# JobMatch — Assistant de Matching CV / Offres d'emploi (RAG & Spring AI)

Application full-stack de matching intelligent entre des CV (au format PDF) et des offres d'emploi. Le système combine l'ingestion documentaire, la recherche vectorielle / hybride avec **PostgreSQL + pgvector**, le reranking et les **sorties structurées (JSON)** via **Spring AI**, exposées à une interface **Angular**.

> **Confidentialité & données :** Ce projet utilise exclusivement un CV personnel fictif/anonymisé, des profils fictifs générés et des offres d'emploi publiques. Aucun CV de personne réelle n'est stocké ou traité sans anonymisation stricte.

---

## Fonctionnalités principales

- **Ingestion & extraction structurée** : Lecture de CV au format PDF via **Apache Tika** et extraction structurée des compétences, années/types d'expérience et niveau (Junior, Confirmé, Senior).
- **Recherche vectorielle & hybride** : Indexation des embeddings dans **PostgreSQL (`pgvector`)** pour retrouver les offres proches d'un CV (et inversement), avec recherche hybride (sémantique + mots-clés) et reranking.
- **Évaluation & explication (JSON structuré)** : Génération d'un rapport JSON validé contenant :
  - `match_score` (score global / LLM) vs `rule_score` (score déterministe basé sur les compétences communes),
  - `strengths` (points forts alignés avec l'offre),
  - `missing_skills` (compétences manquantes prioritaires),
  - `justification` (explication claire de l'adéquation ou des écarts).
- **Interface Angular** :
  - Dépôt et gestion des CV (PDF),
  - Liste des offres d'emploi classées par pertinence,
  - Vue détaillée d'un matching (scores comparés, compétences manquantes, justification).
- **Jeu d'évaluation (10 cas)** : Benchmark sur 10 scénarios CV / offre à réponse attendue connue, avec cible de cohérence **≥ 8 / 10**.

---

## Stack technique

- **Backend** : Java, Spring Boot, Spring AI (Structured Outputs, Embeddings, ChatClient)
- **Base de données** : PostgreSQL avec l'extension `pgvector`
- **Extraction documentaire** : Apache Tika
- **LLM / Embeddings** : API Claude / OpenAI ou **Ollama** en local
- **Frontend** : Angular
- **Outils & qualité** : Docker, Maven/Gradle, tests unitaires & d'intégration
