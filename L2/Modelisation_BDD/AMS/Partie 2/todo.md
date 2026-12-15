## Tableau des commandes:
|Commande|Infos à demander|type de commandes|Fait|
|:--|:-:|:--|--:|
|CREATE CUSTOMER|nom prenom adresse email rib formule|INSERT Adherant <br> SELECT Formule|X|
|CREATE COACH|nom prenom habilitation(liste)|INSERT Coach <br> SELECT habilitation <br> INSERT Habilitation_coach|X|
|CHECK CUSTOMER|nom prenom|SELECT Adherant|X|
|CHECK COACH|nom prenom|SELECT Coach|X|
|CREATE SESSION|type date creneau coach salle capacite prix|INSERT Cours|X|
|BOOK SESSION|date creneau id|SELECT Cours <br> INSERT Reservation_cours|X|
|CHECK SESSION|date|SELECT Cours|X|
|CANCEL SESSION|id|DELETE Cours <br> DELETE Reservation_cours|X|
|LOAN|id(objet) nom prenom|SELECT Article_location <br> INSERT Historique_location <br> INSERT Historique_article_location|
|RETURN|id(object)| SELECT Historique_location <br> UPDATE Historique_location|

## To do

### Méthodes de la classe Gestion :
- Return le résultat d'une requête SELECT qui a 1 seul résultat
- Display dans le terminal le résultat d'un SELECT 

### Classes en lien avec les tables :
- Acces
- Adherant
- Article_location
- Coach
- Cours
- Habilitation_coach
- Historique_article_location
- Historique_location
- Login

- Reservation_cours

```sql
SELECT *
FROM Article_location a
WHERE NOT EXISTS (
    SELECT *
    FROM Historique_article_location hal
    NATURAL JOIN Historique_location hl
    WHERE hal.id_article_locat = a.id_article_locat
    AND hl.date_rendu IS NULL
);
```