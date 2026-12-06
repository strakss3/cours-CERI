CREATE CUSTOMER     (nom, prenom, adresse, email, rib, formule, email)
CREATE COACH        (nom, prenom, liste_habilitation)
CHECK CUSTOMER      (nom, prenom)
CHECK COACH         (nom, prenom)
BOOK                (date, creneau)
CHECK
CANCEL

(BOOK/CHECK/CANCEL)_SESSION permettant la gestion d'un cours collectif
(LOAN/RETURN) permettant la gestion de matériel