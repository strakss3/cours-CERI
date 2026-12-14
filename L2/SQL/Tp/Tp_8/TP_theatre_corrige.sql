-- =======================================================================================
--  TP THÉÂTRE (fusion TP4 + TP5) – CORRIGÉ EXÉCUTABLE
--  À exécuter sur la base chargée avec theatre_complet_*.sql (PostgreSQL ≥ 13).
--  Les résultats affichés en commentaire ont été obtenus sur cette base.
--  Les requêtes précédées de « ✗ » sont des ERREURS FRÉQUENTES, montrées pour comparaison.
-- =======================================================================================

-- #######################################################################################
--  NIVEAU 1 – SÉLECTIONS, FILTRES ET JOINTURES
-- #######################################################################################

-- ---------------------------------------------------------------------------------------
-- Q1. Donner la liste des personnes prénommées « Gerard » ou « Jean ».
-- ---------------------------------------------------------------------------------------

-- ✓ Réponse attendue (l'espace après le prénom est indispensable)
select id_personne, nom
from personne
where nom like 'Gerard %' or nom like 'Jean %'
order by nom;

--  id_personne |       nom
-- -------------+------------------
--          116 | Gerard Depardieu
--           63 | Gerard Dumas
--          155 | Gerard Gelas
--          157 | Jean Deluc
--          113 | Jean Naiplu
--           61 | Jean dici
-- (6 lignes)

-- ✗ Sans l'espace : 'Jean%' renvoie aussi « Jeanne Varlet » (et « Jean-Pierre Coste » : à discuter)
select id_personne, nom
from personne
where nom like 'Gerard%' or nom like 'Jean%'
order by nom;

--  id_personne |        nom
-- -------------+-------------------
--          116 | Gerard Depardieu
--           63 | Gerard Dumas
--          155 | Gerard Gelas
--          157 | Jean Deluc
--          113 | Jean Naiplu
--           61 | Jean dici
--          119 | Jean-Pierre Coste
--          118 | Jeanne Varlet
-- (8 lignes)

-- ✓ Version robuste : insensible à la casse (ILIKE) et à l'accent (translate)
--   (avec l'extension unaccent : unaccent(nom) ilike 'gerard %')
select id_personne, nom
from personne
where translate(nom, 'éÉ', 'eE') ilike 'gerard %'
   or nom ilike 'jean %'
order by nom;

--  id_personne |       nom
-- -------------+------------------
--          116 | Gerard Depardieu
--           63 | Gerard Dumas
--          155 | Gerard Gelas
--          117 | Gérard Lefranc
--          157 | Jean Deluc
--          113 | Jean Naiplu
--           61 | Jean dici
--          127 | gerard Vidal
-- (8 lignes)

-- ---------------------------------------------------------------------------------------
-- Q2. Donner les troupes basées à Avignon ou à Paris dont l'adresse est renseignée.
-- ---------------------------------------------------------------------------------------

-- ✓
select id_troupe, nom, ville, adresse
from troupe
where (ville = 'Avignon' or ville = 'Paris')
  and adresse is not null and adresse <> ''
order by id_troupe;

--  id_troupe |          nom          |  ville  |            adresse
-- -----------+-----------------------+---------+-------------------------------
--          2 | Les dindons d Avignon | Avignon | 3, rue de la Republique
--          3 | Le grand mix          | Paris   | 39, avenue des Champs Elysees
--          6 | Le chene noir         | Avignon | theatre du chene noir
-- (3 lignes)

-- ✗ Parenthèses oubliées : AND est prioritaire sur OR → la troupe 7 (adresse NULL) revient
select id_troupe, nom, ville, adresse
from troupe
where ville = 'Avignon' or ville = 'Paris'
  and adresse is not null and adresse <> ''
order by id_troupe;

--  id_troupe |          nom          |  ville  |            adresse
-- -----------+-----------------------+---------+-------------------------------
--          2 | Les dindons d Avignon | Avignon | 3, rue de la Republique
--          3 | Le grand mix          | Paris   | 39, avenue des Champs Elysees
--          6 | Le chene noir         | Avignon | theatre du chene noir
--          7 | Les nouveaux venus    | Avignon |
-- (4 lignes)

-- ✗ « is not null » seul : la chaîne vide '' n'est pas NULL → la troupe 5 revient
select id_troupe, nom, ville, adresse
from troupe
where ville in ('Avignon', 'Paris') and adresse is not null
order by id_troupe;

--  id_troupe |          nom          |  ville  |            adresse
-- -----------+-----------------------+---------+-------------------------------
--          2 | Les dindons d Avignon | Avignon | 3, rue de la Republique
--          3 | Le grand mix          | Paris   | 39, avenue des Champs Elysees
--          5 | Les virtuoses         | Paris   |
--          6 | Le chene noir         | Avignon | theatre du chene noir
-- (4 lignes)

-- ✗ « adresse != NULL » : toute comparaison avec NULL vaut UNKNOWN → 0 ligne
select id_troupe, nom
from troupe
where ville in ('Avignon', 'Paris') and adresse != NULL;

--  id_troupe | nom
-- -----------+-----
-- (0 lignes)

-- ---------------------------------------------------------------------------------------
-- Q3. Donner les pièces qui ne sont pas des tragédies.
-- ---------------------------------------------------------------------------------------

-- ✗ La pièce 507 (genre NULL) disparaît : NULL <> 'Tragedie' n'est pas VRAI
select id_piece, nom, genre
from piece
where genre <> 'Tragedie'
order by id_piece;

--  id_piece |            nom            |     genre
-- ----------+---------------------------+----------------
--       342 | Don Juan                  | Comedie
--       356 | The return of Scaramouche | Comedie
--       455 | Le tour complet du coeur  | Theatre de rue
--       472 | Un fil a la patte         | Vaudeville
--       473 | Le dindon                 | Vaudeville
--       505 | Le songe d une nuit d ete | Comedie
--       506 | La Mouette                | Comedie
--       653 | Duel                      | Musical
-- (8 lignes)

-- ✓
select id_piece, nom, genre
from piece
where genre <> 'Tragedie' or genre is null
order by id_piece;

--  id_piece |            nom            |     genre
-- ----------+---------------------------+----------------
--       342 | Don Juan                  | Comedie
--       356 | The return of Scaramouche | Comedie
--       455 | Le tour complet du coeur  | Theatre de rue
--       472 | Un fil a la patte         | Vaudeville
--       473 | Le dindon                 | Vaudeville
--       505 | Le songe d une nuit d ete | Comedie
--       506 | La Mouette                | Comedie
--       507 | Creation collective       |
--       653 | Duel                      | Musical
-- (9 lignes)

-- ✓ Équivalent (norme SQL) : IS DISTINCT FROM traite NULL comme une valeur
select id_piece, nom, genre
from piece
where genre is distinct from 'Tragedie'
order by id_piece;

--  id_piece |            nom            |     genre
-- ----------+---------------------------+----------------
--       342 | Don Juan                  | Comedie
--       356 | The return of Scaramouche | Comedie
--       455 | Le tour complet du coeur  | Theatre de rue
--       472 | Un fil a la patte         | Vaudeville
--       473 | Le dindon                 | Vaudeville
--       505 | Le songe d une nuit d ete | Comedie
--       506 | La Mouette                | Comedie
--       507 | Creation collective       |
--       653 | Duel                      | Musical
-- (9 lignes)

-- ---------------------------------------------------------------------------------------
-- Q4. Donner la liste de tous les théâtres avec le nom de leur directeur.
-- ---------------------------------------------------------------------------------------

-- ✗ NATURAL JOIN : les deux tables ont « id_personne » ET « nom » → jointure aussi sur le nom
select *
from theatre natural join personne;

--  nom | id_personne | id_theatre | adresse | telephone
-- -----+-------------+------------+---------+-----------
-- (0 lignes)

-- ✗ Jointure interne : « La Manufacture » (sans directeur) disparaît
select T.nom as theatre, P.nom as directeur
from theatre as T
inner join personne as P on P.id_personne = T.id_personne
order by T.nom;

--      theatre     |      directeur
-- -----------------+----------------------
--  Le Balcon       | Serge Barbuscia
--  Le Bourg Neuf   | Dominique Fataccioli
--  Le Chene Noir   | Gerard Gelas
--  Le Petit Louvre | Sophie Arnaud
--  Les Lucioles    | Dominique Fataccioli
-- (5 lignes)

-- ✓
select T.nom as theatre, coalesce(P.nom, '(aucun directeur)') as directeur
from theatre as T
left join personne as P on P.id_personne = T.id_personne
order by T.nom;

--      theatre     |      directeur
-- -----------------+----------------------
--  La Manufacture  | (aucun directeur)
--  Le Balcon       | Serge Barbuscia
--  Le Bourg Neuf   | Dominique Fataccioli
--  Le Chene Noir   | Gerard Gelas
--  Le Petit Louvre | Sophie Arnaud
--  Les Lucioles    | Dominique Fataccioli
-- (6 lignes)

-- ---------------------------------------------------------------------------------------
-- Q5. Pour chaque spectacle, donner le nom de la pièce, le nom de la troupe et le nom
--     du metteur en scène.
-- ---------------------------------------------------------------------------------------

-- ✗ NATURAL JOIN en cascade : troupe et (piece ⋈ spectacle) partagent nom, id_troupe ET
--   id_personne (responsable de troupe ≠ metteur en scène) → 0 ligne
select *
from piece natural join spectacle natural join troupe;

--  nom | id_troupe | id_personne | id_piece | genre | id_spectacle | ville | adresse
-- -----+-----------+-------------+----------+-------+--------------+-------+---------
-- (0 lignes)

-- ✓ Jointures explicites + alias (trois colonnes « nom » à distinguer)
select S.id_spectacle,
       PI.nom as piece,
       T.nom  as troupe,
       P.nom  as metteur_en_scene
from spectacle as S
inner join piece    as PI on PI.id_piece    = S.id_piece
inner join troupe   as T  on T.id_troupe    = S.id_troupe
inner join personne as P  on P.id_personne  = S.id_personne
order by S.id_spectacle;

--  id_spectacle |           piece           |         troupe          | metteur_en_scene
-- --------------+---------------------------+-------------------------+------------------
--          1120 | Le dindon                 | Les dindons d Avignon   | Gerard Dumas
--          1250 | Le songe d une nuit d ete | La compagnie du Chameau | Serge Barbuscia
--          1290 | Othello                   | Les dindons d Avignon   | Jean dici
--          1344 | Guantanamour              | Les virtuoses           | Jean Naiplu
--          1435 | Duel                      | Les virtuoses           | Gerard Dumas
--          1500 | Le songe d une nuit d ete | Le grand mix            | Patrick Bruel
--          1550 | Othello                   | Les dindons d Avignon   | Gerard Depardieu
--          1600 | Le tour complet du coeur  | Le chene noir           | Gerard Gelas
--          1700 | La Mouette                | Le Rideau Rouge         | Marie Martin
--          1800 | Creation collective       | Le Rideau Rouge         | Marie Martin
--          1900 | Un fil a la patte         | La compagnie du Chameau | Gerard Dumas
-- (11 lignes)

-- #######################################################################################
--  NIVEAU 2 – AGRÉGATS : GROUP BY / HAVING
-- #######################################################################################

-- ---------------------------------------------------------------------------------------
-- Q6. Donner le nombre d'acteurs de chaque troupe (toutes les troupes doivent apparaître).
-- ---------------------------------------------------------------------------------------

-- ✗ Jointure interne : la troupe 7 (sans acteur) disparaît
select T.id_troupe, T.nom, count(AT.id_personne) as nb_acteurs
from troupe as T
inner join acteurs_troupe as AT on AT.id_troupe = T.id_troupe
group by T.id_troupe, T.nom
order by T.id_troupe;

--  id_troupe |           nom           | nb_acteurs
-- -----------+-------------------------+------------
--          2 | Les dindons d Avignon   |          3
--          3 | Le grand mix            |          4
--          4 | La compagnie du Chameau |         10
--          5 | Les virtuoses           |          6
--          6 | Le chene noir           |          5
--          8 | Le Rideau Rouge         |          6
-- (6 lignes)

-- ✗ LEFT JOIN + count(*) : la troupe 7 a 1 « acteur » (la ligne complétée par des NULL)
select T.id_troupe, T.nom, count(*) as nb_acteurs
from troupe as T
left join acteurs_troupe as AT on AT.id_troupe = T.id_troupe
group by T.id_troupe, T.nom
order by T.id_troupe;

--  id_troupe |           nom           | nb_acteurs
-- -----------+-------------------------+------------
--          2 | Les dindons d Avignon   |          3
--          3 | Le grand mix            |          4
--          4 | La compagnie du Chameau |         10
--          5 | Les virtuoses           |          6
--          6 | Le chene noir           |          5
--          7 | Les nouveaux venus      |          1
--          8 | Le Rideau Rouge         |          6
-- (7 lignes)

-- ✓ LEFT JOIN + count(colonne de la table de droite)
select T.id_troupe, T.nom, count(AT.id_personne) as nb_acteurs
from troupe as T
left join acteurs_troupe as AT on AT.id_troupe = T.id_troupe
group by T.id_troupe, T.nom
order by T.id_troupe;

--  id_troupe |           nom           | nb_acteurs
-- -----------+-------------------------+------------
--          2 | Les dindons d Avignon   |          3
--          3 | Le grand mix            |          4
--          4 | La compagnie du Chameau |         10
--          5 | Les virtuoses           |          6
--          6 | Le chene noir           |          5
--          7 | Les nouveaux venus      |          0
--          8 | Le Rideau Rouge         |          6
-- (7 lignes)

-- ---------------------------------------------------------------------------------------
-- Q7. Combien y a-t-il de troupes de plus de 5 acteurs ?
-- ---------------------------------------------------------------------------------------

-- ✗ Renvoie une ligne PAR troupe, pas un nombre de troupes
select count(*)
from acteurs_troupe
group by id_troupe
having count(*) > 5;

--  count
-- -------
--     10
--      6
--      6
-- (3 lignes)

-- ✗ Fonction d'agrégat dans le WHERE
select count(id_troupe)
from acteurs_troupe
where count(*) > 5;

-- ERROR:  aggregate functions are not allowed in WHERE
-- LINE 3: where count(*) > 5;
--               ^

-- ✓ On compte les lignes d'une sous-requête placée dans le FROM
select count(*) as nb_troupes
from (select id_troupe
      from acteurs_troupe
      group by id_troupe
      having count(*) > 5) as T;

--  nb_troupes
-- ------------
--           3
-- (1 ligne)

-- ✗ « au moins 5 » n'est pas « plus de 5 » (la troupe 6 a exactement 5 acteurs)
select count(*) as nb_troupes
from (select id_troupe
      from acteurs_troupe
      group by id_troupe
      having count(*) >= 5) as T;

--  nb_troupes
-- ------------
--           4
-- (1 ligne)

-- ---------------------------------------------------------------------------------------
-- Q8. Pour chaque acteur ayant joué au moins une fois, donner le nombre de représentations
--     auxquelles il a participé et le nombre de spectacles différents (tri décroissant).
-- ---------------------------------------------------------------------------------------

-- ✓
select P.id_personne, P.nom,
       count(*)                        as nb_representations,
       count(distinct AR.id_spectacle) as nb_spectacles
from personne as P
inner join acteurs_rep as AR on AR.id_personne = P.id_personne
group by P.id_personne, P.nom
order by nb_representations desc, P.nom;

--  id_personne |         nom          | nb_representations | nb_spectacles
-- -------------+----------------------+--------------------+---------------
--          155 | Gerard Gelas         |                  7 |             5
--          111 | Romane Borhinger     |                  5 |             3
--          154 | Guy Deluc            |                  4 |             3
--          115 | Eric Mozart          |                  3 |             2
--          113 | Jean Naiplu          |                  3 |             2
--           61 | Jean dici            |                  3 |             3
--           62 | John touvu           |                  3 |             3
--          116 | Gerard Depardieu     |                  2 |             1
--           63 | Gerard Dumas         |                  2 |             2
--          110 | Guillaume Depardieu  |                  2 |             1
--          125 | Hugo Ferrand         |                  2 |             1
--          157 | Jean Deluc           |                  2 |             2
--          120 | Marie Martin         |                  2 |             1
--          121 | Marie Martin         |                  2 |             1
--          123 | Paul Roche           |                  2 |             1
--          126 | Claire Daumas        |                  1 |             1
--          153 | Dominique Fataccioli |                  1 |             1
--          117 | Gérard Lefranc       |                  1 |             1
--          124 | Ines Belkacem        |                  1 |             1
--          119 | Jean-Pierre Coste    |                  1 |             1
--          118 | Jeanne Varlet        |                  1 |             1
--           18 | Ribbes               |                  1 |             1
--          156 | Serge Barbuscia      |                  1 |             1
-- (23 lignes)

-- ✗ GROUP BY nom : les deux « Marie Martin » (120 et 121) sont fusionnées
select P.nom, count(*) as nb_representations
from personne as P
inner join acteurs_rep as AR on AR.id_personne = P.id_personne
group by P.nom
having P.nom = 'Marie Martin';

--      nom      | nb_representations
-- --------------+--------------------
--  Marie Martin |                  4
-- (1 ligne)

-- ---------------------------------------------------------------------------------------
-- Q9. Donner, par année, le nombre moyen d'acteurs par représentation, du plus élevé au
--     plus faible.
-- ---------------------------------------------------------------------------------------

-- ✗ Imbrication de fonctions d'agrégat interdite
select annee, avg(count(*))
from acteurs_rep
group by annee, id_spectacle;

-- ERROR:  aggregate function calls cannot be nested
-- LINE 1: select annee, avg(count(*))
--                           ^

-- ✗ Division entière : count(*) / count(...) est un entier en PostgreSQL (4 au lieu de 4.40)
select annee, count(*) / count(distinct id_spectacle) as moy
from acteurs_rep
group by annee
order by moy desc;

--  annee | moy
-- -------+-----
--   2016 |   4
--   2013 |   3
--   2014 |   3
--   2015 |   3
--   2017 |   3
--   2018 |   1
-- (6 lignes)

-- ✓ Étape 1 (sous-requête dans le FROM) : nb d'acteurs par représentation
--   Étape 2 : moyenne par année
select annee, round(avg(T.nb), 2) as moy
from (select annee, id_spectacle, count(*) as nb
      from acteurs_rep
      group by annee, id_spectacle) as T
group by annee
order by moy desc, annee;

--  annee | moy
-- -------+------
--   2016 | 4.40
--   2017 | 3.50
--   2013 | 3.00
--   2014 | 3.00
--   2015 | 3.00
--   2018 | 1.00
-- (6 lignes)

-- ✓ Variante : en comptant aussi les représentations sans acteur saisi (1500/2017)
select annee, round(avg(T.nb), 2) as moy
from (select R.annee, R.id_spectacle, count(AR.id_personne) as nb
      from representation as R
      left join acteurs_rep as AR using (id_spectacle, annee)
      group by R.annee, R.id_spectacle) as T
group by annee
order by moy desc, annee;

--  annee | moy
-- -------+------
--   2016 | 4.40
--   2013 | 3.00
--   2014 | 3.00
--   2015 | 3.00
--   2017 | 2.80
--   2018 | 1.00
-- (6 lignes)

-- ---------------------------------------------------------------------------------------
-- Q10. Pour chaque théâtre, donner le nombre de représentations accueillies et le
--      pourcentage que cela représente sur l'ensemble des représentations.
-- ---------------------------------------------------------------------------------------

-- ✗ Division entière AVANT la multiplication : tout vaut 0
select T.nom, count(R.id_spectacle) as nb,
       count(R.id_spectacle) / (select count(*) from representation) * 100 as pct
from theatre as T
left join representation as R on R.id_theatre = T.id_theatre
group by T.id_theatre, T.nom
order by nb desc;

--        nom       | nb | pct
-- -----------------+----+-----
--  La Manufacture  |  4 |   0
--  Les Lucioles    |  4 |   0
--  Le Bourg Neuf   |  3 |   0
--  Le Balcon       |  3 |   0
--  Le Chene Noir   |  2 |   0
--  Le Petit Louvre |  0 |   0
-- (6 lignes)

-- ✗ Multiplication d'abord, mais toujours en entier : 18 au lieu de 18,75
select T.nom, count(R.id_spectacle) as nb,
       100 * count(R.id_spectacle) / (select count(*) from representation) as pct
from theatre as T
left join representation as R on R.id_theatre = T.id_theatre
group by T.id_theatre, T.nom
order by nb desc;

--        nom       | nb | pct
-- -----------------+----+-----
--  La Manufacture  |  4 |  25
--  Les Lucioles    |  4 |  25
--  Le Bourg Neuf   |  3 |  18
--  Le Balcon       |  3 |  18
--  Le Chene Noir   |  2 |  12
--  Le Petit Louvre |  0 |   0
-- (6 lignes)

-- ✓ 100.0 force un calcul décimal ; LEFT JOIN pour garder « Le Petit Louvre » (0 %)
select T.nom, count(R.id_spectacle) as nb,
       round(100.0 * count(R.id_spectacle) / (select count(*) from representation), 2) as pct
from theatre as T
left join representation as R on R.id_theatre = T.id_theatre
group by T.id_theatre, T.nom
order by nb desc, T.nom;

--        nom       | nb |  pct
-- -----------------+----+-------
--  La Manufacture  |  4 | 25.00
--  Les Lucioles    |  4 | 25.00
--  Le Balcon       |  3 | 18.75
--  Le Bourg Neuf   |  3 | 18.75
--  Le Chene Noir   |  2 | 12.50
--  Le Petit Louvre |  0 |  0.00
-- (6 lignes)

-- #######################################################################################
--  NIVEAU 3 – SOUS-REQUÊTES : IN, NOT IN, EXISTS, NOT EXISTS
-- #######################################################################################

-- ---------------------------------------------------------------------------------------
-- Q11. Donner les pièces (nom, année, identifiant du spectacle) jouées les mêmes années
--      que les représentations dans lesquelles « Jean Deluc » a joué.
-- ---------------------------------------------------------------------------------------

-- Sous-requête seule : Jean Deluc a joué deux années
select distinct annee
from acteurs_rep natural join personne
where nom = 'Jean Deluc';

--  annee
-- -------
--   2016
--   2017
-- (2 lignes)

-- ✗ « = » attend UNE valeur : erreur dès que la sous-requête en renvoie plusieurs
select PI.nom, R.annee, R.id_spectacle
from piece as PI
inner join spectacle      as S on S.id_piece = PI.id_piece
inner join representation as R on R.id_spectacle = S.id_spectacle
where R.annee = (select annee
                 from acteurs_rep natural join personne
                 where nom = 'Jean Deluc');

-- ERROR:  more than one row returned by a subquery used as an expression

-- ✓
select PI.nom, R.annee, R.id_spectacle
from piece as PI
inner join spectacle      as S on S.id_piece = PI.id_piece
inner join representation as R on R.id_spectacle = S.id_spectacle
where R.annee in (select annee
                  from acteurs_rep natural join personne
                  where nom = 'Jean Deluc')
order by R.annee, R.id_spectacle;

--             nom            | annee | id_spectacle
-- ---------------------------+-------+--------------
--  Le songe d une nuit d ete |  2016 |         1250
--  Othello                   |  2016 |         1290
--  Guantanamour              |  2016 |         1344
--  Le tour complet du coeur  |  2016 |         1600
--  La Mouette                |  2016 |         1700
--  Duel                      |  2017 |         1435
--  Le songe d une nuit d ete |  2017 |         1500
--  Le tour complet du coeur  |  2017 |         1600
--  La Mouette                |  2017 |         1700
--  Un fil a la patte         |  2017 |         1900
-- (10 lignes)

-- ✗ Passer par acteurs_rep au lieu de representation : la représentation 1500/2017
--   (aucun acteur saisi) disparaît
select distinct PI.nom, AR.annee, AR.id_spectacle
from piece as PI
inner join spectacle   as S  on S.id_piece = PI.id_piece
inner join acteurs_rep as AR on AR.id_spectacle = S.id_spectacle
where AR.annee in (select annee
                   from acteurs_rep natural join personne
                   where nom = 'Jean Deluc')
order by AR.annee, AR.id_spectacle;

--             nom            | annee | id_spectacle
-- ---------------------------+-------+--------------
--  Le songe d une nuit d ete |  2016 |         1250
--  Othello                   |  2016 |         1290
--  Guantanamour              |  2016 |         1344
--  Le tour complet du coeur  |  2016 |         1600
--  La Mouette                |  2016 |         1700
--  Duel                      |  2017 |         1435
--  Le tour complet du coeur  |  2017 |         1600
--  La Mouette                |  2017 |         1700
--  Un fil a la patte         |  2017 |         1900
-- (9 lignes)

-- ---------------------------------------------------------------------------------------
-- Q12. Quels sont les acteurs (personnes ayant déjà joué au moins une fois) qui n'ont
--      joué dans aucune représentation en 2017 ?
-- ---------------------------------------------------------------------------------------

-- ✗ « annee <> 2017 » garde les acteurs qui ont joué en 2017 ET une autre année
--   (20 personnes au lieu de 11 : Gerard Gelas, Jean Deluc, les Marie Martin… sont en trop)
select count(distinct id_personne) as nb
from acteurs_rep
where annee <> 2017;

--  nb
-- ----
--  20
-- (1 ligne)

-- ✓ Anti-jointure avec NOT IN (pas de NULL possible : id_personne fait partie de la clé)
select distinct P.id_personne, P.nom
from personne as P
inner join acteurs_rep as AR on AR.id_personne = P.id_personne
where P.id_personne not in (select id_personne from acteurs_rep where annee = 2017)
order by P.id_personne;

--  id_personne |         nom
-- -------------+----------------------
--           18 | Ribbes
--           61 | Jean dici
--           62 | John touvu
--          111 | Romane Borhinger
--          115 | Eric Mozart
--          116 | Gerard Depardieu
--          117 | Gérard Lefranc
--          124 | Ines Belkacem
--          125 | Hugo Ferrand
--          153 | Dominique Fataccioli
--          156 | Serge Barbuscia
-- (11 lignes)

-- ✓ Équivalent avec EXISTS / NOT EXISTS (pas besoin de DISTINCT)
select P.id_personne, P.nom
from personne as P
where exists     (select * from acteurs_rep AR where AR.id_personne = P.id_personne)
  and not exists (select * from acteurs_rep AR where AR.id_personne = P.id_personne
                                                 and AR.annee = 2017)
order by P.id_personne;

--  id_personne |         nom
-- -------------+----------------------
--           18 | Ribbes
--           61 | Jean dici
--           62 | John touvu
--          111 | Romane Borhinger
--          115 | Eric Mozart
--          116 | Gerard Depardieu
--          117 | Gérard Lefranc
--          124 | Ines Belkacem
--          125 | Hugo Ferrand
--          153 | Dominique Fataccioli
--          156 | Serge Barbuscia
-- (11 lignes)

-- ---------------------------------------------------------------------------------------
-- Q13. Donner le nombre d'acteurs de chaque troupe disponible, c'est-à-dire qui ne donne
--      aucune représentation en 2015.
-- ---------------------------------------------------------------------------------------

-- ✗ « annee <> 2015 » : la troupe 2 (qui joue en 2015 mais aussi en 2014 et 2016) est
--   gardée, et les troupes sans aucune représentation (troupe 7) sont perdues
select S.id_troupe, count(distinct AT.id_personne) as nb_acteurs
from spectacle as S
inner join representation as R  on R.id_spectacle = S.id_spectacle
inner join acteurs_troupe as AT on AT.id_troupe = S.id_troupe
where R.annee <> 2015
group by S.id_troupe
order by S.id_troupe;

--  id_troupe | nb_acteurs
-- -----------+------------
--          2 |          3
--          3 |          4
--          4 |         10
--          5 |          6
--          6 |          5
--          8 |          6
-- (6 lignes)

-- ✓
select T.id_troupe, T.nom, count(AT.id_personne) as nb_acteurs
from troupe as T
left join acteurs_troupe as AT on AT.id_troupe = T.id_troupe
where T.id_troupe not in (select S.id_troupe
                          from spectacle as S
                          inner join representation as R on R.id_spectacle = S.id_spectacle
                          where R.annee = 2015)
group by T.id_troupe, T.nom
order by T.id_troupe;

--  id_troupe |           nom           | nb_acteurs
-- -----------+-------------------------+------------
--          3 | Le grand mix            |          4
--          4 | La compagnie du Chameau |         10
--          6 | Le chene noir           |          5
--          7 | Les nouveaux venus      |          0
--          8 | Le Rideau Rouge         |          6
-- (5 lignes)

-- ---------------------------------------------------------------------------------------
-- Q14. Combien de personnes ne dirigent aucun théâtre ?
-- ---------------------------------------------------------------------------------------

-- ✗ La sous-requête contient un NULL (La Manufacture) → NOT IN ne renvoie JAMAIS rien
select count(*)
from personne
where id_personne not in (select id_personne from theatre);

--  count
-- -------
--      0
-- (1 ligne)

-- ✓ NOT EXISTS (insensible aux NULL)
select count(*)
from personne as P
where not exists (select * from theatre as T where T.id_personne = P.id_personne);

--  count
-- -------
--     30
-- (1 ligne)

-- ✓ NOT IN en excluant explicitement les NULL
select count(*)
from personne
where id_personne not in (select id_personne from theatre where id_personne is not null);

--  count
-- -------
--     30
-- (1 ligne)

-- ✓ Anti-jointure par LEFT JOIN … IS NULL
select count(*)
from personne as P
left join theatre as T on T.id_personne = P.id_personne
where T.id_theatre is null;

--  count
-- -------
--     30
-- (1 ligne)

-- ---------------------------------------------------------------------------------------
-- Q15. Donner les pièces qui n'ont jamais été représentées.
-- ---------------------------------------------------------------------------------------

-- ✗ « jamais montées en spectacle » ≠ « jamais représentées » : la pièce 507 manque
select id_piece, nom
from piece
where id_piece not in (select id_piece from spectacle)
order by id_piece;

--  id_piece |            nom
-- ----------+---------------------------
--       342 | Don Juan
--       356 | The return of Scaramouche
--       503 | Romeo et Juliette
-- (3 lignes)

-- ✗ Double jointure externe : Othello sort à tort, car son spectacle 1550 n'a pas de
--   représentation… alors que son spectacle 1290 en a 3
select distinct PI.id_piece, PI.nom
from piece as PI
left join spectacle      as S on S.id_piece = PI.id_piece
left join representation as R on R.id_spectacle = S.id_spectacle
where R.id_spectacle is null
order by PI.id_piece;

--  id_piece |            nom
-- ----------+---------------------------
--       342 | Don Juan
--       356 | The return of Scaramouche
--       503 | Romeo et Juliette
--       504 | Othello
--       507 | Creation collective
-- (5 lignes)

-- ✓ NOT IN
select id_piece, nom
from piece
where id_piece not in (select S.id_piece
                       from spectacle as S
                       inner join representation as R on R.id_spectacle = S.id_spectacle)
order by id_piece;

--  id_piece |            nom
-- ----------+---------------------------
--       342 | Don Juan
--       356 | The return of Scaramouche
--       503 | Romeo et Juliette
--       507 | Creation collective
-- (4 lignes)

-- ✓ NOT EXISTS
select PI.id_piece, PI.nom
from piece as PI
where not exists (select *
                  from spectacle as S
                  inner join representation as R on R.id_spectacle = S.id_spectacle
                  where S.id_piece = PI.id_piece)
order by PI.id_piece;

--  id_piece |            nom
-- ----------+---------------------------
--       342 | Don Juan
--       356 | The return of Scaramouche
--       503 | Romeo et Juliette
--       507 | Creation collective
-- (4 lignes)

-- ✓ EXCEPT (différence ensembliste)
select id_piece, nom from piece
except
select PI.id_piece, PI.nom
from piece as PI
inner join spectacle      as S on S.id_piece = PI.id_piece
inner join representation as R on R.id_spectacle = S.id_spectacle
order by id_piece;

--  id_piece |            nom
-- ----------+---------------------------
--       342 | Don Juan
--       356 | The return of Scaramouche
--       503 | Romeo et Juliette
--       507 | Creation collective
-- (4 lignes)

-- ---------------------------------------------------------------------------------------
-- Q16. Pour les troupes qui ont joué en 2017, quels sont les acteurs de la troupe qui
--      n'ont joué dans aucun spectacle de LEUR troupe cette année-là ?
-- ---------------------------------------------------------------------------------------

-- ✓ NOT IN sur un couple (id_troupe, id_personne)
select AT.id_troupe, P.nom, AT.id_personne
from acteurs_troupe as AT
inner join personne as P on P.id_personne = AT.id_personne
where AT.id_troupe in (select S.id_troupe
                       from spectacle as S
                       inner join representation as R on R.id_spectacle = S.id_spectacle
                       where R.annee = 2017)
  and (AT.id_troupe, AT.id_personne) not in (select S.id_troupe, AR.id_personne
                                             from spectacle as S
                                             inner join acteurs_rep as AR on AR.id_spectacle = S.id_spectacle
                                             where AR.annee = 2017)
order by AT.id_troupe, P.nom;

--  id_troupe |         nom          | id_personne
-- -----------+----------------------+-------------
--          3 | Guillaume Depardieu  |         110
--          3 | Jean Naiplu          |         113
--          3 | Patrick Bruel        |         112
--          3 | Romane Borhinger     |         111
--          4 | Dominique Fataccioli |         153
--          4 | Eric Mozart          |         115
--          4 | Gerard Dumas         |          63
--          4 | Jean dici            |          61
--          4 | John touvu           |          62
--          4 | Ribbes               |          18
--          4 | Romane Borhinger     |         111
--          5 | Jean dici            |          61
--          5 | John touvu           |          62
--          5 | Serge Barbuscia      |         156
--          6 | Jean dici            |          61
--          6 | John touvu           |          62
--          8 | Gérard Lefranc       |         117
--          8 | Hugo Ferrand         |         125
--          8 | Ines Belkacem        |         124
-- (19 lignes)

-- ✗ Ne tester que la personne (et pas le couple troupe/personne) : 110 et 113 (troupe 3) et
--   63 (troupe 4) disparaissent, parce qu'ils ont joué en 2017… mais pour une AUTRE troupe
select AT.id_troupe, P.nom, AT.id_personne
from acteurs_troupe as AT
inner join personne as P on P.id_personne = AT.id_personne
where AT.id_troupe in (select S.id_troupe
                       from spectacle as S
                       inner join representation as R on R.id_spectacle = S.id_spectacle
                       where R.annee = 2017)
  and AT.id_personne not in (select id_personne from acteurs_rep where annee = 2017)
order by AT.id_troupe, P.nom;

--  id_troupe |         nom          | id_personne
-- -----------+----------------------+-------------
--          3 | Patrick Bruel        |         112
--          3 | Romane Borhinger     |         111
--          4 | Dominique Fataccioli |         153
--          4 | Eric Mozart          |         115
--          4 | Jean dici            |          61
--          4 | John touvu           |          62
--          4 | Ribbes               |          18
--          4 | Romane Borhinger     |         111
--          5 | Jean dici            |          61
--          5 | John touvu           |          62
--          5 | Serge Barbuscia      |         156
--          6 | Jean dici            |          61
--          6 | John touvu           |          62
--          8 | Gérard Lefranc       |         117
--          8 | Hugo Ferrand         |         125
--          8 | Ines Belkacem        |         124
-- (16 lignes)

-- #######################################################################################
--  NIVEAU 4 – EXTREMUMS D'AGRÉGATS ET EX ÆQUO
-- #######################################################################################

-- ---------------------------------------------------------------------------------------
-- Q17. Donner la (les) représentation(s) ayant le moins d'acteurs sur scène.
-- ---------------------------------------------------------------------------------------

-- ✗ LIMIT 1 : une seule ligne, choisie arbitrairement parmi les ex aequo
select id_spectacle, annee, count(*) as nb
from acteurs_rep
group by id_spectacle, annee
order by nb
limit 1;

--  id_spectacle | annee | nb
-- --------------+-------+----
--          1700 |  2018 |  1
-- (1 ligne)

-- ✗ Imbrication interdite
select id_spectacle, annee
from acteurs_rep
group by id_spectacle, annee
having count(*) = min(count(*));

-- ERROR:  aggregate function calls cannot be nested
-- LINE 4: having count(*) = min(count(*));
--                               ^

-- ✓ Schéma « <= ALL »
select id_spectacle, annee, count(*) as nb
from acteurs_rep
group by id_spectacle, annee
having count(*) <= all (select count(*)
                        from acteurs_rep
                        group by id_spectacle, annee)
order by id_spectacle, annee;

--  id_spectacle | annee | nb
-- --------------+-------+----
--          1120 |  2013 |  1
--          1700 |  2018 |  1
-- (2 lignes)

-- ✓ Équivalent PostgreSQL ≥ 13 : FETCH FIRST … WITH TIES garde les ex aequo
select id_spectacle, annee, count(*) as nb
from acteurs_rep
group by id_spectacle, annee
order by nb
fetch first 1 rows with ties;

--  id_spectacle | annee | nb
-- --------------+-------+----
--          1120 |  2013 |  1
--          1700 |  2018 |  1
-- (2 lignes)

-- ✓ Si l'on considère aussi les représentations sans acteur saisi → 1500/2017 avec 0
select R.id_spectacle, R.annee, count(AR.id_personne) as nb
from representation as R
left join acteurs_rep as AR using (id_spectacle, annee)
group by R.id_spectacle, R.annee
having count(AR.id_personne) <= all (select count(AR2.id_personne)
                                     from representation as R2
                                     left join acteurs_rep as AR2 using (id_spectacle, annee)
                                     group by R2.id_spectacle, R2.annee);

--  id_spectacle | annee | nb
-- --------------+-------+----
--          1500 |  2017 |  0
-- (1 ligne)

-- ---------------------------------------------------------------------------------------
-- Q18. Quelle(s) représentation(s) a (ont) eu le plus d'acteurs en 2015 ?
-- ---------------------------------------------------------------------------------------

-- ✓
select id_spectacle, count(*) as nb
from acteurs_rep
where annee = 2015
group by id_spectacle
having count(*) >= all (select count(*)
                        from acteurs_rep
                        where annee = 2015
                        group by id_spectacle)
order by id_spectacle;

--  id_spectacle | nb
-- --------------+----
--          1290 |  3
--          1435 |  3
-- (2 lignes)

-- ✗ Filtre sur l'année oublié dans la sous-requête : on compare aux représentations de
--   TOUTES les années (max = 6) → 0 ligne
select id_spectacle, count(*) as nb
from acteurs_rep
where annee = 2015
group by id_spectacle
having count(*) >= all (select count(*)
                        from acteurs_rep
                        group by id_spectacle, annee);

--  id_spectacle | nb
-- --------------+----
-- (0 lignes)

-- ✗ LIMIT 1 : 1290 ou 1435, au hasard
select id_spectacle, count(*) as nb
from acteurs_rep
where annee = 2015
group by id_spectacle
order by nb desc
limit 1;

--  id_spectacle | nb
-- --------------+----
--          1290 |  3
-- (1 ligne)

-- ---------------------------------------------------------------------------------------
-- Q19. Quelle(s) pièce(s) a (ont) été jouée(s) le plus grand nombre de fois ?
-- ---------------------------------------------------------------------------------------

-- ✓ « nombre de fois » = nombre de représentations
select PI.id_piece, PI.nom, count(*) as nb_representations
from piece as PI
inner join spectacle      as S on S.id_piece = PI.id_piece
inner join representation as R on R.id_spectacle = S.id_spectacle
group by PI.id_piece, PI.nom
having count(*) >= all (select count(*)
                        from spectacle as S
                        inner join representation as R on R.id_spectacle = S.id_spectacle
                        group by S.id_piece)
order by PI.id_piece;

--  id_piece |            nom            | nb_representations
-- ----------+---------------------------+--------------------
--       504 | Othello                   |                  3
--       505 | Le songe d une nuit d ete |                  3
--       506 | La Mouette                |                  3
-- (3 lignes)

-- ✗ LIMIT 1 : une seule des trois pièces ex aequo
select S.id_piece, count(*) as nb
from spectacle as S
inner join representation as R on R.id_spectacle = S.id_spectacle
group by S.id_piece
order by nb desc
limit 1;

--  id_piece | nb
-- ----------+----
--       506 |  3
-- (1 ligne)

-- ---------------------------------------------------------------------------------------
-- Q20. Quels sont les théâtres (nom du théâtre et nom de son directeur) qui ont accueilli
--      le plus grand nombre de représentations ?
-- ---------------------------------------------------------------------------------------

-- ✗ Correction « historique » (jointure interne avec personne) : La Manufacture, ex aequo
--   mais sans directeur, disparaît SANS message d'erreur
select T.nom, P.nom
from theatre as T
natural join representation as R
inner join personne as P using (id_personne)
group by id_theatre, T.nom, P.nom
having count(id_spectacle) >= all (select count(id_spectacle)
                                   from theatre as T
                                   natural join representation as R
                                   group by id_theatre);

--      nom      |         nom
-- --------------+----------------------
--  Les Lucioles | Dominique Fataccioli
-- (1 ligne)

-- ✓
select T.nom as theatre, coalesce(P.nom, '(aucun directeur)') as directeur,
       count(*) as nb_representations
from theatre as T
inner join representation as R on R.id_theatre = T.id_theatre
left join personne        as P on P.id_personne = T.id_personne
group by T.id_theatre, T.nom, P.nom
having count(*) >= all (select count(*)
                        from representation
                        group by id_theatre)
order by T.nom;

--     theatre     |      directeur       | nb_representations
-- ----------------+----------------------+--------------------
--  La Manufacture | (aucun directeur)    |                  4
--  Les Lucioles   | Dominique Fataccioli |                  4
-- (2 lignes)

-- ✗ count(distinct id_spectacle) compte des SPECTACLES, pas des représentations :
--   la réponse change (Les Lucioles seul, 4 spectacles différents)
select id_theatre, count(distinct id_spectacle) as nb_spectacles, count(*) as nb_rep
from representation
group by id_theatre
order by id_theatre;

--  id_theatre | nb_spectacles | nb_rep
-- ------------+---------------+--------
--          53 |             2 |      3
--          55 |             4 |      4
--          61 |             2 |      2
--          62 |             2 |      3
--          63 |             3 |      4
-- (5 lignes)

-- ---------------------------------------------------------------------------------------
-- Q21. En quelle année le nombre moyen d'acteurs par représentation a-t-il été le plus
--      élevé ?
-- ---------------------------------------------------------------------------------------

-- ✓ On compare les moyennes NON arrondies (arrondir peut créer de faux ex aequo)
select annee, round(avg(nb), 2) as moy
from (select annee, id_spectacle, count(*) as nb
      from acteurs_rep
      group by annee, id_spectacle) as T
group by annee
having avg(nb) >= all (select avg(nb)
                       from (select annee, id_spectacle, count(*) as nb
                             from acteurs_rep
                             group by annee, id_spectacle) as T2
                       group by annee);

--  annee | moy
-- -------+------
--   2016 | 4.40
-- (1 ligne)

-- ✓ Même chose avec une expression de table commune (WITH)
with nb_par_rep as (
  select annee, id_spectacle, count(*) as nb
  from acteurs_rep
  group by annee, id_spectacle
), moy_par_annee as (
  select annee, avg(nb) as moy
  from nb_par_rep
  group by annee
)
select annee, round(moy, 2) as moy
from moy_par_annee
where moy = (select max(moy) from moy_par_annee);

--  annee | moy
-- -------+------
--   2016 | 4.40
-- (1 ligne)

-- ---------------------------------------------------------------------------------------
-- Q22. Quelle(s) troupe(s) compte(nt) le plus d'acteurs (membres) ayant participé à au
--      moins une représentation en 2016, quelle que soit la troupe qui la donne ?
-- ---------------------------------------------------------------------------------------

-- ✗ count(*) compte des PARTICIPATIONS : un membre qui a joué 3 fois compte 3 fois
select T.id_troupe, T.nom, count(*) as nb
from troupe as T
inner join acteurs_troupe as AT on AT.id_troupe = T.id_troupe
inner join acteurs_rep    as AR on AR.id_personne = AT.id_personne
where AR.annee = 2016
group by T.id_troupe, T.nom
order by nb desc;

--  id_troupe |           nom           | nb
-- -----------+-------------------------+----
--          4 | La compagnie du Chameau | 12
--          5 | Les virtuoses           | 10
--          6 | Le chene noir           |  7
--          8 | Le Rideau Rouge         |  6
--          3 | Le grand mix            |  3
--          2 | Les dindons d Avignon   |  3
-- (6 lignes)

-- ✓ count(distinct …)
select T.id_troupe, T.nom, count(distinct AT.id_personne) as nb_acteurs
from troupe as T
inner join acteurs_troupe as AT on AT.id_troupe = T.id_troupe
inner join acteurs_rep    as AR on AR.id_personne = AT.id_personne
where AR.annee = 2016
group by T.id_troupe, T.nom
having count(distinct AT.id_personne) >= all (
  select count(distinct AT2.id_personne)
  from acteurs_troupe as AT2
  inner join acteurs_rep as AR2 on AR2.id_personne = AT2.id_personne
  where AR2.annee = 2016
  group by AT2.id_troupe);

--  id_troupe |           nom           | nb_acteurs
-- -----------+-------------------------+------------
--          4 | La compagnie du Chameau |          7
-- (1 ligne)

-- ✓ Variante : uniquement les représentations données par LEUR troupe → autre réponse
select S.id_troupe, count(distinct AR.id_personne) as nb_acteurs
from spectacle as S
inner join acteurs_rep    as AR on AR.id_spectacle = S.id_spectacle
inner join acteurs_troupe as AT on AT.id_troupe = S.id_troupe
                               and AT.id_personne = AR.id_personne
where AR.annee = 2016
group by S.id_troupe
order by nb_acteurs desc;

--  id_troupe | nb_acteurs
-- -----------+------------
--          8 |          6
--          4 |          5
--          5 |          4
--          6 |          3
--          2 |          2
-- (5 lignes)

-- ---------------------------------------------------------------------------------------
-- Q23. Quelle troupe a engagé le plus grand nombre d'acteurs différents dans un même
--      spectacle (toutes années confondues) ? Même question pour l'année 2017.
-- ---------------------------------------------------------------------------------------

-- ✓ Toutes années : 1250 a 10 participations mais 9 acteurs différents (113 joue 2 fois)
select S.id_troupe, S.id_spectacle, count(distinct AR.id_personne) as nb_acteurs
from spectacle as S
inner join acteurs_rep as AR on AR.id_spectacle = S.id_spectacle
group by S.id_troupe, S.id_spectacle
having count(distinct AR.id_personne) >= all (select count(distinct id_personne)
                                              from acteurs_rep
                                              group by id_spectacle);

--  id_troupe | id_spectacle | nb_acteurs
-- -----------+--------------+------------
--          4 |         1250 |          9
-- (1 ligne)

-- ✓ En 2017
select S.id_troupe, S.id_spectacle, count(*) as nb_acteurs
from spectacle as S
inner join acteurs_rep as AR on AR.id_spectacle = S.id_spectacle
where AR.annee = 2017
group by S.id_troupe, S.id_spectacle
having count(*) >= all (select count(*)
                        from acteurs_rep
                        where annee = 2017
                        group by id_spectacle);

--  id_troupe | id_spectacle | nb_acteurs
-- -----------+--------------+------------
--          6 |         1600 |          4
--          8 |         1700 |          4
-- (2 lignes)

-- ✗ Compter les membres de la troupe (acteurs_troupe) au lieu des acteurs engagés
--   (acteurs_rep) : on mesure la TAILLE de la troupe → troupe 4 au lieu des troupes 6 et 8
select S.id_troupe, S.id_spectacle, count(distinct AT.id_personne) as nb
from spectacle as S
inner join representation as R  on R.id_spectacle = S.id_spectacle
inner join acteurs_troupe as AT on AT.id_troupe = S.id_troupe
where R.annee = 2017
group by S.id_troupe, S.id_spectacle
order by nb desc;

--  id_troupe | id_spectacle | nb
-- -----------+--------------+----
--          4 |         1900 | 10
--          5 |         1435 |  6
--          8 |         1700 |  6
--          6 |         1600 |  5
--          3 |         1500 |  4
-- (5 lignes)

-- #######################################################################################
--  NIVEAU 5 – REQUÊTES COMPLEXES : DIVISION, AUTO-JOINTURES, ENSEMBLES
-- #######################################################################################

-- ---------------------------------------------------------------------------------------
-- Q24. Donner les représentations pour lesquelles TOUS les acteurs de la troupe qui donne
--      le spectacle sont sur scène.
-- ---------------------------------------------------------------------------------------

-- ✗ Comparer seulement les NOMBRES : 1290/2014 a 3 acteurs comme la troupe 2… mais dont un
--   invité (154) et 116, membre de la troupe, est absent → FAUX POSITIF.
--   Idem pour 1600/2016 (5 acteurs = 5 membres, mais 2 invités et 2 membres absents)
select AR.id_spectacle, AR.annee, count(*) as nb
from acteurs_rep as AR
inner join spectacle as S on S.id_spectacle = AR.id_spectacle
group by AR.id_spectacle, AR.annee, S.id_troupe
having count(*) = (select count(*)
                   from acteurs_troupe as AT
                   where AT.id_troupe = S.id_troupe)
order by AR.id_spectacle, AR.annee;

--  id_spectacle | annee | nb
-- --------------+-------+----
--          1290 |  2014 |  3
--          1290 |  2015 |  3
--          1600 |  2016 |  5
--          1700 |  2016 |  6
-- (4 lignes)

-- ✓ Méthode 1 : ne compter que les acteurs sur scène qui SONT membres de la troupe
select AR.id_spectacle, AR.annee
from acteurs_rep as AR
inner join spectacle      as S  on S.id_spectacle = AR.id_spectacle
inner join acteurs_troupe as AT on AT.id_troupe = S.id_troupe
                               and AT.id_personne = AR.id_personne
group by AR.id_spectacle, AR.annee, S.id_troupe
having count(*) = (select count(*)
                   from acteurs_troupe as AT2
                   where AT2.id_troupe = S.id_troupe)
order by AR.id_spectacle, AR.annee;

--  id_spectacle | annee
-- --------------+-------
--          1290 |  2015
--          1700 |  2016
-- (2 lignes)

-- ✓ Méthode 2 : double NOT EXISTS (« il n'existe pas de membre de la troupe absent »)
select R.id_spectacle, R.annee
from representation as R
inner join spectacle as S on S.id_spectacle = R.id_spectacle
where exists (select * from acteurs_troupe AT where AT.id_troupe = S.id_troupe)
  and not exists (select *
                  from acteurs_troupe as AT
                  where AT.id_troupe = S.id_troupe
                    and not exists (select *
                                    from acteurs_rep as AR
                                    where AR.id_spectacle = R.id_spectacle
                                      and AR.annee        = R.annee
                                      and AR.id_personne  = AT.id_personne))
order by R.id_spectacle, R.annee;

--  id_spectacle | annee
-- --------------+-------
--          1290 |  2015
--          1700 |  2016
-- (2 lignes)

-- ---------------------------------------------------------------------------------------
-- Q25. Donner le nom des acteurs qui ont joué tous les genres de pièces.
-- ---------------------------------------------------------------------------------------

-- ✓ Par comptage (count(distinct …) ignore les NULL : la pièce 507 ne crée pas de genre)
select P.nom, count(distinct PI.genre) as nb_genres
from personne as P
inner join acteurs_rep as AR on AR.id_personne = P.id_personne
inner join spectacle   as S  on S.id_spectacle = AR.id_spectacle
inner join piece       as PI on PI.id_piece    = S.id_piece
group by P.id_personne, P.nom
having count(distinct PI.genre) = (select count(distinct genre) from piece);

--      nom      | nb_genres
-- --------------+-----------
--  Gerard Gelas |         5
-- (1 ligne)

-- ✗ Sans DISTINCT : on compte des participations, pas des genres → Romane Borhinger
--   (3 genres seulement) sort aussi
select P.nom, count(PI.genre) as nb
from personne as P
inner join acteurs_rep as AR on AR.id_personne = P.id_personne
inner join spectacle   as S  on S.id_spectacle = AR.id_spectacle
inner join piece       as PI on PI.id_piece    = S.id_piece
group by P.id_personne, P.nom
having count(PI.genre) >= (select count(distinct genre) from piece)
order by nb desc;

--        nom        | nb
-- ------------------+----
--  Gerard Gelas     |  7
--  Romane Borhinger |  5
-- (2 lignes)

-- ✓ Par double NOT EXISTS : « il n'existe pas de genre que l'acteur n'ait pas joué »
select P.nom
from personne as P
where exists (select * from acteurs_rep AR where AR.id_personne = P.id_personne)
  and not exists (select *
                  from piece as G
                  where G.genre is not null
                    and not exists (select *
                                    from acteurs_rep as AR
                                    inner join spectacle as S  on S.id_spectacle = AR.id_spectacle
                                    inner join piece     as PI on PI.id_piece    = S.id_piece
                                    where AR.id_personne = P.id_personne
                                      and PI.genre       = G.genre));

--      nom
-- --------------
--  Gerard Gelas
-- (1 ligne)

-- ---------------------------------------------------------------------------------------
-- Q26. Donner les couples de spectacles qui ont au moins 3 acteurs en commun.
-- ---------------------------------------------------------------------------------------

-- ✗ count(*) : 155 a joué 2 fois dans 1435 et 2 fois dans 1600 → 4 lignes pour 1 acteur
--   → le couple (1435, 1600) sort avec seulement 2 acteurs communs
select S1.id_spectacle, S2.id_spectacle, count(*) as nb
from acteurs_rep as S1
inner join acteurs_rep as S2 on S1.id_personne = S2.id_personne
                            and S1.id_spectacle < S2.id_spectacle
group by S1.id_spectacle, S2.id_spectacle
having count(*) >= 3
order by 1, 2;

--  id_spectacle | id_spectacle | nb
-- --------------+--------------+----
--          1120 |         1290 |  3
--          1250 |         1290 |  5
--          1250 |         1344 |  3
--          1250 |         1600 |  5
--          1250 |         1900 |  3
--          1344 |         1435 |  4
--          1344 |         1600 |  4
--          1435 |         1600 |  5
-- (8 lignes)

-- ✓ count(distinct …)
select S1.id_spectacle, S2.id_spectacle, count(distinct S1.id_personne) as nb_communs
from acteurs_rep as S1
inner join acteurs_rep as S2 on S1.id_personne = S2.id_personne
                            and S1.id_spectacle < S2.id_spectacle
group by S1.id_spectacle, S2.id_spectacle
having count(distinct S1.id_personne) >= 3
order by 1, 2;

--  id_spectacle | id_spectacle | nb_communs
-- --------------+--------------+------------
--          1250 |         1344 |          3
--          1250 |         1600 |          4
--          1344 |         1600 |          3
-- (3 lignes)

-- ✗ « <> » au lieu de « < » : chaque couple apparaît deux fois, (a,b) et (b,a)
select S1.id_spectacle, S2.id_spectacle
from acteurs_rep as S1
inner join acteurs_rep as S2 on S1.id_personne = S2.id_personne
                            and S1.id_spectacle <> S2.id_spectacle
group by S1.id_spectacle, S2.id_spectacle
having count(distinct S1.id_personne) >= 3
order by 1, 2;

--  id_spectacle | id_spectacle
-- --------------+--------------
--          1250 |         1344
--          1250 |         1600
--          1344 |         1250
--          1344 |         1600
--          1600 |         1250
--          1600 |         1344
-- (6 lignes)

-- ---------------------------------------------------------------------------------------
-- Q27. Donner les spectacles (avec le nom de la pièce) joués au moins deux années
--      consécutives.
-- ---------------------------------------------------------------------------------------

-- ✗ Sans DISTINCT : 1290 (2014-2015-2016) et 1700 (2016-2017-2018) sortent deux fois
select R1.id_spectacle, R1.annee, R2.annee
from representation as R1
inner join representation as R2 on R2.id_spectacle = R1.id_spectacle
                               and R2.annee = R1.annee + 1
order by 1, 2;

--  id_spectacle | annee | annee
-- --------------+-------+-------
--          1290 |  2014 |  2015
--          1290 |  2015 |  2016
--          1600 |  2016 |  2017
--          1700 |  2016 |  2017
--          1700 |  2017 |  2018
-- (5 lignes)

-- ✓
select distinct S.id_spectacle, PI.nom
from representation as R1
inner join representation as R2 on R2.id_spectacle = R1.id_spectacle
                               and R2.annee = R1.annee + 1
inner join spectacle as S  on S.id_spectacle = R1.id_spectacle
inner join piece     as PI on PI.id_piece    = S.id_piece
order by S.id_spectacle;

--  id_spectacle |           nom
-- --------------+--------------------------
--          1290 | Othello
--          1600 | Le tour complet du coeur
--          1700 | La Mouette
-- (3 lignes)

-- ---------------------------------------------------------------------------------------
-- Q28. a) Quelles personnes sont à la fois auteurs d'une pièce et acteurs ?
--      b) Quels metteurs en scène ont joué dans leur propre spectacle ?
-- ---------------------------------------------------------------------------------------

-- ✓ a) INTERSECT
select P.id_personne, P.nom
from personne as P inner join co_auteurs  as C  on C.id_personne  = P.id_personne
intersect
select P.id_personne, P.nom
from personne as P inner join acteurs_rep as AR on AR.id_personne = P.id_personne
order by 1;

