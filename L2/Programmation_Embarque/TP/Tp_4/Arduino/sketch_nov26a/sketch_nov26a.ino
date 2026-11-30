/*********************************************************************
  # Activité – Commande d'une LED par serveur Web ESP32
  ## 1. Objectif
  L'objectif de cette activité est de développer un serveur Web embarqué sur
  une carte ESP32.
  La carte se connecte à un réseau Wi-Fi et met à disposition plusieurs URL
  permettant de commander une LED connectée sur la broche GPIO 14.
  Les commandes sont accessibles depuis un navigateur Web ou depuis une
  application externe comme Node-RED.
  ## 2. Programme à compléter
  **Consigne :** compléter les espaces laissés vides à l'aide de l'annexe
  documentaire.
  Les identifiants Wi-Fi (SSID et mot de passe) sont fournis par l'enseignant.
**************************************************************/
#include <Arduino.h>
#include <WiFi.h>
#include <NetworkClient.h>
#include <WebServer.h>
#include <ESPmDNS.h>
// ==========================================
// CONFIGURATION WIFI
// ==========================================

// Nom du réseau Wi-Fi et mot de passe
const char *ssid = "CentiWifi10";
const char *password = "Default01";

// Création du serveur Web sur le port HTTP standard
WebServer server(80);

// ==========================================
// LED GPIO 14
// ==========================================

// Numéro de la broche GPIO utilisée pour commander la LED
const int led = 14;
String ledState = "OFF";

// ==========================================
// PAGE D'ACCUEIL
// ==========================================

// Cette fonction est appelée lorsqu'un client
// accède à la racine du serveur : http://IP_ESP32/
void handleRoot() {
  String message = "ESP32 Web Server\n";
  message += "LED GPIO 14 : ";
  message += ledState;

  // Envoi de la réponse HTTP au client
  server.send(200, "text/plain", message);
}

// ==========================================
// COMMANDE LED ON
// URL : http://IP_ESP32/14/on
// ==========================================

// Cette fonction allume la LED
void handleLedOn() {
  digitalWrite(led, HIGH);
  ledState = "ON";
  Serial.println("LED GPIO 14 : ON");
  server.send(200, "text/plain", "Led allumé :3");
}

// ==========================================
// COMMANDE LED OFF
// URL : http://IP_ESP32/14/off
// ==========================================

// Cette fonction éteint la LED
void handleLedOff() {
  digitalWrite(led, LOW);
  ledState = "OFF";
  Serial.println("Led GPIO 14");
  server.send(200, "text/plain", "LED GPIO 14 OFF ^^'");
}

// ==========================================
// PAGE NON TROUVEE
// ==========================================

// Cette fonction est appelée lorsqu'une URL
// demandée par le client n'existe pas.
void handleNotFound() {
  String message = "File Not Found\n\n";
  message += "URI: ";
  message += server.uri();
  message += "\nMethod: ";
  message += (server.method() == HTTP_GET) ? "GET" : "POST";
  message += "\nArguments: ";
  message += server.args();
  message += "\n";
  // Récupération des arguments éventuellement transmis
  for (int i = 0; i < server.args(); i++) {
    message += " ";
    message += server.argName(i);
    message += ": ";
    message += server.arg(i);
    message += "\n";
  }
  // Envoi d'une réponse HTTP avec le code 404
  server.send(404, "text/plain", message);
}

// ==========================================
// SETUP

// ==========================================

void setup() {
  // Configuration de la LED en sortie
  pinMode(led, OUTPUT);

  // Initialisation de la LED à l'état éteint
  digitalWrite(led, LOW);
  // Configuration de la liaison série à 115200 bauds
  Serial.begin(115200);
  // Configuration du Wi-Fi en mode station
  WiFi.mode(WIFI_STA);
  // Connexion au réseau Wi-Fi
  WiFi.begin(ssid, password);
  Serial.println("");
  Serial.print("Connexion au reseau WiFi ");
  
  // Attente de la connexion au réseau
  while (WiFi.status() != WL_CONNECTED) {
    delay(500);
    Serial.print(".");
  }

  Serial.println("");
  Serial.print("Connecte au reseau : ");
  Serial.println(WiFi.SSID());
  Serial.print("Adresse IP : ");
  Serial.println(WiFi.localIP());

  // Configuration du service mDNS
  // L'ESP32 sera également accessible avec le nom esp32.local
  if (MDNS.begin("esp32")) {
    Serial.println("MDNS responder started");
  }

  // ========================================
  // ROUTES HTTP
  // ========================================

  // Page d'accueil
  server.on("/", handleRoot);
  // Route de test
  server.on("/inline", []() {
    server.send(200, "text/plain",
    "this works as well");
  });
  // Routes de commande de la LED
  server.on("/14/on", handleLedOn);
  server.on("/14/off", handleLedOff);
  // Gestion des URL inconnues
  server.onNotFound(handleNotFound);
  // Démarrage du serveur HTTP
  server.begin();
  Serial.println("HTTP server started");
}

// ==========================================
// LOOP
// ==========================================
void loop() {
  // Traitement des requêtes HTTP reçues par le serveur
  server.handleClient();
  delay(2);
}
/****************************************************
## 3. Travail demandé
1. Compléter toutes les instructions manquantes à l'aide de l'annexe.
2. Téléverser le programme dans l'ESP32.
3. Ouvrir le moniteur série et relever l'adresse IP de la carte.
4. Tester les URL suivantes depuis un navigateur Web :
| URL | Fonction |
|---|---|
| `http://IP_ESP32/` | Afficher la page d'accueil |
| `http://IP_ESP32/14/on` | Allumer la LED |
| `http://IP_ESP32/14/off` | Éteindre la LED |
| `http://IP_ESP32/inline` | Tester une route supplémentaire |
| `http://IP_ESP32/test` | Tester la gestion d'une URL inconnue |
5. Vérifier que l'état de la LED correspond à la commande envoyée.
***********************************************/