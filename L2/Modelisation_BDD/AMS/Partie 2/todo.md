## Tableau des commandes:
|Commande|Infos à demander|type de commandes|
|:--|:-:|:--|
|CREATE CUSTOMER|nom prenom adresse email rib formule|INSERT Adherant <br> SELECT Formule|
|CREATE COACH|nom prenom habilitation(liste)|INSERT Coach <br> SELECT habilitation <br> INSERT Habilitation_coach|
|CHECK CUSTOMER|nom prenom|SELECT Adherant|
|CHECK COACH|nom prenom|SELECT Coach|
|CREATE SESSION|type date creneau, coach, salle, capacite, prix|INSERT Cours|
|BOOK SESSION|date creneau id|SELECT Course <br> INSERT Reservation_cours|
|CHECK SESSION|date|SELECT Cours|
|CANCEL SESSION|id|DELETE Cours <br> DELETE Reservation_cours|
|LOAN|id(objet) nom prenom|SELECT Article_location <br> INSERT Historique_location <br> INSERT Historique_article_location|
|RETURN|id(object)| SELECT Historique_location <br> UPDATE Historique_location|

## Questions et autre:
Demander à Antoine pour avoir les résultats des requêtes comme :
```sql
SELECT id_adherant FROM Adherant WHERE prenom = 'John' AND nom = 'Doe';
```
Est ce que la méthode `public void displayTable(String table) throws SQLException` de `Gestion` est équivalent à faire la requête :
```sql
SELECT * FROM blabla;
```
