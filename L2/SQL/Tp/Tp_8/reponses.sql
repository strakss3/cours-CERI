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

/* Question 17*/
SELECT troupe.nom, COUNT(id_personne)
FROM acteurs_rep
GROUP BY id_spectacle
HAVING COUNT(id_personne) <= ALL(
    SELECT COUNT(id_personne)
    FROM acteurs_rep
    GROUP BY id_spectacle
)


/* Question 18*/
/* Question 19*/
/* Question 20*/
/* Question 21*/
/* Question 22*/
/* Question 23*/
/* Question 24*/
/* Question 25*/
/* Question 26*/
/* Question 27*/
/* Question 28*/
/* Question 29*/