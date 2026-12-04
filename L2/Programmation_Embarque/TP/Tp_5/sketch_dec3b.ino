/*********************************************************************
* PROJET : ACQUISITION ANALOGIQUE ET TRANSMISSION VERS NODE-RED
*
* Carte utilisée : ESP32
*
* OBJECTIFS :
* - Réaliser une acquisition analogique sur une entrée de l'ESP32.
* - Utiliser un Timer matériel pour déclencher une acquisition
* toutes les 100 ms.
* - Connecter l'ESP32 à un réseau Wi-Fi.
* - Transmettre les mesures vers Node-RED avec HTTP GET.
*
* PRINCIPE DE FONCTIONNEMENT :
*
* 1. L'ESP32 se connecte au réseau Wi-Fi.
* 2. Un Timer matériel est configuré pour générer une interruption
* toutes les 100 ms.
* 3. À chaque interruption, la fonction onTimer() positionne
* un drapeau (timerFlag).
* 4. La fonction loop() détecte ce drapeau.
* 5. L'ESP32 effectue une conversion analogique-numérique.
* 6. La valeur mesurée est transmise à Node-RED par HTTP GET.
*
* PERIODE D'ACQUISITION : 100 ms
* FREQUENCE D'ACQUISITION : 10 Hz
*
*********************************************************************/
// ====================================================================
// 1. INCLUSION DES BIBLIOTHEQUES
// ====================================================================
// Bibliothèque Arduino : fonctions de base
#include <Arduino.h>
// Bibliothèque de gestion du Wi-Fi de l'ESP32
#include <WiFi.h>
// Bibliothèque permettant d'effectuer des requêtes HTTP
#include <HTTPClient.h>
// ====================================================================
// 2. CONFIGURATION DU RESEAU WIFI
// ====================================================================
// Nom du réseau Wi-Fi auquel l'ESP32 doit se connecter
const char *ssid = "CentiWifi1000";
// Mot de passe du réseau Wi-Fi
const char *password = "Default01";
// Adresse IP du PC hébergeant le serveur de réception
//
// Port 1880 : port utilisé par défaut par Node-RED
//
// Le paramètre A3 permettra de transmettre la valeur analogique.
//
// Exemple d'URL finale :
// http://<IP_PC>::1880/analogique?A3=1250
const char *serveur = "http://192.168.0.10:1880/";
// Autre possibilité : serveur Python sur le port 80
// const char *serveur =
// "http://192.168.1.55:80/analogique?A3=";
// ====================================================================
// 3. CONFIGURATION DE L'ENTREE ANALOGIQUE
// ====================================================================
// GPIO 34 : entrée analogique de l'ESP32
//
// Cette broche est une entrée uniquement (pas de sortie numérique).
// Elle permet de mesurer une tension analogique.
//
// La fonction analogRead() réalise la conversion analogique-numérique.
//
// Avec une résolution de 12 bits :
// 2^12 = 4096 valeurs possibles
//
// Valeurs numériques obtenues :
// 0 à 4095
const int ANALOG_PIN = 34;
// ====================================================================
// 4. CONFIGURATION DU TIMER MATERIEL
// ====================================================================
// Déclaration d'un pointeur vers le Timer matériel.
//
// hw_timer_t est un type défini par la bibliothèque ESP32.
// Il permet de manipuler un Timer matériel.
//
// NULL signifie que le Timer n'est pas encore initialisé.
hw_timer_t *timer = NULL;
// Variable signalant qu'une interruption du Timer a eu lieu.
//
// volatile : indique au compilateur que cette variable peut être
// modifiée à tout moment par une interruption.
//
// false : aucune interruption à traiter
// true : une interruption a eu lieu
volatile bool timerFlag = false;
// ====================================================================
// 5. ROUTINE D'INTERRUPTION DU TIMER
// ====================================================================
// Cette fonction est exécutée automatiquement à chaque déclenchement
// de l'alarme du Timer matériel.
//
// IRAM_ATTR : demande le placement de cette fonction en mémoire IRAM
// de l'ESP32 afin de permettre son exécution depuis une interruption.
//
// IMPORTANT : une fonction d'interruption doit être courte.
//
// On évite d'y effectuer :
// - des affichages sur le port série ;
// - des lectures analogiques ;
// - des communications Wi-Fi ;
// - des requêtes HTTP.
//
// Ici, la fonction se contente de positionner un drapeau.
void IRAM_ATTR onTimer() {
  // Signale à la fonction loop() qu'une période est écoulée.
  //
  // La fonction loop() réalisera ensuite l'acquisition analogique
  // et la transmission réseau.
  timerFlag = true;
}
// ====================================================================
// 6. FONCTION SETUP : INITIALISATION DU SYSTEME
// ====================================================================
void setup() {
// ---------------------------------------------------------------
// 6.1 Initialisation de la liaison série
// ---------------------------------------------------------------
// Configuration de la liaison série à 115200 bauds.
// Permet de visualiser les informations dans le moniteur série.
Serial.begin(115200);
// ---------------------------------------------------------------
// 6.2 Configuration de l'entrée analogique
// ---------------------------------------------------------------
// Configuration du GPIO 34 en entrée.
//
// Cette broche recevra la tension analogique à mesurer.
pinMode(ANALOG_PIN, INPUT);
// ---------------------------------------------------------------
// 6.3 Connexion au réseau Wi-Fi
// ---------------------------------------------------------------
// Démarrage de la connexion Wi-Fi.
// L'ESP32 fonctionne ici en mode station (client Wi-Fi).
WiFi.begin(ssid, password);
// Attente de la connexion au réseau Wi-Fi.
//
// WL_CONNECTED indique que la connexion est établie.
while (WiFi.status() != WL_CONNECTED) {
  // Attente de 500 ms avant une nouvelle vérification
  delay(500);
  // Affichage d'un point pour visualiser la progression
  Serial.print(".");
}
// Affichage des informations de connexion
Serial.println("\nWiFi connecte !");
// Affichage de l'adresse IP attribuée à l'ESP32
Serial.print("Adresse IP ESP32 : ");
Serial.println(WiFi.localIP());
// ---------------------------------------------------------------
// 6.4 Configuration du Timer matériel
// ---------------------------------------------------------------
// INITIALISATION DU TIMER
//
// timerBegin(1000000) configure le compteur du Timer
// pour fonctionner à une fréquence de 1 MHz.
//
// 1 MHz = 1 000 000 tops par seconde.
//
// Durée d'un top :
//
// T = 1 / 1 000 000
//
// T = 1 microseconde.
//
// Le compteur du Timer progresse donc d'une unité
// toutes les microsecondes.
timer = timerBegin(1000000);
// ---------------------------------------------------------------
// ASSOCIATION DE LA FONCTION D'INTERRUPTION
// ---------------------------------------------------------------
// On associe la fonction onTimer() au Timer matériel.
//
// Lorsque l'alarme du Timer se déclenche,
// la fonction onTimer() est automatiquement exécutée.
timerAttachInterrupt(
  timer,
  onTimer
);
// ---------------------------------------------------------------
// CONFIGURATION DE L'ALARME PERIODIQUE
// ---------------------------------------------------------------
// timerAlarm(timer, 100000, true, 0)
//
// Paramètre 1 : timer
// Timer matériel utilisé.
//
// Paramètre 2 : 100000
// Valeur de déclenchement de l'alarme.
//
// Paramètre 3 : true
// Réarmement automatique de l'alarme.
//
// Paramètre 4 : 0
// Nombre de répétitions : 0 signifie illimité.
//
// CALCUL DE LA PERIODE :
//
// 100000 tops x 1 microseconde = 100000 μs
//
// 100000 μs = 100 ms = 0,1 seconde
//
// Le Timer déclenche donc une interruption toutes les 100 ms.
timerAlarm(timer, 10000, true, 0);
// ---------------------------------------------------------------
// AFFICHAGE DES INFORMATIONS DE CONFIGURATION
// ---------------------------------------------------------------
Serial.println("Timer demarre !");
Serial.println("Periode : 100 ms");
Serial.println("Frequence : 10 Hz");
}
// ====================================================================
// 7. FONCTION LOOP : ACQUISITION ET TRANSMISSION DES MESURES
// ====================================================================
void loop() {
// ---------------------------------------------------------------
// 7.1 Vérification du déclenchement du Timer
// ---------------------------------------------------------------
// On vérifie si le Timer a déclenché une interruption.
//
// timerFlag = false :
// aucune nouvelle acquisition à réaliser.
//
// timerFlag = true :
// une nouvelle période de 100 ms est écoulée.
if (timerFlag == true) {
// Remise à zéro du drapeau.
//
// On pourra ainsi détecter le prochain déclenchement
// du Timer matériel.
timerFlag = false;
// -----------------------------------------------------------
// 7.2 Acquisition de la valeur analogique
// -----------------------------------------------------------
// analogRead() réalise une conversion analogique-numérique.
//
// La tension présente sur GPIO 34 est convertie en une
// valeur numérique comprise entre 0 et 4095.
//
// Cette valeur est stockée dans la variable valeur.
int valeur = analogRead(ANALOG_PIN);
// Affichage de la mesure dans le moniteur série
Serial.print("Valeur analogique : ");
Serial.println(valeur);
// -----------------------------------------------------------
// 7.3 Vérification de la connexion Wi-Fi
// -----------------------------------------------------------
// Avant de transmettre la mesure, on vérifie que l'ESP32
// est toujours connecté au réseau Wi-Fi.
if (WiFi.status() == WL_CONNECTED) {
// -------------------------------------------------------
// 7.4 Création des objets de communication HTTP
// -------------------------------------------------------
// WiFiClient :
// gère la connexion réseau TCP/IP.
WiFiClient client;
// HTTPClient :
// permet de construire et d'envoyer une requête HTTP.
HTTPClient http;
// -------------------------------------------------------
// 7.5 Construction de l'URL de transmission
// -------------------------------------------------------
// On assemble l'adresse du serveur avec la valeur mesurée.
//
// Adresse de base :
// http://192.168.1.55:1880/analogique?A3=
//
// Valeur mesurée :
// 1250
//
// URL finale :
// http://192.168.1.55:1880/analogique?A3=1250
String url = String(serveur) + "analogique?A3=" + valeur;
// -------------------------------------------------------
// 7.6 Initialisation de la communication HTTP
// -------------------------------------------------------
// On prépare la communication HTTP avec le serveur
// en utilisant l'URL construite précédemment.
http.begin(client, url);
// -------------------------------------------------------
// 7.7 Envoi de la requête HTTP GET
// -------------------------------------------------------
// GET() transmet la mesure au serveur.
//
// Le serveur Node-RED reçoit le paramètre :
//
// A3 = valeur mesurée
//
// La fonction retourne un code de réponse HTTP.
int codeHTTP = http.GET();
// -------------------------------------------------------
// 7.8 Affichage du résultat de la transmission
// -------------------------------------------------------
// Affichage du code retourné par le serveur.
//
// Code positif : une réponse HTTP a été reçue.
// Code négatif : erreur de communication.
Serial.print("Code HTTP : ");
Serial.println(codeHTTP);
// -------------------------------------------------------
// 7.9 Fermeture de la communication HTTP
// -------------------------------------------------------
// Libération des ressources utilisées par HTTPClient.
//
// Cette instruction est importante pour éviter
// de conserver inutilement les connexions réseau.
http.end();
}
}
}