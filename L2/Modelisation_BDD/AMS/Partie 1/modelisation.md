# Modélisation :

## Entitées / attributs isolés :
- Accès |
- Adhérant |
- Article_achat |
- Article_location |
- Coach |
- Cours |
- Facture | 
- Formule |
- habilitation
- Historique_achat |
- Historique_location |
- Login |
- quantite_achat
- Salle |

## Squelette :
```
    Historique_achat | Adhérant | Formule |

    Historique_location | Adhérant | Formule |

    Cours | Salle |
          | Coach |
    
    Facture | Adhérant | Formule | 
    
    Article_achat |

    Article_location |

    Login | Accès |

    habilitation
    
    quantite_achat
```

<div style="page-break-after:always;"></div>

## Dépendances Fonctionnelles :

- **df01:** type_acces -> fiche_adherant, coordonnées_bancaires, logins_coachs_acceuils, historique_cours, changement_formule, desinscription_adherant, coordonnees_adherant_desinscrit, formules_tarifs, planning_cours_coll, reservation_perso, liste_inscrits_cours, fiches_coachs, habilitations_coachs, disponibilites_coachs, salles_espaces, catalogue_articles, stock_articles, historique_achats_prêts, retours_articles, factures.

- **df02:** id_adherant -> nom, prenom, adresse, email, RIB, id_formule, date_insciption, date_desinscription, date_modif_formule

- **df03:** id_article_achat -> nom, prix, stock

- **df04:** id_article_locat -> nom, prix, etat

- **df05:** id_coach -> nom, prenom

- **df06:** id_cours -> type_cours, date, creneau, id_coach, id_salle, capacite, prix

- **df07:** id_facture -> id_adherant, date

- **df08:** id_formule -> nom, acces, nbr_cours_coll, nbr_cours_part

- **df09:** id_hist_achat -> id_adherant, date

- **df10:** id_hist_locat -> id_adherant, date_location, date_rendu

- **df11:** identifiant -> password, type_acces

- **df12:** id_salle -> nom, type, capacite

## Dépendances Multivaluées :
    
- **dm01:** id_coach ->-> habilitation

- **dm02:** id_cours ->-> id_adherant(...)

- **dm03:** id_facture ->-> id_hist_achat(...)

- **dm04:** id_facture ->-> id_hist_locat(...)

- **dm05:** id_facture ->-> id_cours(...)

- **dm06:** id_hist_achat ->-> id_article_achat(...), quantite_achat

- **dm07:** id_hist_locat ->-> id_article_locat(...)

<div style="page-break-after:always;"></div>

## Arbre de décomposition :

