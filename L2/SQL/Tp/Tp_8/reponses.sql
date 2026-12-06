/* Question 1
 * SELECT nom
 * FROM personne
 * WHERE nom LIKE 'Jean %' OR nom ILIKE 'Gerard %'
 */

/* Question 2
 * SELECT nom, adresse
 * FROM troupe
 * WHERE ville IN('Paris', 'Avignon') AND adresse != '' AND adresse IS NOT NULL
 */

/* Question 3
 * SELECT nom, genre
 * FROM piece
 * WHERE genre != 'Tragedie' OR genre IS NULL
 */

/* Question 4
 * SELECT theatre.nom, personne.nom
 * FROM theatre
 * LEFT JOIN personne USING(id_personne)
 */

/* Question 5
 * SELECT p.nom, t.nom, per.nom
 * FROM spectacle s
 * JOIN piece p USING(id_piece)
 * JOIN troupe t USING(id_troupe)
 * JOIN personne per ON s.id_personne = per.id_personne
 */

/* Question 6
 * SELECT t.nom, COUNT(a.id_personne) AS nbr_personne
 * FROM acteurs_troupe a
 * RIGHT JOIN troupe t USING(id_troupe)
 * GROUP BY a.id_troupe, t.nom
 */

/* Question 7
 * SELECT COUNT(*)
 * FROM troupe
 * WHERE id_troupe IN (
 *     SELECT id_troupe
 *     FROM acteurs_troupe
 *     GROUP BY id_troupe
 *     HAVING COUNT(id_personne) > 5
 * )
 */

/* Question 8
 * SELECT pers.nom, COUNT(id_spectacle), COUNT(DISTINCT spe.id_spectacle)
 * FROM acteurs_rep
 * JOIN personne pers USING(id_personne)
 * JOIN representation rep USING(id_spectacle)
 * JOIN spectacle spe USING(id_spectacle)
 * GROUP BY pers.id_personne, pers.nom
 * ORDER BY COUNT(id_spectacle) DESC
 */

/* Question 9
 * SELECT annee, AVG(id_personne) AS moyenne
 * FROM acteurs_rep
 * GROUP BY annee
 * ORDER BY AVG(id_personne) DESC
 */

/* Question 10
 * SELECT t.nom, 100 * COUNT(id_spectacle) / (
 *     SELECT COUNT(*)
 *     FROM representation
 * ) AS pourcentage
 * FROM representation r
 * JOIN theatre t USING(id_theatre)
 * GROUP BY t.id_theatre, t.nom
 */

/* Question 11
 * SELECT p.nom, r.annee, r.id_spectacle
 * FROM piece p
 * JOIN spectacle s USING(id_piece)
 * JOIN representation r USING(id_spectacle)
 * WHERE r.annee IN(
 *     SELECT annee
 *     FROM acteurs_rep
 *     JOIN personne USING(id_personne)
 *     WHERE nom = 'Jean Deluc'
 * )
 */

/* Question 12
 * SELECT DISTINCT nom
 * FROM personne
 * NATURAL JOIN acteurs_rep p
 * WHERE NOT EXISTS (
 *     SELECT *
 *     FROM acteurs_rep
 *     WHERE id_personne = p.id_personne AND annee = 2017
 * )
 */

/* Question 13
 * SELECT troupe.nom, COUNT(acteurs_troupe.id_personne)
 * FROM acteurs_troupe
 * JOIN troupe USING(id_troupe)
 * WHERE id_troupe NOT IN(
 *     SELECT id_troupe
 *     FROM spectacle
 *     JOIN representation USING(id_spectacle)
 *     WHERE annee = 2015
 * )
 * GROUP BY acteurs_troupe.id_troupe, troupe.nom
 */

/* Question 14
 * SELECT COUNT(*)
 * FROM personne
 * FULL JOIN theatre USING(id_personne)
 * WHERE id_theatre IS NULL
 */

/* Question 15
 * SELECT nom
 * FROM piece
 * JOIN spectacle USING(id_piece)
 * LEFT JOIN representation USING(id_spectacle)
 * WHERE annee IS NULL
 */

