# Apprendre Spring Boot — inventaire de véhicules

Ce projet est un support pratique pour **apprendre Spring Boot** en construisant progressivement une API REST de gestion de véhicules. Il prend comme contexte l’inventaire d’un concessionnaire à Valenciennes.

Le périmètre actuel est volontairement simple : enregistrer les véhicules et réaliser les opérations CRUD (créer, consulter, modifier et supprimer). Chaque véhicule contient une marque, un modèle, une année et une immatriculation. Ce projet n’implémente pas encore la gestion des prix, des photos, du kilométrage, des utilisateurs ou des ventes.

## Ce que le projet permet d’apprendre

- structurer une application Spring Boot en contrôleur, service, repository et entité ;
- exposer des endpoints REST et manipuler les réponses HTTP ;
- utiliser Spring Data JPA pour persister les données ;
- valider les entrées avec Jakarta Validation ;
- séparer les objets de transfert (DTO) du modèle de persistance ;
- configurer une connexion à MySQL ou MariaDB ;
- gérer les règles métier telles que l’unicité d’une immatriculation ;
- configurer le CORS pour permettre à un front-end autorisé d’appeler l’API.

## Technologies

- Java 21
- Spring Boot 4
- Spring Web MVC
- Spring Data JPA
- Jakarta Validation
- MySQL ou MariaDB
- Maven (le Maven Wrapper est inclus)

## Organisation du code

Les sources Java se trouvent dans `src/main/java/com/cwa/crud_java/` :

| Dossier ou fichier | Rôle |
| --- | --- |
| `controller/` | Endpoints HTTP de l’API |
| `service/` | Règles métier et coordination des opérations |
| `repository/` | Accès aux données avec Spring Data JPA |
| `entity/` | Entité persistée en base |
| `dto/` | Objets d’entrée et de sortie de l’API |
| `config/CorsConfig.java` | Autorise l’origine front-end configurée à appeler `/api/**` |
| `src/main/resources/application.properties` | Configuration Spring et connexion à la base |
| `src/test/` | Tests du projet |

`index.html` est une page pédagogique statique associée au projet ; l’application Java est l’API.

## Prérequis

- un JDK 21 ;
- une base MySQL ou MariaDB en cours d’exécution ;
- Docker uniquement si vous souhaitez construire l’image fournie.

La base `crud-java` doit exister avant le démarrage de l’application. Par exemple, dans MySQL ou MariaDB :

```sql
CREATE DATABASE `crud-java`;
```

## Configuration locale

La configuration par défaut est définie dans `src/main/resources/application.properties` :

- URL : `jdbc:mysql://localhost:3306/crud-java`
- utilisateur : `root`
- mot de passe : vide
- port HTTP : `8080`

Les valeurs peuvent être remplacées avec les variables `DB_URL`, `DB_USER`, `DB_PASSWORD` et `PORT`. Un fichier `.env` local à la racine est également importé s’il existe ; il est ignoré par Git. Ne publiez jamais de mot de passe ou d’autre secret dans le dépôt.

Exemple de fichier `.env` local à adapter à votre environnement :

```properties
DB_URL=jdbc:mysql://localhost:3306/crud-java
DB_USER=root
DB_PASSWORD=votre_mot_de_passe_local
PORT=8080
```

## Lancer l’application

Depuis la racine du dépôt :

```bash
./mvnw spring-boot:run
```

Sous Windows, utilisez `mvnw.cmd spring-boot:run`.

L’API écoute par défaut sur `http://localhost:8080`. L’endpoint `/` retourne un message de bienvenue au format JSON ; les opérations de gestion sont disponibles sous `/api/vehicules`.

## API des véhicules

| Méthode | URL | Fonction |
| --- | --- | --- |
| `GET` | `/api/vehicules` | Lister les véhicules |
| `GET` | `/api/vehicules/{id}` | Consulter un véhicule |
| `POST` | `/api/vehicules` | Créer un véhicule |
| `PUT` | `/api/vehicules/{id}` | Modifier un véhicule |
| `DELETE` | `/api/vehicules/{id}` | Supprimer un véhicule |

Exemple de création :

```bash
curl -X POST http://localhost:8080/api/vehicules \
  -H "Content-Type: application/json" \
  -d '{
    "marque": "Renault",
    "modele": "Clio",
    "annee": 2022,
    "immatriculation": "AB-123-CD"
  }'
```

Les champs requis sont `marque` et `modele` (80 caractères maximum), `annee` (entre 1886 et 2100) et `immatriculation` (20 caractères maximum). L’immatriculation doit être unique, sans distinction de casse.

> **À noter :** la propriété d’immatriculation des réponses API est actuellement sérialisée avec le nom `immatriculaion` (faute de frappe dans le DTO de réponse). Les requêtes de création et de modification attendent bien `immatriculation`. Cette incohérence pourra être corrigée dans une évolution du projet.

## CORS et front-end

La configuration actuelle autorise `https://parc-automobile.onrender.com` à appeler les routes `/api/**` avec les méthodes `GET`, `POST`, `PUT`, `DELETE` et `OPTIONS`. Si l’origine du front-end change, adaptez `CorsConfig.java`. Après un changement de configuration, redéployez l’API pour l’appliquer au serveur distant.

## Tests et empaquetage

Lancer les tests :

```bash
./mvnw test
```

Construire le projet sans exécuter les tests :

```bash
./mvnw -DskipTests package
```

Le test de contexte Spring peut nécessiter une base accessible, puisque l’application configure JPA au démarrage.

## Image Docker

Le `dockerfile` du dépôt construit l’application et l’exécute sur le port `8080` :

```bash
docker build -f dockerfile -t apprendre-springboot .
docker run --rm -p 8080:8080 \
  -e DB_URL='jdbc:mysql://hote-de-la-base:3306/crud-java' \
  -e DB_USER='utilisateur' \
  -e DB_PASSWORD='mot_de_passe' \
  apprendre-springboot
```

La base de données doit être accessible depuis le conteneur ; elle n’est pas incluse dans cette image.