```mermaid
flowchart TD
    R("R(id_article_achat(...), id_article_locat(...), id_cours(...), id_facture(...), id_hist_achat(...), id_hist_locat(...), identifiant(...), habilitation, quantite_achat) {df01-df12 dm01-dm07}")
    R1["R1(<u>id_coach</u>, <u>habilitation</u>) {}"]
    R2("R2(id_article_achat(...), id_article_locat(...), id_cours(...), id_facture(...), id_hist_achat(...), id_hist_locat(...), identifiant(...), quantite_achat) {df01-df12 dm02-dm05}")
    R3("R3(id_cours, id_adherant(...)) {df02, df08}")
    R4("R4(id_article_achat(...), id_article_locat(...), id_cours(...), id_facture(...), id_hist_achat(...), id_hist_locat(...), identifiant(...), quantite_achat) {df01, df03-df07, df09-df12 dm03-dm07}")
    R5["R5(<u>id_formule</u>, nom, acces, nbr_cours_coll, nbr_cours_part) {df08}"]
    R6("R6(id_cours, id_adherant(...)) {df02}")
    R7["R7(<u>id_adherant</u>, nom, prenom, adresse, email, RIB, id_formule, date_insciption, date_desinscription, date_modif_formule) {df02}"]
    R8["R8(<u>id_cours</u>, <u>id_adherant</u>) { }"]
    R9("R9(id_facture, id_hist_achat(...)) {df09}")
    R10("R10(id_article_achat(...), id_article_locat(...), id_cours(...), id_facture(...), id_hist_locat(...), identifiant(...), quantite_achat) {df01, df03-df07, df10-df12 dm04-dm07}")
    R11["R11(<u>id_hist_achat</u>, id_adherant, date) {df09}"]
    R12["R12(<u>id_facture</u>, <u>id_hist_achat</u>) { }"]
    R13("R13(id_facture, id_hist_locat(...)) {df10}")
    R14("R14(id_article_achat(...), id_article_locat(...), id_cours(...), id_facture(...), identifiant(...), quantite_achat) {df01, df03-df07, df11, df12 dm05-dm07}")
    R15["R15(<u>id_hist_locat</u>, id_adherant, date_location, date_rendu) {df10}"]
    R16["R16(<u>id_facture</u>, <u>id_hist_locat</u>) { }"]
    R17("R17(id_facture, id_cours(...)) {df05, df06, df12}")
    R18("R18(id_article_achat(...), id_article_locat(...), id_facture(...), identifiant(...), quantite_achat) {df01, df03, df04, df07, df11, dm06, dm07}")
    R19["R19(<u>id_coach</u>, nom, prenom) {df05}"]
    R20("R20(id_facture, id_cours(...)) {df06, df12}")
    R21["R21(<u>id_salle</u>, nom, type, capacite) {df12}"]
    R22("R22(id_facture, id_cours(...)) {df06}")
    R23["R23(<u>id_cours</u>, type_cours, date, creneau, id_coach, id_salle, capacite, prix) {df06}"]
    R24["R24(<u>id_facture</u>, <u>id_cours</u>) { }"]
    R25("R25(id_hist_achat, id_article_achat(...), quantite_achat) {df03}")
    R26("R26(id_article_locat(...), id_facture(...), identifiant(...)) {df01, df04, df07, df11, dm07}")
    R27["R27(<u>id_article_achat</u>, nom, prix, stock) {df03}"]
    R28["R28(<u>id_hist_achat</u>, <u>id_article_achat</u>, quantite_achat) { }"]
    R29("R29(id_hist_locat, id_article_locat(...)) {df04}")
    R30("R30(id_facture(...), identifiant(...)) {df01, df07, df11}")
    R31["R31(<u>id_article_locat</u>, nom, prix, etat) {df04}"]
    R32["R32(<u>id_hist_locat</u>, <u>id_article_locat</u>) { }"]
    R33["R33(<u>type_acces</u>, fiche_adherant, coordonnées_bancaires, logins_coachs_acceuils, historique_cours, changement_formule, desinscription_adherant, coordonnees_adherant_desinscrit, formules_tarifs, planning_cours_coll, reservation_perso, liste_inscrits_cours, fiches_coachs, habilitations_coachs, disponibilites_coachs, salles_espaces, catalogue_articles, stock_articles, historique_achats_prêts, retours_articles, factures) {df01}"]
    R34("R34(id_facture(...), identifiant(...)) {df07, df11}")
    R35["R35(<u>identifiant</u>, password, type_acces) {df11}"]
    R36["R36(<u>id_facture</u>, id_adherant, date) {d07}"]


    R --> |"dm01"| R1
    R --> R2
    R2 --> |"dm02"| R3
    R2 --> R4
    R3 --> |"df08"| R5
    R3 --> R6
    R6 --> |"df02"| R7
    R6 --> R8
    R4 --> |"dm03"| R9
    R4 --> R10
    R9 --> |"df09"| R11
    R9 --> R12
    R10 --> |"dm04"| R13
    R10 --> R14
    R13 --> |"df10"| R15
    R13 --> R16
    R14 --> |"dm05"| R17
    R14 --> R18
    R17 --> |"df05"| R19
    R17 --> R20
    R20 --> |"df12"| R21
    R20 --> R22
    R22 --> |"df06"| R23
    R22 --> R24
    R18 --> |"dm06"| R25
    R18 --> R26
    R25 --> |"df03"| R27
    R25 --> R28
    R26 --> |"dm07"| R29
    R26 --> R30
    R29 --> |"df04"| R31
    R29 --> R32
    R30 --> |"df01"| R33
    R30 --> R34
    R34 --> |"df11"| R35
    R34 --> |"df07"| R36
```