/* Question 16
 * SELECT t.nom, personne.nom
 * FROM personne
 * JOIN acteurs_troupe USING(id_personne)
 * JOIN troupe t USING(id_troupe)
 * WHERE personne.id_personne NOT IN(
 *     SELECT acteurs_rep.id_personne
 *     FROM spectacle
 *     JOIN representation USING(id_spectacle)
 *     JOIN acteurs_rep USING(id_spectacle)
 *     WHERE representation.annee = 2017 AND spectacle.id_troupe = t.id_troupe
 * )
 */

/* Question 17
 * SELECT id_spectacle, COUNT(id_personne) AS nbr_personne
 * FROM acteurs_rep
 * GROUP BY id_spectacle
 * HAVING COUNT(id_personne) <= ALL(
 *     SELECT COUNT(id_personne)
 *     FROM acteurs_rep
 *     GROUP BY id_spectacle
 * )
 */

/* Question 18
 * SELECT id_spectacle, COUNT(id_personne)
 * FROM acteurs_rep
 * WHERE annee = 2015
 * GROUP BY id_spectacle
 * HAVING COUNT(id_personne) >= ALL(
 *     SELECT COUNT(id_personne)
 *     FROM acteurs_rep
 *     WHERE annee = 2015
 *     GROUP BY id_spectacle
 * )
 */

/* Question 19
 * SELECT nom, COUNT(id_spectacle)
 * FROM piece
 * JOIN spectacle USING(id_piece)
 * JOIN representation USING(id_spectacle)
 * GROUP BY piece.id_piece, piece.nom 
 * HAVING COUNT(id_spectacle) >= ALL(
 *     SELECT COUNT(id_spectacle)
 *     FROM piece
 *     JOIN spectacle USING(id_piece)
 *     JOIN representation USING(id_spectacle)
 *     GROUP BY id_piece 
 * )
 */

/* Question 20
 * SELECT theatre.nom, personne.nom, COUNT(id_spectacle)
 * FROM theatre
 * JOIN personne USING(id_personne)
 * JOIN representation USING(id_theatre)
 * GROUP BY id_theatre, theatre.nom, personne.nom
 * HAVING COUNT(id_spectacle) >= ALL(
 *     SELECT COUNT(id_spectacle)
 *     FROM representation
 *     GROUP BY id_theatre    
 * )
 */

/* Question 21
 * SELECT annee, COUNT(id_personne) / COUNT(DISTINCT id_spectacle) AS moyenne
 * FROM acteurs_rep
 * GROUP BY annee
 * HAVING COUNT(id_personne) / COUNT(DISTINCT id_spectacle) >= ALL(
 *     SELECT COUNT(id_personne) / COUNT(DISTINCT id_spectacle)
 *     FROM acteurs_rep
 *     GROUP BY annee
 * )
 */

/* Question 22
 * SELECT troupe.nom, COUNT(acteurs_rep.id_personne)
 * FROM acteurs_troupe
 * JOIN personne USING(id_personne)
 * JOIN acteurs_rep USING(id_personne)
 * JOIN troupe USING(id_troupe)
 * WHERE annee = 2016
 * GROUP BY id_troupe, troupe.nom
 * HAVING COUNT(acteurs_rep.id_personne) >= ALL(
 *     SELECT COUNT(acteurs_rep.id_personne)
 *     FROM acteurs_troupe
 *     JOIN personne USING(id_personne)
 *     JOIN acteurs_rep USING(id_personne)
 *     WHERE annee = 2016
 *     GROUP BY id_troupe
 * )
 */

/* Question 23
 * SELECT id_troupe, COUNT(DISTINCT acteurs_rep.id_personne)
 * FROM spectacle
 * JOIN representation USING(id_spectacle)
 * JOIN acteurs_rep USING(id_spectacle, annee)
 * JOIN troupe USING(id_troupe)
 * WHERE annee = 2017                      -- A supp pour toutes les années
 * GROUP BY id_troupe, id_spectacle
 * HAVING COUNT(DISTINCT acteurs_rep.id_personne) >= ALL(
 *     SELECT COUNT(DISTINCT acteurs_rep.id_personne)
 *     FROM spectacle
 *     JOIN representation USING(id_spectacle)
 *     JOIN acteurs_rep USING(id_spectacle, annee)
 *     WHERE annee = 2017                  -- A supp pour toutes les années
 *     GROUP BY id_troupe, id_spectacle
 * )
 */

