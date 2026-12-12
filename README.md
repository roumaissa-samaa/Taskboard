# TaskBoard

Application web de gestion de tâches (*to-do list*) réalisée avec **Jakarta Faces**.

Elle permet de créer, consulter, modifier et supprimer des tâches. Chaque tâche a un nom, une description, un statut (`TODO`, `DOING`, `DONE`) et une date d'échéance facultative.

## Fonctionnalités

- Liste des tâches regroupées par statut, sur 3 colonnes
- Création d'une tâche avec validation des saisies (champs obligatoires, longueur limitée)
- Détail d'une tâche : modification et suppression, avec gestion d'une tâche inexistante
- **Bonus :** date d'échéance avec convertisseur et validateur personnalisé (pas de date passée à la création), tâches en retard affichées en rouge, sauvegarde des tâches dans un fichier à l'arrêt de l'application (`@PreDestroy`)

## Technologies

- Java 17
- Jakarta EE 10 : Jakarta Faces (Facelets), CDI, Bean Validation
- Maven (archetype `jakartaee10-minimal`)
- Eclipse GlassFish 7
- Bootstrap 5 (chargé par CDN)



## Lancement

1. Construire le projet :
   ```
   mvn clean package
   ```
2. Déployer `target/taskboard.war` sur GlassFish 7, par exemple dans VS Code avec l'extension *Community Server Connectors* : clic droit sur le WAR, puis **Run on Server**.
3. Ouvrir l'application : http://localhost:8080/taskboard/