<div style="page-break-after: always;"></div>

## Schéma des tables :

```mermaid
erDiagram

    Habilitation_coach {
        varchar id_coach PK, FK
        varchar habilitation PK
    }
    Coach ||--o{ Habilitation_coach : ""
    
    Formule {
        int id_formule PK
        varchar nom
        varchar acces
        int nbr_cours_coll
        int nbr_cours_part
    }

    Adherant {
        int id_adherant PK
        varchar nom
        varchar prenom
        varchar adresse
        varchar email FK
        varchar RIB
        int id_formule FK
        date date_insciption
        date date_desinscription
        date date_modif_formule
    }
    Formule ||--o{ Adherant : ""
    Login ||--o{ Adherant : ""

    Reservation_cours {
        int id_cours PK
        int id_adherant PK, FK
    }
    Adherant ||--o{ Reservation_cours : ""
    Cours ||--o{ Reservation_cours : ""

    Historique_achat {
        int id_hist_achat PK
        int id_adherant FK
        date date
    }
    Adherant ||--o{ Historique_achat : ""

    Facture_achat {
        int id_facture PK, FK
        int id_hist_achat PK, FK
    }
    Historique_achat ||--o{ Facture_achat : ""
    Facture ||--o{ Facture_achat : ""

    Historique_location {
        int id_hist_locat PK
        int id_adherant FK
        date date_location
        date date_rendu
    }
    Adherant ||--o{ Historique_location : ""

    Facture_location {
        int id_facture PK, FK
        int id_hist_locat PK, FK
    }
    Historique_location ||--o{ Facture_location : ""
    Facture ||--o{ Facture_location : ""

    Coach {
        varchar id_coach PK
        varchar nom
        varchar prenom
    }
    Login ||--o{ Coach : ""

    Salle {
        int id_salle PK
        varchar nom
        varchar type
        int capacite
    }

    Cours {
        int id_cours PK
        varchar type_cours
        date date
        int creneau
        varchar id_coach FK
        int id_salle FK
        int capacite
        int prix
    }
    Coach ||--o{ Cours : ""
    Salle ||--o{ Cours : ""

    Facture_cours {
        int id_facture PK, FK
        int id_cours PK, FK
    }
    Cours ||--o{ Facture_cours : ""
    Facture ||--o{ Facture_cours : ""

    Article_achat {
        int id_article_achat PK
        varchar nom
        int prix
        int stock
    }

    Historique_article_achat {
        int id_hist_achat PK, FK
        int id_article_achat PK, FK
        int quantite_achat
    }
    Article_achat ||--o{ Historique_article_achat : ""
    Historique_achat ||--o{ Historique_article_achat : ""

    Article_location {
        int id_article_locat PK
        varchar nom
        int prix
        varchar etat
    }

    Historique_article_location {
        int id_hist_locat PK, FK
        int id_article_locat PK, FK
    }
    Article_location ||--o{ Historique_article_location : ""
    Historique_location ||--o{ Historique_article_location : ""

    Acces {
        varchar type_acces PK
        int fiche_adherant
        int coordonnées_bancaires
        int logins_coachs_acceuils
        int historique_cours
        int changement_formule
        int desinscription_adherant
        int coordonnees_adherant_desinscrit
        int formules_tarifs
        int planning_cours_coll
        int reservation_perso
        int liste_inscrits_cours
        int fiches_coachs
        int habilitations_coachs
        int disponibilites_coachs
        int salles_espaces
        int catalogue_articles
        int stock_articles
        int historique_achats_prêts
        int retours_articles
        int factures
    }

    Login {
        varchar identifiant PK
        varchar password
        varchar type_acces FK
    }
    Acces ||--o{ Login : ""

    Facture {
        int id_facture PK 
        int id_adherant FK
        date date
    }
    Adherant ||--o{ Facture : ""
```