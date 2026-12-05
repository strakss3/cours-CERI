- javaDoc en fr
- https://mermaid.js.org/syntax/classDiagram.html
- on fait des threads pour le serveur
- le code sert à chiffrer le nom de l'objet pour pas qu'il soit en clair dans les transcriptions
- si on doit transmettre un string, il faut créer un objet contenant un string et implémenter les méthodes

### Donnée Client -> Serveur :
- DNL (envoie de la liste)
- DNO
- class qui implémente l'interface

### Donnée Serveur -> Client :
- class qui implémente l'interface
- DNO


### Cas ADD / FILE et GET
- A -> DNL -> S
- B -> class qui implémente l'interface(object="code", from="B", dest="A") -> S
- S -> class qui implémente l'interface(object="code", from="B", dest="A") -> A
- A -> DNO -> S
- S -> DNO -> B

### Cas PRIVATE
- A -> class qui implémente l'interface(object="message du private", from="A", dest="B") -> S
- S -> class qui implémente l'interface(object="message du private", from="A", dest="B") -> B


### Classe public (à faire à la fin)
- DNOF
    - presque toutes les méthodes
- DNL
- class qui implémente l'interface
- DNO

## Commande client :
```
CONNECT     ?
ADD         DNOF.createDnoFromAdd()
FILE        DNOF.createDnoFromFile()
DEL         DNOF.deleteFromName()       <-- to do
LIST        DNOF.generateDnl()
DISPLAY     ?
GET         DNOF.createRequest          <-- to do
PRIVATE     DNOF.createMessage()        <-- to do

reception   InterfaceForObjectMessage.getObject()
```



```mermaid
classDiagram

%% + Public
%% - Private
%%  # Protected
%%  ~ Package/Internal

DNO --* DN : compostion
DNO --* objetDuMessage : compostion
interfacePourObjet <|-- objetDuMessage: implémente
ArrayList --|> DNOL
ArrayList --|> DNL
DNOL --* DNO : composition
DNL --* DN : composition
Serializable <|-- DNL : implémente
Serializable <|-- DNO : implémente
DNOF --* DNOL : composition

namespace Package DNO {
    class interfacePourObjet {
        <<interface>>
        +display() void
        +getObject() Object
        +setObject() void
        +getFrom() String
        +setFrom() void
        +getDest() String
        +setDest() void
    }

    class DNO {
        DN
        objetDuMessage
    }

    class DN {
        nom
        code
    }

    class DNL {
        indexOf(String) int 
    }

    class objetDuMessage {
        -object
        -from
        -dets
        +display() void
        +getObject() Object
        +setObject() void
        +getFrom() String
        +setFrom() void
        +getDets() String
        +setDets() void
    }

    class DNOF {
        <<singleton>>
        Instance
        DNOL
        getInstace()
        createDNO(type, object, objectName) DNO
        createDNOString(object, objectName) DNO
        createDNOFile(object, objectName) DNO
        getDNO(String code) DNO
    }

    class DNOL {
        generateDNL() ArrayList < DN >
        remove(String objectName) void
    }
    
    class ArrayList

    class Serializable {
        <<Interface>>
    }
}
```

```mermaid
classDiagram

InterfaceEncodage <|-- cesar : implémente
InterfaceEncodage <|-- vigenere : implémente

namespace Package Encodage {
    class InterfaceEncodage {
        <<Interface>>
        getCodeFromName()
        getNameFromCode()
    }

    class cesar {
        nombre
        getNameFromCode()
        getCodeFromName()
    }

    class vigenere {
        mot
        getNameFromCode()
        getCodeFromName()
    }
}
```

```mermaid
classDiagram

class MainClient {
    DNOF
    clientName
    +connect() void
    +add() void
    +file() void
    +del() void
    +list() void
    +display() void
    +get() void
    +private() void
    +main() void
}
class MainServer {
    HashMap < hashedName, Pair< socket, DNL >>
    +main() void
}
```

```mermaid
classDiagram

ClientError --|> LoginError
ClientError --|> SyntaxError
ClientError --|> DataError
Exception --|> ClientError
Exception --|> ServerError

namespace Package Exception {
    
    class Exception
    
    class ClientError
    class LoginError
    %% N'arrive pas a se connecter au serveur
    %% Nom de client existe déjà
    %% CONNECT alors qu'on est déjà connecté
    %% Pas encore connecté donc pas possible de faire des commandes
    class SyntaxError
    %% Mauvaise syntaxe de commande (client)
    %% Il n'y a pas de ficheir avec ce chemin
    %% nom doit contenir que des minuscules
    %% utiliser un algo de chiffrement qui existe pas
    class DataError
    %% Creation d'objet avec un nom déjà existant
    %% Ajouter un fichier qui n'existe pas
    %% Supprimer un objet que l'on a pas créé
    %% Cloner un DNOF

    class ServerError
    %% Faire un GET sur une personne qui n'existe pas
    %% Faire un GET sur un code qui n'existe pas
}
```