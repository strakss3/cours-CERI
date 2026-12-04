# Sujet : Partie programmation orientée objet (Java)

![Relative date](https://img.shields.io/date/1796673600?style=for-the-badge&label=Date%20rendu%20intermediaire)

![Relative date](https://img.shields.io/date/1797548399?style=for-the-badge&label=Date%20rendu%20final)

L'objectif de cette partie de l'AMS est de proposer un client interactif permettant la création et la gestion des tables définies dans le sujet du projet. Vous aurez donc à alimenter les fonctionnalités au fur et à mesure que vous progresserez dans la réalisation de votre projet. Le rendu pour le 17 décembre (un par binôme) est disponible dans la section suivante. 

**Votre projet AMS devra contenir est utiliser l'[interface IData](IData.java) et l'[enum fieldType](fieldType.java) et traiter les exceptions selon les besoins.**


## Avant-propos ...
- Récupérez dans un premier temps votre mot de passe (le login est semblable à vote uapv) dans l'email qui vous a été envoyé en début de semestre par la dosi (PostgreSQL et **non pas MySql**)

- Vous devez dans un premier temps télécharger le jar de postgresql et l'incorporer à votre projet Eclipse. Ensuite, connectez-vous à la base etd de pedago.univ-avignon.fr via le port 5432 avec votre identifiant et mot de passe. Pour ce faire, cliquez droit sur votre projet Properties -> BuildPath -> Librairies -> (Cliquez sur Modulepath) -> Add external Jar -> Ajoutez votre jar -> Order and Export -> Select All -> Apply and Exit. Vous ajouter l'archive puis selectionnez la librairie.
 

## Base de données ...
- Écrivez une classe Connexion permettant la connexion à proprement dit à la base etd et aux différentes actions nécessaires à la gestion de la base de données (connexion, fermeture, etc.). N'oubliez pas de modifier au préalable votre mot de passe postgresql dans le terminal et d'ajouter le driver (Class.forName("org.postgresql.Driver");).

- Ecrivez une classe par table implémentant l’[interface IData](IData.java) donnée dans la section Ressources avec les attributs définis dans le projet, le constructeur permettant de remplir l'ensemble des champs, une méthode toString, les getters et setters ainsi que les méthodes héritées de l’interface IData.


## Création de la table, insertion et consultation ...
- Écrivez la classe Gestion permettant la création d'une table ainsi que les méthodes de traitement (voir cas d'usages) des tables de votre projet. La classe Gestion doit permettre la création de table, l’insertion d’instance dans une table, la recherche de la structure d’une table, la suppression d’une table, etc :
    - **public HashMap<String, fieldType> structTable(String table, boolean display) throws SQLException** - Retourne la structure d’une table sous la forme <nom de la colonne, type>
    
    - **public void displayTable(String table) throws SQLException** - Affiche le contenu de n'importe quelle table à l’aide de la méthode getMetaData de la classe PreparedStatement.
    
    - **public void execute(String query) throws SQLException** - exécute une requête hors insert.
    
    - **public void insert(IData data, String table)** - Cette méthode permet l’insertion des valeurs des attributs d’une instance d’une classe (data par exemple) dans une table. Vous récupérerez dans un premier temps la structure de la table (structTable) puis celle de l’instance (data.getStruct()). Ensuite, vous vérifierez que l’instance et la table partage une même structure via la méthode data.check().


## Définitions des cas d'usage …
Parmi l'ensemble des cas d'usage demandés dans le cadre de votre projet, il vous ai demandé d'implémenter les fonctionnalités suivantes :
- Gestion des adhérents et coachs (Création et consultation d'une fiche adhérent ou d'un coach)
- Gestion des cours collectif (Réservation, consultation ou annulation d'un cours)
- Gestion de matériel (Prêt et retour)

via les commandes suivantes **depuis le terminal** :
- Commandes générales :
    - **DISPLAY_TABLE** permettant d'afficher le contenu d'une table
    - **STRUCT** permettant d'afficher la structure d'une table.

- Commandes de gestion :
    - **(CREATE/CHECK)_(CUSTOMER/COACH)** permettant la gestion d'un adhérent ou coach.
    - **(BOOK/CHECK/CANCEL)_SESSION** permettant la gestion d'un cours collectif
    - **(LOAN/RETURN)** permettant la gestion de matériel

## Rendus
### Dépôt du Projet Intermédiaire (code du projet à cette date-ci) - 7 décembre 2026 à 21h Devoir
>À rendre : lundi 7 décembre 2026, 21:00
>
>Avant le 7 décembre à 21h pour tous les groupes. Une archive par groupe, avec le nom des deux étudiants dans le titre de l'archive au format ZIP.

### Dépôt du Projet Final avec modélisation choisie - 17 décembre 2026 à 23h59 Devoir
> À rendre : jeudi 17 décembre 2026, 23:59
>
> Avant le 17 décembre 2026 à 21 pour tous les groupes. Une archive par groupe, avec le nom des deux étudiants dans le titre de l'archive au format ZIP. Dans l'archive ZIP, vous incorporerez la modélisation choisie.
>
> N'oubliez pas d'y ajouter également votre script de création de table (.sql), s'il a été modifié ou si vous ne l'aviez pas déposé dans le rendu "Modélisation".