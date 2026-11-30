#include <Arduino.h>
#include <WiFi.h>
#include <WebServer.h>
// ==================================================
// 1. CONFIGURATION DU RESEAU WIFI
// ==================================================
// Nom du réseau Wi-Fi auquel l'ESP32 doit se connecter
// Compléter avec le SSID du point d'accès Wi-Fi.
const char *ssid = "CentiWifi10"
// Mot de passe permettant de se connecter au réseau Wi-Fi
const char *password = "Default01"
// Création d'un objet serveur HTTP utilisant le port 80
// Le port 80 est le port standard du protocole HTTP.
WebServer server(80);
// ==================================================
// 2. CONFIGURATION DES LED
// ==================================================
// Tableau contenant les numéros des GPIO utilisés
// pour commander les trois LED par modulation PWM.
// Les GPIO utilisés sont : 2, 14 et 27.
const int leds[] = {2,14,27};
// Calcul automatique du nombre de LED à commander
// sizeof(leds) : taille totale du tableau en octets
// sizeof(leds[0]) : taille d'un élément du tableau
const int nbLeds = sizeof(leds) / sizeof(leds[0]);
// ==================================================
// 3. FONCTION DE TRAITEMENT DES REQUETES HTTP
// ==================================================
// Cette fonction est exécutée lorsqu'un client appelle
// la route HTTP "/led".
// Elle permet de modifier la luminosité d'une LED.
void handleLed() {
// ----------------------------------------------
// 3.1 RECUPERATION DES PARAMETRES HTTP
// ----------------------------------------------
// Récupérer le numéro du GPIO transmis dans l'URL
// Exemple : ?gpio=14
// La méthode toInt() convertit une chaîne en entier.
int gpio = server.arg("gpio").toInt();
// Récupérer la valeur PWM transmise dans l'URL
// Exemple : &valeur=512
int valeur = server.arg("valeur").toInt();
// ----------------------------------------------
// 3.2 VERIFICATION DU GPIO AUTORISE
// ----------------------------------------------
// Variable booléenne indiquant si le GPIO demandé
// appartient à la liste des GPIO autorisés.
// false : GPIO non autorisé
// true : GPIO autorisé
bool autorise = false;
// Parcours de tous les éléments du tableau leds
for (int i = 0; i < nbLeds; i++) {
// Comparer le GPIO demandé avec chaque GPIO autorisé
if (leds[i] == gpio) {
// Le GPIO demandé a été trouvé dans le tableau
autorise = true;
// Arrêter immédiatement la boucle
break;
}
}
// Si le GPIO demandé n'est pas autorisé,
// envoyer une réponse HTTP avec le code d'erreur 400.
if (!autorise) {
server.send(400, "text/plain", "GPIO non autorise");
// Arrêter l'exécution de la fonction
return;
}
// ----------------------------------------------
// 3.3 VERIFICATION DE LA VALEUR PWM
// ----------------------------------------------
// Vérifier :
// - que le paramètre "valeur" existe dans la requête ;
// - que la valeur est comprise entre 0 et 1023.
//
// 0 : LED éteinte
// 1023 : luminosité maximale
if (!server.hasArg("valeur") || valeur < 0 || valeur > 1023) {
// Envoyer une réponse HTTP indiquant une erreur
server.send(400, "text/plain",
"Valeur incorrecte : utiliser une valeur de 0 a 1023");
return;
}
// ----------------------------------------------
// 3.4 APPLICATION DE LA COMMANDE PWM
// ----------------------------------------------
// Utiliser la fonction Arduino permettant de générer
// un signal PWM sur le GPIO sélectionné.
//
// Deux paramètres sont nécessaires :
// - le numéro du GPIO ;
// - la valeur de la commande PWM.
analogWrite(gpio, valeur);
// ----------------------------------------------
// 3.5 ENVOI DE LA REPONSE HTTP
// ----------------------------------------------
// Envoyer une réponse au client Web :
// - code HTTP 200 : requête traitée avec succès ;
// - type de contenu : texte brut ;
// - message : numéro du GPIO et valeur PWM appliquée.
server.send(200, "text/plain",
"LED GPIO " + String(gpio) +
" - Valeur PWM : " + String(valeur));
// Afficher également les informations dans
// le moniteur série de l'IDE Arduino.
Serial.println("LED GPIO " + String(gpio) +
" - PWM : " + String(valeur));
}
// ==================================================
// 4. FONCTION DE GESTION DE LA PAGE D'ACCUEIL
// ==================================================
// Cette fonction est exécutée lorsqu'un client
// accède à la racine du serveur :
// http://adresse_IP_ESP32/
void handleRoot() {
// Envoyer une réponse HTTP :
// - code 200 : requête réussie ;
// - text/plain : contenu de type texte ;
// - message : présentation du serveur.
server.send(200, "text/plain",
"Serveur HTTP ESP32 - Commande PWM des LED");
}
// ==================================================
// 5. INITIALISATION DU SYSTEME : SETUP
// ==================================================
void setup() {
// ----------------------------------------------
// 5.1 INITIALISATION DE LA LIAISON SERIE
// ----------------------------------------------
// Initialiser la liaison série à la vitesse
// de 115200 bauds pour afficher les informations
// dans le moniteur série.
Serial.begin(115200);
// ----------------------------------------------
// 5.2 CONFIGURATION DES GPIO
// ----------------------------------------------
// Parcourir le tableau pour configurer
// individuellement chaque sortie utilisée.
for (int i = 0; i < nbLeds; i++) {
// Configurer le GPIO courant en sortie.
// La fonction pinMode() permet de définir
// le mode de fonctionnement d'une broche.
pinMode(leds[i], INPUT);
// Initialiser la commande PWM à zéro
// afin que toutes les LED soient éteintes
// au démarrage du système.
analogWrite(leds[i], 0);
}
// ----------------------------------------------
// 5.3 CONNEXION AU RESEAU WIFI
// ----------------------------------------------
// Configurer le Wi-Fi en mode station (STA).
// Dans ce mode, l'ESP32 se connecte à un
// point d'accès Wi-Fi existant.
WiFi.mode(
// Lancer la connexion en utilisant
// le nom du réseau et son mot de passe.
WiFi.begin(
// Afficher un message pendant la connexion
Serial.print("Connexion WiFi");
// Attendre que la connexion Wi-Fi soit établie.
// WL_CONNECTED indique que l'ESP32 est connecté.
while (WiFi.status() != WL_CONNECTED) {
delay(500);
Serial.print(".");
}
Serial.println();
Serial.println("WiFi connecte");
// ----------------------------------------------
// 5.4 AFFICHAGE DE L'ADRESSE IP
// ----------------------------------------------
// Une fois connecté, récupérer l'adresse IP
// attribuée automatiquement à l'ESP32
// par le serveur DHCP du réseau Wi-Fi.
Serial.print("Adresse IP : ");
Serial.println();
// ----------------------------------------------
// 5.5 DECLARATION DES ROUTES HTTP
// ----------------------------------------------
// Déclarer la route "/" :
// Lorsqu'un client effectue une requête GET
// sur cette adresse, exécuter handleRoot().
server.on("/", HTTP_GET, handleRoot);
// Déclarer la route "/led" :
// Lorsqu'un client effectue une requête GET
// sur cette adresse, exécuter handleLed().
//
// Exemple :
// http://192.168.1.50/led?gpio=14&valeur=512
server.on("/led", HTTP_GET, handleLed);
// ----------------------------------------------
// 5.6 DEMARRAGE DU SERVEUR HTTP
// ----------------------------------------------
// Démarrer le serveur HTTP pour qu'il puisse
// recevoir les requêtes des clients du réseau.
__________________
Serial.println("Serveur HTTP demarre");
}
// ==================================================
// 6. BOUCLE PRINCIPALE : LOOP
// ==================================================
void loop() {
// Vérifier en permanence si un client envoie
// une requête HTTP au serveur.
//
// Si une requête est reçue, le serveur exécute
// automatiquement la fonction associée à la route.
server.handleClient();
// Petite temporisation de 2 millisecondes
delay(2);
}