--  id_personne |     nom
-- -------------+--------------
--           61 | Jean dici
--           62 | John touvu
--          120 | Marie Martin
--          121 | Marie Martin
--          155 | Gerard Gelas
-- (5 lignes)

-- ✓ a) Équivalent avec IN
select id_personne, nom
from personne
where id_personne in (select id_personne from co_auteurs)
  and id_personne in (select id_personne from acteurs_rep)
order by 1;

--  id_personne |     nom
-- -------------+--------------
--           61 | Jean dici
--           62 | John touvu
--          120 | Marie Martin
--          121 | Marie Martin
--          155 | Gerard Gelas
-- (5 lignes)

-- ✗ a) Jointure directe sans DISTINCT : une ligne par (pièce écrite × représentation jouée)
select P.nom, count(*) as nb_lignes
from personne as P
inner join co_auteurs  as C  on C.id_personne  = P.id_personne
inner join acteurs_rep as AR on AR.id_personne = P.id_personne
group by P.id_personne, P.nom
order by P.nom;

--      nom      | nb_lignes
-- --------------+-----------
--  Gerard Gelas |        14
--  Jean dici    |         6
--  John touvu   |         6
--  Marie Martin |         2
--  Marie Martin |         2
-- (5 lignes)

-- ✓ b) Corrélation entre la ligne du spectacle et la sous-requête
select distinct S.id_spectacle, P.nom as metteur_en_scene
from spectacle as S
inner join personne as P on P.id_personne = S.id_personne
where S.id_personne in (select AR.id_personne
                        from acteurs_rep as AR
                        where AR.id_spectacle = S.id_spectacle)