/* Question 24
 * SELECT acteurs_rep.id_spectacle, acteurs_rep.annee, COUNT(acteurs_rep.id_personne)
 * FROM spectacle spe
 * JOIN acteurs_rep USING(id_spectacle)
 * JOIN acteurs_troupe
 * ON acteurs_troupe.id_troupe = spe.id_troupe
 * AND acteurs_troupe.id_personne = acteurs_rep.id_personne
 * GROUP BY spe.id_troupe, acteurs_rep.id_spectacle, acteurs_rep.annee
 * HAVING COUNT(acteurs_rep.id_personne) = (
 *     SELECT COUNT(id_personne)
 *     FROM acteurs_troupe
 *     WHERE id_troupe = spe.id_troupe
 *     GROUP BY id_troupe
 * )
 */

/* Question 25
 * SELECT nom
 * FROM (
 *     SELECT acteurs_rep.id_personne, COUNT(DISTINCT genre) AS nbr_genre
 *     FROM acteurs_rep
 *     JOIN representation USING(id_spectacle)
 *     JOIN spectacle USING(id_spectacle)
 *     JOIN piece USING(id_piece)
 *     GROUP BY acteurs_rep.id_personne
 * ) AS pers_genre
 * JOIN personne USING(id_personne)
 * WHERE nbr_genre = (
 *     SELECT COUNT(DISTINCT genre)
 *     FROM piece
 * )
 */

/* Question 26
 * SELECT S1.id_spectacle, S2.id_spectacle, COUNT(DISTINCT S1.id_personne) as nbr_personne
 * FROM acteurs_rep S1
 * JOIN acteurs_rep S2
 * ON S1.id_personne = S2.id_personne
 * AND S1.id_spectacle < S2.id_spectacle
 * GROUP BY S1.id_spectacle, S2.id_spectacle
 * HAVING COUNT(DISTINCT S1.id_personne) >= 3
 */

/* Question 27
 * SELECT DISTINCT nom
 * FROM spectacle
 * JOIN representation R1 USING(id_spectacle) 
 * JOIN representation R2
 * ON R1.id_spectacle = R2.id_spectacle
 * AND R1.annee = R2.annee + 1
 * JOIN piece USING(id_piece) 
 */

/* Question 28
 * SELECT DISTINCT id_personne, nom
 * FROM co_auteurs
 * JOIN personne USING(id_personne)
 * JOIN acteurs_rep USING(id_personne)
 * 
 * 
 * SELECT DISTINCT id_personne, nom
 * FROM spectacle
 * JOIN acteurs_rep USING(id_personne, id_spectacle)
 * JOIN personne USING(id_personne)
 */

/* Question 29
 * WITH gerard AS (
 *     SELECT DISTINCT id_troupe, troupe.nom
 *     FROM acteurs_troupe
 *     JOIN personne USING(id_personne)
 *     JOIN troupe USING(id_troupe)
 *     WHERE personne.nom ILIKE 'gerard%' OR personne.nom ILIKE 'gérard%'
 * )
 * SELECT theatre.nom, COUNT(id_spectacle)
 * FROM spectacle
 * JOIN representation USING(id_spectacle)
 * JOIN theatre USING(id_theatre)
 * JOIN gerard USING(id_troupe)
 * GROUP BY theatre.id_theatre, theatre.nom
 * HAVING COUNT(id_spectacle) >= ALL(
 *     SELECT COUNT(id_spectacle)
 *     FROM representation
 *     JOIN spectacle USING(id_spectacle)
 *     JOIN gerard USING(id_troupe)
 *     GROUP BY id_theatre
 * )
 */