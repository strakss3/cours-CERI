/*********************************************************************
* PROJET : TRANSMISSION DE L'ETAT D'UN BOUTON VERS NODE-RED
*
* Carte utilisée : ESP32
*
* OBJECTIF :
* - Détecter l'appui et le relâchement d'un bouton.
* - Utiliser une interruption matérielle pour détecter les changements.
* - Connecter l'ESP32 à un réseau Wi-Fi.
* - Envoyer l'état du bouton vers Node-RED à l'aide d'une requête
HTTP GET.
*
* PRINCIPE DE FONCTIONNEMENT :
*
* 1. Un bouton est connecté sur GPIO 26.
* 2. Une interruption détecte chaque changement d'état du bouton.
* 3. L'ESP32 mémorise le nouvel état du bouton.
* 4. La fonction loop() détecte qu'un changement a eu lieu.
* 5. Une requête HTTP GET est envoyée à Node-RED.
*
* Exemple d'URL envoyée :
* http://adresseIPduServeur:1880/bouton?etat=true
* http://adresseIPduServeur:1880/bouton?etat=false
*
*********************************************************************/
// ====================================================================
// 1. INCLUSION DES BIBLIOTHEQUES
// ====================================================================
// Bibliothèque Arduino : fonctions de base (pinMode, digitalRead, etc.)
#include <Arduino.h>
// Bibliothèque permettant de gérer la connexion Wi-Fi de l'ESP32
#include <WiFi.h>
// Bibliothèque permettant de réaliser des requêtes HTTP
#include <HTTPClient.h>
// ====================================================================
// 2. CONFIGURATION DU RESEAU WIFI
// ====================================================================
// Nom du réseau Wi-Fi auquel l'ESP32 doit se connecter
const char *ssid = "CentiWifi1000";
// Mot de passe du réseau Wi-Fi
const char *password = "Default01";
// ====================================================================
// 3. CONFIGURATION DU SERVEUR NODE-RED
// ====================================================================
// Adresse IP du PC hébergeant Node-RED
// Port 1880 : port utilisé par défaut par Node-RED
//
// L'URL correspond à un point d'entrée HTTP (endpoint).
// Le paramètre "etat" permettra de transmettre l'état du bouton.
//
// La valeur true ou false sera ajoutée à la fin de cette URL.
// serveur Node-Red utilisant le port 1880
const char *pc_server_url = "http://192.168.0.10:1880/";

