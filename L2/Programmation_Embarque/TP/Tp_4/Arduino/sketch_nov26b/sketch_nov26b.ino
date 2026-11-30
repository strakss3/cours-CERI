#include <Arduino.h>
#include <WiFi.h>
#include <WebServer.h>
// ==========================================
// CONFIGURATION WIFI
// ==========================================

// Nom du réseau WiFi auquel l'ESP32 doit se connecter
// Déclarer une chaîne de caractères constante contenant le SSID
const char *ssid = "CentiWifi10";
// Mot de passe du réseau WiFi
const char *password = "Default01";
// Créer un objet serveur HTTP écoutant sur le port 80
WebServer server(80);
// ==========================================
// CONFIGURATION DES LED
// ==========================================
// Déclarer un tableau contenant les numéros des GPIO
// utilisés pour commander les LED
// Exemple : GPIO 2, GPIO 14 et GPIO 27
const int leds[] = {27, 14, 2};
// Calculer automatiquement le nombre de LED
// présentes dans le tableau
const int nbLeds = sizeof(leds) / sizeof(leds[0]);
// ==========================================
// COMMANDE DES LED
// ==========================================
void handleLed() {
  // Récupérer les paramètres transmis dans l'URL HTTP
  // Le paramètre "gpio" indique le numéro du GPIO
  // Le paramètre "cmd" indique la commande à exécuter
  int gpio = server.arg("gpio").toInt();
  String commande = server.arg("cmd");
  // Vérification du GPIO autorisé
  // On considère par défaut que le GPIO n'est pas autorisé
  bool autorise = false;
  // Parcourir le tableau des GPIO autorisés
  // Comparer chaque élément du tableau avec le GPIO reçu
  for (int i = 0; i < nbLeds; i++) {
    if (leds[i] == gpio) {
      autorise = true;
      break;
    }
  }
  // Si le GPIO demandé ne figure pas dans le tableau,
  // envoyer une réponse HTTP 400 (requête incorrecte)
  if (!autorise) {
    server.send(400, "text/plain", "GPIO non autorise");
    return;
  }
  // ==========================================
  // EXECUTION DE LA COMMANDE
  // ==========================================
  // Tester si la commande reçue est égale à "on"
  // Si c'est le cas, configurer la sortie du GPIO à l'état HAUT
  if (commande == "on") {
    digitalWrite(gpio, HIGH);
  }
  // Tester si la commande reçue est égale à "off"
  // Si c'est le cas, configurer la sortie du GPIO à l'état BAS
  else if (commande == "off") {
    digitalWrite(gpio, LOW);
  }
  // Si la commande n'est ni "on" ni "off",
  // envoyer une réponse HTTP 400 et quitter la fonction
  else {
    server.send(400, "text/plain",
    "Commande inconnue : utiliser on ou off");
    return;
  }
  // ==========================================
  // REPONSE HTTP
  // ==========================================
  // Construire une chaîne de caractères contenant :
  // - le numéro du GPIO concerné ;
  // - la commande exécutée.
  String blabla = String(gpio);
  // Convertir le numéro entier gpio en chaîne de caractères
  // pour pouvoir le concaténer avec les autres textes.
  server.send(200, "text/plain", "LED GPIO " + blabla + " " + commande);
  // Afficher également le résultat dans le moniteur série
  Serial.println("LED GPIO " + blabla + " " + commande);
}

// ==========================================
// PAGE D'ACCUEIL
// ==========================================
void handleRoot() {
  // Lorsqu'un client accède à la racine du serveur "/",
  // lui transmettre une réponse HTTP 200 contenant un texte
  server.send(200, "text/plain","Serveur HTTP ESP32 - Commande des LED");
}

// ==========================================
// SETUP
// ==========================================
void setup() {
  Serial.begin(115200);
  // ==========================================
  // CONFIGURATION DES GPIO
  // ==========================================
  // Parcourir tous les GPIO présents dans le tableau leds[]
  for (int i = 0; i < nbLeds; i++) {
    // Configurer chaque GPIO comme une sortie numérique
    pinMode(leds[i], OUTPUT);
    // Initialiser chaque sortie à l'état BAS
    digitalWrite(leds[i], LOW);
  }
  // ==========================================
  // CONNEXION WIFI
  // ==========================================
  // Configurer l'ESP32 en mode station (client WiFi)
  WiFi.mode(WIFI_STA);
  // Demander à l'ESP32 de se connecter au réseau WiFi
  // en utilisant le SSID et le mot de passe déclarés plus haut
  WiFi.begin(ssid, password);
  Serial.print("Connexion WiFi");
  // Attendre que la connexion au réseau soit établie
  // WL_CONNECTED correspond à l'état connecté
  while (WiFi.status() != WL_CONNECTED) {
    delay(500);
    Serial.print(".");
  }
  // Afficher les informations de connexion
  Serial.println();
  Serial.println("WiFi connecte");
  // Afficher l'adresse IP attribuée à l'ESP32
  // Cette adresse sera utilisée par le navigateur ou Node-RED
  Serial.print("Adresse IP : ");
  Serial.println(WiFi.localIP());
  // ==========================================
  // DECLARATION DES ROUTES HTTP
  // ==========================================
  // Associer la route "/" à la fonction handleRoot()
  // Cette fonction sera appelée lors d'une requête GET sur "/"
  server.on("/", HTTP_GET, handleRoot);
  // Associer la route "/led" à la fonction handleLed()
  // Cette fonction sera appelée lors d'une requête GET sur "/led"
  server.on("/led", HTTP_GET, handleLed);
  // ==========================================
  // DEMARRAGE DU SERVEUR HTTP
  // ==========================================
  // Démarrer le serveur HTTP afin qu'il puisse recevoir
  // et traiter les requêtes des clients sur le réseau
  server.begin();
  Serial.println("Serveur HTTP demarre");
}
// ==========================================
// LOOP
// ==========================================
void loop() {
// Vérifier en permanence si un client HTTP a envoyé
// une requête au serveur ESP32
// Si une requête est reçue, exécuter la fonction associée
server.handleClient();
delay(2);
}