order by S.id_spectacle;

--  id_spectacle | metteur_en_scene
-- --------------+------------------
--          1600 | Gerard Gelas
--          1700 | Marie Martin
-- (2 lignes)

-- ✗ b) Sans corrélation : « metteurs en scène qui ont joué… dans n'importe quel spectacle »
select distinct S.id_spectacle, P.nom as metteur_en_scene
from spectacle as S
inner join personne as P on P.id_personne = S.id_personne
where S.id_personne in (select id_personne from acteurs_rep)
order by S.id_spectacle;

--  id_spectacle | metteur_en_scene
-- --------------+------------------
--          1120 | Gerard Dumas
--          1250 | Serge Barbuscia
--          1290 | Jean dici
--          1344 | Jean Naiplu
--          1435 | Gerard Dumas
--          1550 | Gerard Depardieu
--          1600 | Gerard Gelas
--          1700 | Marie Martin
--          1800 | Marie Martin
--          1900 | Gerard Dumas
-- (10 lignes)

-- ---------------------------------------------------------------------------------------
-- Q29. Dans quel(s) théâtre(s) les troupes comptant au moins un acteur prénommé Gérard
--      ont-elles donné le plus de représentations ?
-- ---------------------------------------------------------------------------------------

-- Troupes concernées (attention : Gérard avec accent, troupe 8)
select distinct AT.id_troupe, P.nom
from acteurs_troupe as AT
inner join personne as P on P.id_personne = AT.id_personne
where translate(P.nom, 'éÉ', 'eE') ilike 'gerard %'
order by 1;