// Autre possibilité : serveur Python utilisant le port 80
// const char *pc_server_url =
// "http://<IP_PC>:80/bouton?etat=";
// ====================================================================
// 4. CONFIGURATION DU BOUTON ET DES VARIABLES
// ====================================================================
// Broche GPIO utilisée pour connecter le bouton poussoir
const int BUTTON_PIN = 26;
// Variable mémorisant l'état logique du bouton
//
// volatile : indique au compilateur que cette variable peut être
// modifiée à tout moment par une interruption.
//
// true : bouton appuyé (niveau LOW)
// false : bouton relâché (niveau HIGH)
volatile bool buttonState = false;
// Variable signalant qu'un changement d'état du bouton a été détecté
//
// false : aucun nouvel événement à traiter
// true : un changement d'état doit être traité dans loop()
volatile bool stateChanged = false;
// ====================================================================
// 5. FONCTION D'INTERRUPTION
// ====================================================================
// Cette fonction est exécutée automatiquement lorsqu'un changement
// de niveau logique est détecté sur la broche GPIO 26.
//
// IRAM_ATTR : demande au compilateur de placer cette fonction
// dans la mémoire IRAM de l'ESP32, adaptée à l'exécution des ISR.
//
// CHANGE : l'interruption est déclenchée sur les deux transitions :
// HIGH vers LOW et LOW vers HIGH.
//
// IMPORTANT : une fonction d'interruption doit être courte.
// On évite notamment d'y effectuer des communications Wi-Fi,
// des opérations HTTP ou des affichages sur le port série.
void IRAM_ATTR handleButtonInterrupt() {
  // On signale à la fonction loop() qu'un changement a eu lieu
  stateChanged = !stateChanged;
}
// ====================================================================
// 6. FONCTION SETUP : INITIALISATION DU SYSTEME
// ====================================================================
void setup() {
// ---------------------------------------------------------------
// 6.1 Initialisation de la liaison série
// ---------------------------------------------------------------
// Configuration du port série à 115200 bauds
// Permet d'afficher des informations de fonctionnement
// dans le moniteur série de l'IDE Arduino.
Serial.begin(115200);
// ---------------------------------------------------------------
// 6.2 Configuration de la broche du bouton
// ---------------------------------------------------------------
// INPUT_PULLUP :
// configure la broche en entrée avec une résistance interne
// de rappel au niveau haut (pull-up).
//
// Bouton relâché : GPIO = HIGH
// Bouton appuyé : GPIO = LOW
//
// Le bouton doit être câblé entre GPIO 26 et GND.
pinMode(BUTTON_PIN, INPUT_PULLUP);
// ---------------------------------------------------------------
// 6.3 Activation de l'interruption matérielle
// ---------------------------------------------------------------
// attachInterrupt() associe une fonction à une interruption.
//
// digitalPinToInterrupt(BUTTON_PIN) :
// transforme le numéro de GPIO en identifiant d'interruption.
//
// handleButtonInterrupt :
// fonction appelée automatiquement lors de l'interruption.
//
// CHANGE :
// déclenchement sur chaque changement d'état logique.
attachInterrupt(
  BUTTON_PIN,
  handleButtonInterrupt,
  CHANGE
);
// ---------------------------------------------------------------
// 6.4 Connexion au réseau Wi-Fi
// ---------------------------------------------------------------
// Configuration de l'ESP32 en mode station (client Wi-Fi).
// L'ESP32 va se connecter à un point d'accès existant.
WiFi.mode(WIFI_STA);
// Démarrage de la connexion Wi-Fi avec les identifiants définis
// précédemment.
WiFi.begin(ssid, password);
// Attente de la connexion au réseau Wi-Fi
//
// WiFi.status() retourne l'état de la connexion.
// WL_CONNECTED signifie que la connexion est établie.
while (WiFi.status() != WL_CONNECTED) {
  // Attente de 500 ms avant de vérifier à nouveau
  delay(500);
  // Affichage d'un point pour visualiser la progression
  Serial.print(".");
}
// ---------------------------------------------------------------
// 6.5 Affichage des informations réseau
// ---------------------------------------------------------------
Serial.println();
Serial.println("\nWiFi connecte !");
// Affichage de l'adresse IP attribuée à l'ESP32
Serial.print("Adresse IP : ");
Serial.println(WiFi.localIP());
}
// ====================================================================
// 7. FONCTION LOOP : TRAITEMENT DES EVENEMENTS
// ====================================================================
void loop() {
// ---------------------------------------------------------------
// 7.1 Vérification de la présence d'un nouvel événement
// ---------------------------------------------------------------
// On vérifie si une interruption a signalé un changement d'état.
//
// Si stateChanged vaut false :
// aucune nouvelle information à transmettre.
//
// Si stateChanged vaut true :
// un changement d'état du bouton doit être traité.
// Lecture du niveau logique présent sur la broche du bouton
int valeurBouton = digitalRead(BUTTON_PIN);
if (stateChanged) {
  // On remet le drapeau à false pour attendre un prochain événement.
  stateChanged = false;
  // -----------------------------------------------------------
  // 7.2 Conversion de l'état logique en texte
  // -----------------------------------------------------------
  // Création d'une chaîne de caractères destinée à la requête HTTP.
  String etatTexte = "";
  if (valeurBouton) {
  // Si le bouton est appuyé, on prépare le texte "true"
    etatTexte = "true";
  }
  else {
    // Si le bouton est relâché, on prépare le texte "false"
    etatTexte = "false";
  }
// -----------------------------------------------------------
// 7.3 Construction de l'URL HTTP complète
// -----------------------------------------------------------
// On assemble :
//
// Adresse de base :
// http://<IP_PC>:1880/bouton?etat=
//
// Valeur de l'état :
// true ou false
//
// Exemple d'URL finale :
// http://<IP_PC>:1880/bouton?etat=true
String url = String(pc_server_url) + "bouton?etat=" + etatTexte;
// -----------------------------------------------------------
// 7.4 Vérification de la connexion Wi-Fi
// -----------------------------------------------------------
// Avant d'envoyer la requête HTTP, on vérifie que l'ESP32
// est toujours connecté au réseau Wi-Fi.
if (WiFi.status() == WL_CONNECTED) {
// -------------------------------------------------------
// 7.5 Création des objets de communication HTTP
// -------------------------------------------------------
// WiFiClient :
// gère la connexion réseau TCP/IP.
WiFiClient client;
// HTTPClient :
// permet de construire et d'envoyer des requêtes HTTP.
HTTPClient http;
// -------------------------------------------------------
// 7.6 Initialisation de la communication HTTP
// -------------------------------------------------------
// On associe le client réseau à l'URL du serveur.
//
// La bibliothèque HTTPClient va gérer la communication
// HTTP avec le serveur Node-RED.
http.begin(client, url);
// -------------------------------------------------------
// 7.7 Envoi de la requête HTTP GET
// -------------------------------------------------------
// GET() envoie une requête HTTP de type GET au serveur.
//
// Node-RED reçoit l'URL et peut récupérer le paramètre :
// etat=true ou etat=false.
//
// La fonction retourne un code de réponse HTTP.
int httpResponseCode = http.GET();
// -------------------------------------------------------
// 7.8 Analyse du résultat de la requête
// -------------------------------------------------------
// Un code positif indique qu'une réponse HTTP a été reçue.
// Les codes 200, 404, 500, etc. sont des codes HTTP.
//
// Un code négatif indique généralement une erreur
// de communication.
if (httpResponseCode > 0) {
  // Affichage de la confirmation de réception HTTP
  Serial.println("Evenement envoye a Node-RED : " + etatTexte);
}
else {
    // Affichage d'un message en cas d'erreur
  Serial.println("Erreur d'envoi");
}
// -------------------------------------------------------
// 7.9 Fermeture de la communication HTTP
// -------------------------------------------------------
// Libération des ressources utilisées par HTTPClient.
// Cette instruction est importante pour éviter de conserver
// inutilement des connexions et des ressources mémoire.
http.end();
}
}
}