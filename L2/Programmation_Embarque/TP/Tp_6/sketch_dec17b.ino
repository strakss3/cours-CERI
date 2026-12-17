/*
* ============================================================
* PROJET : Acquisition et transmission des données d'un MPU9250
* ============================================================
*
* OBJECTIF :
* Ce programme permet à une carte ESP32 de récupérer les
* mesures d'un capteur inertiel MPU9250 et de les transmettre
* à un ordinateur par l'intermédiaire du protocole MQTT.
*
* FONCTIONNEMENT :
* 1. Initialisation de la communication I2C avec le MPU9250.
* 2. Connexion de l'ESP32 au réseau Wi-Fi.
* 3. Connexion au broker MQTT installé sur l'ordinateur.
* 4. Acquisition des données du capteur :
* - Accélérations : accX, accY, accZ
* - Vitesses angulaires : gyroX, gyroY, gyroZ
* - Champ magnétique : magX, magY, magZ
* 5. Création d'un objet JSON avec la bibliothèque ArduinoJson.
* 6. Sérialisation de l'objet JSON en chaîne de caractères.
* 7. Publication des données sur le topic MQTT :
* "esp32/mpu9250"
*
* FORMAT DU MESSAGE JSON :
*
* {
* "accX": 0.12,
* "accY": -0.05,
* "accZ": 9.81,
* "gyroX": 1.25,
* "gyroY": 0.42,
* "gyroZ": -0.18,
* "magX": 32.5,
* "magY": -12.4,
* "magZ": 45.7
* }
*
* Les valeurs indiquées sont des exemples.
*
* EXPLOITATION DES DONNEES :
* Les messages MQTT sont reçus par Node-RED afin de permettre
* leur traitement et leur affichage sur un tableau de bord.
*
* MATERIEL :
* - Carte ESP32
* - Capteur inertiel MPU9250
*
* BIBLIOTHEQUES UTILISEES :
* - Wire.h : communication I2C
* - WiFi.h : connexion au réseau Wi-Fi
* - PubSubClient.h : communication MQTT
* - MPU9250.h : gestion du capteur inertiel
* - ArduinoJson.h : création et sérialisation du JSON
*
* ============================================================
*/
// ==================================================
// BIBLIOTHEQUES
// ==================================================
#include <Wire.h>
#include <WiFi.h>
#include <PubSubClient.h>
#include <MPU9250.h>
#include <ArduinoJson.h>
// ==================================================
// PARAMETRES DE CONNEXION WI-FI
// ==================================================
const char *ssid = "CERIwifi1234";
const char *password = "Default01";
// ==================================================
// PARAMETRES DE CONNEXION MQTT
// ==================================================
// Adresse IP du PC hébergeant le broker MQTT Mosquitto
const char* mqtt_server = "192.168.1.41";
// Numéro de port utilisé par MQTT
const int mqtt_port = 1883;
// ==================================================
// DECLARATION DES OBJETS
// ==================================================
// Client TCP/IP
WiFiClient espClient;
// Client MQTT
PubSubClient client(espClient);
// Objet représentant le capteur MPU9250
MPU9250 imu;
// ==================================================
// FONCTION DE RECONNEXION MQTT
// ==================================================
void reconnectMQTT() {
  // Tant que le client MQTT n'est pas connecté
  while (!client.connected()) {
    Serial.print("Connexion MQTT...");
    // Tentative de connexion au broker
    if (client.connect("ESP32_MPU9250")) {
      Serial.println("OK");
    }
    else {
      Serial.print("Erreur : ");
      Serial.println(client.state());
      // Attente avant une nouvelle tentative
      delay(2000);
    }
  }
}
// ==================================================
// FONCTION SETUP
// ==================================================
void setup() {
  // Initialisation de la communication série
  Serial.begin(115200);
  // ------------------------------------------------
  // INITIALISATION I2C
  // ------------------------------------------------
  Wire.begin();
  // ------------------------------------------------
  // INITIALISATION DU MPU9250
  // ------------------------------------------------
  if (!imu.setup(0x68)) {
    Serial.println("MPU9250 non detecte !");
    // Arrêt du programme si le capteur est absent
    while (1);
  }
  Serial.println("MPU9250 OK");
  // ------------------------------------------------
  // CONNEXION WI-FI
  // ------------------------------------------------
  Serial.print("Connexion au Wi-Fi : ");
  Serial.println(ssid);
  WiFi.begin(ssid, password);
  // Attente de la connexion au réseau
  while (WiFi.status() != WL_CONNECTED) {
    delay(500);
    Serial.print(".");
  }
  Serial.println();
  Serial.println("Wi-Fi connecte");
  // Affichage de l'adresse IP de l'ESP32
  Serial.print("Adresse IP ESP32 : ");
  Serial.println(WiFi.localIP());
  // ------------------------------------------------
  // CONFIGURATION MQTT
  // ------------------------------------------------
  client.setServer(mqtt_server, mqtt_port);
}
// ==================================================
// FONCTION LOOP
// ==================================================
void loop() {
  // ------------------------------------------------
  // VERIFICATION DE LA CONNEXION MQTT
  // ------------------------------------------------
  if (!client.connected()) {
    reconnectMQTT();
  }
  // Gestion de la connexion MQTT
  client.loop();
  // ------------------------------------------------
  // ACQUISITION DES MESURES DU MPU9250
  // ------------------------------------------------
  if (imu.update()) {
    // ==============================================
    // CREATION DE L'OBJET JSON
    // ==============================================
    // Création d'un document JSON
    JsonDocument doc;
    // ----------------------------------------------
    // MESURES DE L'ACCELEROMETRE
    // ----------------------------------------------
    // Affectation des accélérations aux propriétés JSON
    doc["accX"] = imu.getAccX();
    doc["accY"] = imu.getAccY();
    doc["accZ"] = imu.getAccZ();
    // ----------------------------------------------
    // MESURES DU GYROSCOPE
    // ----------------------------------------------
    // Affectation des vitesses angulaires aux propriétés JSON
    doc["gyroX"] = imu.getGyroX();
    doc["gyroY"] = imu.getGyroY();
    doc["gyroZ"] = imu.getGyroZ();
    // ----------------------------------------------
    // MESURES DU MAGNETOMETRE
    // ----------------------------------------------
    // Affectation du champ magnétique aux propriétés JSON
    doc["magX"] = imu.getMagX();
    doc["magY"] = imu.getMagY();
    doc["magZ"] = imu.getMagZ();
    // ==============================================
    // SERIALISATION DU JSON
    // ==============================================
    // Tableau destiné à recevoir le message JSON sérialisé
    char message[256];
    // Transformation de l'objet JSON en chaîne de caractères
    // La fonction retourne le nombre de caractères écrits
    size_t longueur = serializeJson(doc, message, sizeof(message));
    // ==============================================
    // AFFICHAGE DU MESSAGE JSON
    // ==============================================
    Serial.println(message);
    // ==============================================
    // PUBLICATION MQTT
    // ==============================================
    // Publication du message JSON sur le topic MQTT
    if (longueur > 0 && longueur < sizeof(message)) {
      bool resultat = client.publish(
        "esp32/mpu9250",
        message
      );
      if (resultat) {
        Serial.println("Publication MQTT OK");
      }
      else {
        Serial.println("Erreur publication MQTT");
      }
    }
  }
  // Attente avant la prochaine acquisition
  delay(500);
}