--  id_troupe |       nom
-- -----------+------------------
--          2 | Gerard Depardieu
--          4 | Gerard Dumas
--          4 | Gerard Gelas
--          5 | Gerard Gelas
--          6 | Gerard Dumas
--          8 | Gérard Lefranc
-- (6 lignes)

-- ✓
select T.id_theatre, T.nom, count(*) as nb_representations
from theatre as T
inner join representation as R on R.id_theatre   = T.id_theatre
inner join spectacle      as S on S.id_spectacle = R.id_spectacle
where S.id_troupe in (select AT.id_troupe
                      from acteurs_troupe as AT
                      inner join personne as P on P.id_personne = AT.id_personne
                      where translate(P.nom, 'éÉ', 'eE') ilike 'gerard %')
group by T.id_theatre, T.nom
having count(*) >= all (select count(*)
                        from representation as R
                        inner join spectacle as S on S.id_spectacle = R.id_spectacle
                        where S.id_troupe in (select AT.id_troupe
                                              from acteurs_troupe as AT
                                              inner join personne as P on P.id_personne = AT.id_personne
                                              where translate(P.nom, 'éÉ', 'eE') ilike 'gerard %')
                        group by R.id_theatre);

--  id_theatre |     nom      | nb_representations
-- ------------+--------------+--------------------
--          55 | Les Lucioles |                  4
-- (1 ligne)

-- ✗ Jointure avec acteurs_troupe dans la requête principale au lieu d'un IN : une troupe
--   avec 2 « Gérard » (troupe 4 : Gelas et Dumas) voit ses représentations comptées 2 fois
--   (le gagnant ne change pas ici, mais les nombres sont faux)
select T.id_theatre, T.nom, count(*) as nb
from theatre as T
inner join representation as R  on R.id_theatre   = T.id_theatre
inner join spectacle      as S  on S.id_spectacle = R.id_spectacle
inner join acteurs_troupe as AT on AT.id_troupe   = S.id_troupe
inner join personne       as P  on P.id_personne  = AT.id_personne
where translate(P.nom, 'éÉ', 'eE') ilike 'gerard %'
group by T.id_theatre, T.nom
order by nb desc;

--  id_theatre |      nom       | nb
-- ------------+----------------+----
--          55 | Les Lucioles   |  6
--          62 | Le Balcon      |  4
--          53 | Le Bourg Neuf  |  3
--          63 | La Manufacture |  3
--          61 | Le Chene Noir  |  2
-- (5 lignes)

