/*********************************************************************
* TP2 - PARTIE 3A : ACQUISITION MULTI-CAPTEURS ET JSON
*
* Transmission HTTP GET avec encodage URL
*
* Capteurs :
* - DHT11 : GPIO 17
* - DS18B20 : GPIO 16
*
* Acquisition :
* - Timer matériel : 1 Hz (1 seconde)
*
* Transmission :
* - ArduinoJson
* - HTTP GET
* - JSON encodé dans le paramètre URL "data"
*********************************************************************/
#include <Arduino.h>
#include <WiFi.h>
#include <HTTPClient.h>
#include <ArduinoJson.h>
#include <DHT.h>
#include <OneWire.h>
#include <DallasTemperature.h>
// ================================================================
// 1. CONFIGURATION WIFI ET SERVEUR
// ================================================================
const char *ssid = "CentiWifi1000";
const char *password = "Default01";
const char *serveur_base = "http://192.168.0.10:1880/api/capteurs?data=";
const String DEVICE_ID = "ESP32_01";
// ================================================================
// 2. CONFIGURATION DES CAPTEURS
// ================================================================
#define DHTPIN 17
#define DHTTYPE DHT11
#define ONE_WIRE_BUS 16
DHT dht(DHTPIN, DHTTYPE);
OneWire oneWire(ONE_WIRE_BUS);
DallasTemperature sensors(&oneWire);
// ================================================================
// 3. CONFIGURATION DU TIMER MATERIEL (1 Hz)
// ================================================================
hw_timer_t *timer = NULL;
volatile bool timerFlag = false;
void IRAM_ATTR onTimer() {
  timerFlag = true;
}
// ================================================================
// 4. FONCTION D'ENCODAGE URL (PERCENT-ENCODING)
// ================================================================
/*
Explications
Un caractère non autorisé dans une URL est remplacé par trois caractères
:
- % : indique un encodage ;
- le premier chiffre hexadécimal représente le quotient de la division par 16;
- le second représente le reste de cette division.
Par exemple, le caractère { possède le code ASCII décimal 123.
123 = 7 x 16 + 11
En hexadécimal, 11 correspond à B. Le caractère { devient donc %7B.
*/
String urlEncode(const String &str) {
  const char hex[] = "0123456789ABCDEF";
  String encoded = "";
  for (int i = 0; i < str.length(); i++) {
    char c = str[i];
    if (isalnum(c) || c == '-' || c == '_' || c == '.' || c == '~') {
      encoded += c;
    }
    else {
      encoded += '%';
      encoded += hex[(unsigned char)c / 16]; //division par 16
      //encoded += hex[c >> 4]; //division par 16
      encoded += hex[(unsigned char)c % 16]; //reste de la division euclidienne par 16 (modulo 16)
      //encoded += hex[c & 0x0F];
    }
  }
  return encoded;
}
// ================================================================
// 5. INITIALISATION
// ================================================================
void setup() {
  Serial.begin(115200);
  // Initialisation des capteurs
  dht.begin();
  sensors.begin();
  // Connexion Wi-Fi
  WiFi.mode(WIFI_STA);
  WiFi.begin(ssid, password);
  Serial.print("Connexion Wi-Fi");
  while (WiFi.status() != WL_CONNECTED) {
    delay(500);
    Serial.print(".");
  }
  Serial.println("\nWi-Fi connecte !");
  Serial.println("Adresse IP ESP32 : " +
  WiFi.localIP().toString());
  // Configuration Timer : fréquence 1 MHz
  // Alarme toutes les 1 000 000 microsecondes
  timer = timerBegin(1000000);
  timerAttachInterrupt(timer, onTimer);
  timerAlarm(timer, 1000000, true, 0);
}
// ================================================================
// 6. BOUCLE PRINCIPALE
// ================================================================
void loop() {
  if (timerFlag == true) {
    timerFlag = false;
    // --------------------------------------------------------
    // A. LECTURE DES CAPTEURS
    // --------------------------------------------------------
    float h_dht = dht.readHumidity(); //lecture humidité
    float t_dht = dht.readTemperature(); //lecture température
    sensors.requestTemperatures(); //Lecture température DS18b20
    float t_ds = sensors.getTempCByIndex(0); //récupération de la témpérature
    // Vérification des mesures
    if (isnan(h_dht) || isnan(t_dht)) {
      Serial.println("Erreur de lecture DHT11 !");
      return;
    }
    if (t_ds == DEVICE_DISCONNECTED_C) {
      Serial.println("Erreur de lecture DS18B20 !");
      Serial.println("La valeur -127 sera transmise.");
    }
    // Timestamp en millisecondes
    unsigned long timestamp = millis();
    // --------------------------------------------------------
    // B. CONSTRUCTION DU DOCUMENT JSON AVEC ARDUINOJSON
    // --------------------------------------------------------
    JsonDocument doc;
    doc["id"] = DEVICE_ID;
    doc["temp_dht11"] = t_dht;
    doc["hum_dht11"] = h_dht;
    doc["temp_ds18b20"] = t_ds;
    doc["timestamp"] = timestamp;
    // Sérialisation du document JSON
    String jsonPayload;
    serializeJson(doc, jsonPayload);
    Serial.println("\n--------------------------------");
    Serial.println("JSON brut :");
    Serial.println(jsonPayload);
    // --------------------------------------------------------
    // C. ENCODAGE URL ET CONSTRUCTION DE LA REQUETE
    // --------------------------------------------------------
    String jsonEncode = urlEncode(jsonPayload);
    String url = String(serveur_base) + jsonEncode;
    // --------------------------------------------------------
    // D. TRANSMISSION HTTP GET
    // --------------------------------------------------------
    if (WiFi.status() == WL_CONNECTED){
      WiFiClient client;
      HTTPClient http;
      http.begin(client, url);
      int codeHTTP = http.GET();
      Serial.println("\nURL envoyee :");
      Serial.println(url);
      Serial.println("Code reponse HTTP : " +
      String(codeHTTP));
      if (codeHTTP > 0) {
        Serial.println("Reponse serveur :");
        Serial.println(http.getString());
      }
      else {
        Serial.println("Erreur HTTP : " +
        http.errorToString(codeHTTP));
      }
      http.end();
    }
    else {
      Serial.println("Wi-Fi deconnecte !");
    }
  }
}