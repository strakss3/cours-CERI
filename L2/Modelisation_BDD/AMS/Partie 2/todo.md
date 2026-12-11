```
CREATE CUSTOMER     (nom, prenom, adresse, email, rib, formule, email)
CREATE COACH        (nom, prenom, liste_habilitation)
CHECK CUSTOMER      (nom, prenom)
CHECK COACH         (nom, prenom)
BOOK SESSION        (date, creneau, id)
CHECK SESSION       (date)
CANCEL SESSION      (id)
LOAN                (nom, nom, prenom)
RETURN              (nom_article, nom_adherant, date)

(LOAN/RETURN) permettant la gestion de matériel
```