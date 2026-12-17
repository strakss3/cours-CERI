-- ============================================================
-- Jeu de données de démonstration - L'Élan & Spa
-- SGBD : PostgreSQL
--
-- ATTENTION : ce script vide TOUTES les tables du schéma listées
-- ci-dessous, puis réinitialise les colonnes IDENTITY.
-- À exécuter uniquement sur une base de test.
--
-- Les mots de passe ci-dessous sont des valeurs fictives de démonstration.
-- Remplacez-les par les hachages attendus par votre application.
-- ============================================================

BEGIN;

-- 1) Vidage complet et remise à zéro des compteurs AUTO-INCREMENT.
-- CASCADE tient compte des dépendances de clés étrangères.
TRUNCATE TABLE
    Reservation_cours,
    Facture_cours,
    Facture_achat,
    Facture_location,
    Historique_article_achat,
    Historique_article_location,
    Facture,
    Historique_achat,
    Historique_location,
    Article_achat,
    Article_location,
    Cours,
    Habilitation_coach,
    Adherant,
    Coach,
    Salle,
    Formule,
    Login,
    Acces
RESTART IDENTITY CASCADE;


-- ============================================================
-- 2) ACCES
-- Valeurs : 1 = droit accordé ; 0 = droit non accordé.
-- Les droits suivent la matrice du CCFD (section 4).
-- ============================================================

INSERT INTO Acces (
    type_acces,
    fiche_adherant,
    coordonnees_bancaires,
    logins_coachs_acceuils,
    historique_cours,
    changement_formule,
    desinscription_adherant,
    coordonnees_adherant_desinscrit,
    formules_tarifs,
    planning_cours_coll,
    reservation_perso,
    liste_inscrits_cours,
    fiches_coachs,
    habilitations_coachs,
    disponibilites_coachs,
    salles_espaces,
    catalogue_articles,
    stock_articles,
    historique_achats_prets,
    retours_articles,
    factures
) VALUES
-- Adhérent : accès à sa fiche, ses réservations et son historique.
('Adherent',   1, 1, 0, 1, 1, 0, 0, 1, 1, 1, 0, 1, 1, 1, 1, 1, 0, 1, 0, 1),

-- Coach : accès à ses cours, ses inscrits et ses informations professionnelles.
('Coach',      0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 0, 0, 0, 0, 0),

-- Accueil : gestion courante des adhérents, réservations et opérations boutique.
('Accueil',    1, 1, 0, 1, 1, 1, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1),

-- Responsable : gestion et administration de l'ensemble des données métier.
('Responsable',1, 1, 1, 1, 1, 1, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1),

-- Système : droits techniques nécessaires aux traitements automatiques.
('Systeme',    1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1);


-- ============================================================
-- 3) FORMULE
-- Les quotas correspondent exactement aux RG14, RG15 et RG16.
-- ============================================================

INSERT INTO Formule (nom, acces, nbr_cours_coll, nbr_cours_part) VALUES
('Autonome',   'Acces illimite en autonomie',                         0, 0),
('Collectif',  'Autonomie illimitee',                                  2, 0),
('Particulier','Autonomie illimitee avec cours collectifs et prives',  2, 2);


-- ============================================================
-- 4) LOGIN
-- Les adhérents se connectent avec leur email (RG07).
-- Les coachs utilisent nom.prenom (ex. sarah.martin).
-- Comptes du personnel imposés par le responsable (RG08).
-- ============================================================

INSERT INTO Login (identifiant, password, type_acces) VALUES
('alice.durand@example.fr',  'DEMO_HASH_A_REMPLACER_01', 'Adherent'),
('lucas.martin@example.fr',  'DEMO_HASH_A_REMPLACER_02', 'Adherent'),
('emma.bernard@example.fr',  'DEMO_HASH_A_REMPLACER_03', 'Adherent'),
('hugo.petit@example.fr',    'DEMO_HASH_A_REMPLACER_04', 'Adherent'),

('sarah.martin',             'DEMO_HASH_A_REMPLACER_05', 'Coach'),
('camille.leroy',            'DEMO_HASH_A_REMPLACER_06', 'Coach'),
('thomas.moreau',            'DEMO_HASH_A_REMPLACER_07', 'Coach'),
('marc.garcia',              'DEMO_HASH_A_REMPLACER_08', 'Coach'),

('accueil',                  'DEMO_HASH_A_REMPLACER_09', 'Accueil'),
('responsable',              'DEMO_HASH_A_REMPLACER_10', 'Responsable');


-- ============================================================
-- 5) ADHERANT
-- Le RIB est représenté par une valeur fictive dans cette base
-- de démonstration. Les emails correspondent aux identifiants Login.
-- ============================================================

INSERT INTO Adherant (
    nom, prenom, adresse, email, RIB, id_formule,
    date_insciptn, date_desinscription, date_modif_formule
) VALUES
(
    'Durand', 'Alice', '12 rue des Lilas, 84000 Avignon',
    'alice.durand@example.fr', 'FR76 0000 0000 0000 0000 0000 001',
    (SELECT id_formule FROM Formule WHERE nom = 'Collectif'),
    DATE '2026-09-01', NULL, NULL
),
(
    'Martin', 'Lucas', '8 avenue Victor Hugo, 84000 Avignon',
    'lucas.martin@example.fr', 'FR76 0000 0000 0000 0000 0000 002',
    (SELECT id_formule FROM Formule WHERE nom = 'Particulier'),
    DATE '2026-09-03', NULL, DATE '2026-12-01'
),
(
    'Bernard', 'Emma', '25 chemin des Ecoles, 84140 Montfavet',
    'emma.bernard@example.fr', 'FR76 0000 0000 0000 0000 0000 003',
    (SELECT id_formule FROM Formule WHERE nom = 'Autonome'),
    DATE '2026-10-12', NULL, NULL
),
(
    'Petit', 'Hugo', '4 place de la Mairie, 84310 Morières-les-Avignon',
    'hugo.petit@example.fr', 'FR76 0000 0000 0000 0000 0000 004',
    (SELECT id_formule FROM Formule WHERE nom = 'Collectif'),
    DATE '2026-11-05', NULL, NULL
);


-- ============================================================
-- 6) COACH et HABILITATION_COACH
-- Spécialités reprises du programme du semestre :
-- Sarah : Yoga, Pilates, Stretching.
-- Camille : Aquagym, Aquabike, Aquafitness.
-- Thomas : Bodypump, Circuit Training.
-- Marc : CAF, Zumba.
-- ============================================================

INSERT INTO Coach (id_coach, nom, prenom) VALUES
('sarah.martin',  'Martin',  'Sarah'),
('camille.leroy', 'Leroy',   'Camille'),
('thomas.moreau', 'Moreau',  'Thomas'),
('marc.garcia',   'Garcia',  'Marc');

INSERT INTO Habilitation_coach (id_coach, habilitation) VALUES
('sarah.martin',  'Yoga'),
('sarah.martin',  'Pilates'),
('sarah.martin',  'Stretching'),

('camille.leroy', 'Aquagym'),
('camille.leroy', 'Aquabike'),
('camille.leroy', 'Aquafitness'),

('thomas.moreau', 'Bodypump'),
('thomas.moreau', 'Circuit Training'),

('marc.garcia',   'CAF'),
('marc.garcia',   'Zumba');


-- ============================================================
-- 7) SALLE
-- Espaces issus du sujet : salles polyvalentes, piscine,
-- musculation/cardio et espace détente.
-- ============================================================

INSERT INTO Salle (nom, type, capacite) VALUES
('Salle 1', 'Salle polyvalente', 25),
('Salle 2', 'Salle polyvalente', 20),
('Piscine', 'Espace aquatique', 30),
('Espace musculation', 'Musculation et cardio', 20),
('Espace detente', 'Sauna et hammam', 12);


-- ============================================================
-- 8) COURS
-- Les dates sont celles d'une semaine d'exemple en janvier 2027.
-- Les horaires sont des heures entières car Cours.creneau est INT.
-- Les affectations respectent les disponibilités indiquées dans
-- le programme du semestre et évitent les chevauchements coach/salle.
-- ============================================================

INSERT INTO Cours (
    type_cours, date, creneau, id_coach, id_salle, capacite, prix
) VALUES
-- Sarah : Yoga le lundi matin (disponibilité 9h-12h).
(
    'Yoga', DATE '2027-01-04', 10,
    'sarah.martin',
    (SELECT id_salle FROM Salle WHERE nom = 'Salle 2'),
    15, 8.00
),

-- Marc : CAF le lundi après-midi (disponibilité 15h-20h).
(
    'CAF', DATE '2027-01-04', 16,
    'marc.garcia',
    (SELECT id_salle FROM Salle WHERE nom = 'Salle 1'),
    20, 8.00
),

-- Thomas : Bodypump le mardi (disponibilité 15h-20h).
(
    'Bodypump', DATE '2027-01-05', 16,
    'thomas.moreau',
    (SELECT id_salle FROM Salle WHERE nom = 'Salle 1'),
    20, 9.00
),

-- Camille : Aquagym le mercredi (disponibilité 9h-14h).
(
    'Aquagym', DATE '2027-01-06', 10,
    'camille.leroy',
    (SELECT id_salle FROM Salle WHERE nom = 'Piscine'),
    25, 9.00
),

-- Marc : Zumba le jeudi (disponibilité 10h-14h).
(
    'Zumba', DATE '2027-01-07', 11,
    'marc.garcia',
    (SELECT id_salle FROM Salle WHERE nom = 'Salle 1'),
    20, 8.00
),

-- Sarah : Pilates le jeudi (disponibilité 14h-18h).
(
    'Pilates', DATE '2027-01-07', 15,
    'sarah.martin',
    (SELECT id_salle FROM Salle WHERE nom = 'Salle 2'),
    15, 8.00
),

-- Thomas : Circuit Training le vendredi (disponibilité 8h-12h).
(
    'Circuit Training', DATE '2027-01-08', 9,
    'thomas.moreau',
    (SELECT id_salle FROM Salle WHERE nom = 'Salle 1'),
    18, 9.00
),

-- Camille : Aquabike le samedi (disponibilité 9h-13h).
(
    'Aquabike', DATE '2027-01-09', 10,
    'camille.leroy',
    (SELECT id_salle FROM Salle WHERE nom = 'Piscine'),
    20, 9.00
);


-- ============================================================
-- 9) RESERVATION_COURS
-- Les adhérents ne sont pas inscrits à deux cours simultanés.
-- ============================================================

INSERT INTO Reservation_cours (id_cours, id_adherant) VALUES
(
    (SELECT id_cours FROM Cours WHERE type_cours = 'Yoga' AND date = DATE '2027-01-04' AND creneau = 10),
    (SELECT id_adherant FROM Adherant WHERE email = 'alice.durand@example.fr')
),
(
    (SELECT id_cours FROM Cours WHERE type_cours = 'Aquagym' AND date = DATE '2027-01-06' AND creneau = 10),
    (SELECT id_adherant FROM Adherant WHERE email = 'lucas.martin@example.fr')
),
(
    (SELECT id_cours FROM Cours WHERE type_cours = 'Zumba' AND date = DATE '2027-01-07' AND creneau = 11),
    (SELECT id_adherant FROM Adherant WHERE email = 'emma.bernard@example.fr')
),
(
    (SELECT id_cours FROM Cours WHERE type_cours = 'Pilates' AND date = DATE '2027-01-07' AND creneau = 15),
    (SELECT id_adherant FROM Adherant WHERE email = 'alice.durand@example.fr')
),
(
    (SELECT id_cours FROM Cours WHERE type_cours = 'Circuit Training' AND date = DATE '2027-01-08' AND creneau = 9),
    (SELECT id_adherant FROM Adherant WHERE email = 'hugo.petit@example.fr')
),
(
    (SELECT id_cours FROM Cours WHERE type_cours = 'Aquabike' AND date = DATE '2027-01-09' AND creneau = 10),
    (SELECT id_adherant FROM Adherant WHERE email = 'lucas.martin@example.fr')
);


-- ============================================================
-- 10) ARTICLE_LOCATION
-- Le prix correspond au tarif de prêt journalier (RG32/RG34).
-- La colonne etat décrit l'état / la disponibilité de l'article.
-- ============================================================

INSERT INTO Article_location (nom, prix, etat) VALUES
('Serviette de bain', 2.00, 'Disponible - bon etat'),
('Tapis de yoga',     3.00, 'Disponible - bon etat'),
('Lunettes de piscine',1.50, 'Disponible - bon etat');


-- ============================================================
-- 11) HISTORIQUE_LOCATION
-- Chaque prêt est rendu le jour même, conformément à la RG34.
-- ============================================================

INSERT INTO Historique_location (
    id_adherant, date_location, date_rendu
) VALUES
(
    (SELECT id_adherant FROM Adherant WHERE email = 'alice.durand@example.fr'),
    DATE '2027-01-04', DATE '2027-01-04'
),
(
    (SELECT id_adherant FROM Adherant WHERE email = 'lucas.martin@example.fr'),
    DATE '2027-01-06', DATE '2027-01-06'
),
(
    (SELECT id_adherant FROM Adherant WHERE email = 'emma.bernard@example.fr'),
    DATE '2027-01-07', DATE '2027-01-07'
);


-- ============================================================
-- 12) HISTORIQUE_ARTICLE_LOCATION
-- Association de chaque prêt à l'article correspondant.
-- ============================================================

INSERT INTO Historique_article_location (id_hist_locat, id_article_locat) VALUES
(
    (SELECT hl.id_hist_locat
     FROM Historique_location hl
     JOIN Adherant a ON a.id_adherant = hl.id_adherant
     WHERE a.email = 'alice.durand@example.fr'
       AND hl.date_location = DATE '2027-01-04'),
    (SELECT id_article_locat FROM Article_location WHERE nom = 'Serviette de bain')
),
(
    (SELECT hl.id_hist_locat
     FROM Historique_location hl
     JOIN Adherant a ON a.id_adherant = hl.id_adherant
     WHERE a.email = 'lucas.martin@example.fr'
       AND hl.date_location = DATE '2027-01-06'),
    (SELECT id_article_locat FROM Article_location WHERE nom = 'Lunettes de piscine')
),
(
    (SELECT hl.id_hist_locat
     FROM Historique_location hl
     JOIN Adherant a ON a.id_adherant = hl.id_adherant
     WHERE a.email = 'emma.bernard@example.fr'
       AND hl.date_location = DATE '2027-01-07'),
    (SELECT id_article_locat FROM Article_location WHERE nom = 'Tapis de yoga')
);

COMMIT;

-- Fin du jeu de données.
-- Les tables Facture, Facture_cours, Article_achat, Historique_achat,
-- Facture_achat, Historique_article_achat et Facture_location sont
-- volontairement laissées vides : elles ne font pas partie des tables
-- pour lesquelles des exemples ont été demandés.
