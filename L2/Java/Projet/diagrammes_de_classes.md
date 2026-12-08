# Diagrammes de classes du projet


```mermaid
classDiagram

%% + Public
%% - Private
%% # Protected
%% ~ Package/Internal
%% $ Static

%% ---------- Héritage, implémentation et composition ----------
Serializable <|-- InterfaceForObjectMessage : étend
InterfaceForObjectMessage <|.. StringToBeSent : implémente
InterfaceForObjectMessage <|.. FileToBeSent : implémente
InterfaceForObjectMessage <|.. MessageToBeSent : implémente
InterfaceForObjectMessage <|.. RequestToBeSent : implémente
Serializable <|.. DistinguishedName : implémente
Serializable <|.. DistinguishedNameObject : implémente
Serializable <|.. DistinguishedNameList : implémente
ArrayList <|-- DistinguishedNameList : hérite
ArrayList <|-- DistinguishedNameObjectList : hérite
Exception <|-- ClientError : hérite
Exception <|-- ServerError : hérite
ClientError <|-- LoginError : hérite
ClientError <|-- SyntaxError : hérite
ClientError <|-- DataError : hérite
DistinguishedNameObject *-- DistinguishedName : composition
DistinguishedNameObject *-- InterfaceForObjectMessage : composition
DistinguishedNameObjectList "1" *-- "*" DistinguishedNameObject : composition
DistinguishedNameList "1" *-- "*" DistinguishedName : composition
DistinguishedNameObjectFactory "1" *-- "1" DistinguishedNameObjectList : composition

namespace distinguishedpackage {
    class InterfaceForObjectMessage {
        <<interface>>
        +display() void
        +getObject() Object
        +setObject(object Object) void
        +getFrom() String
        +setFrom(from String) void
        +getDest() String
        +setDest(dest String) void
        +downloadObject(path String) void
    }

    class StringToBeSent {
        -object String
        -from String
        -dest String
        +StringToBeSent()
        +display() void
        +getObject() Object
        +setObject(object Object) void
        +downloadObject(path String) void
        +toString() String
    }

    class FileToBeSent {
        -object byte[]
        -from String
        -dest String
        +FileToBeSent()
        +display() void
        +getObject() Object
        +setObject(object Object) void
        +downloadObject(path String) void
        +toString() String
    }

    class MessageToBeSent {
        -object String
        -from String
        -dest String
        +MessageToBeSent()
        +display() void
        +getObject() Object
        +setObject(object Object) void
        +downloadObject(path String) void
        +toString() String
    }

    class RequestToBeSent {
        -object String
        -from String
        -dest String
        +RequestToBeSent()
        +display() void
        +getObject() Object
        +setObject(object Object) void
        +downloadObject(path String) void
        +toString() String
    }

    class DistinguishedName {
        -name String
        -code String
        ~DistinguishedName(name String, code String)
        +getName() String
        +getCode() String
        +setName(name String) void
        +toString() String
    }

    class DistinguishedNameObject {
        -dn DistinguishedName
        -object InterfaceForObjectMessage
        +DistinguishedNameObject(object Object, name String, code String)
        +getDn() DistinguishedName
        +getObject() InterfaceForObjectMessage
        +downloadObject(path String) void
        +toString() String
    }

    class DistinguishedNameList {
        +DistinguishedNameList()
        ~indexFromCode(code String) int
        ~indexFromName(name String) int
    }

    class DistinguishedNameObjectList {
        ~DistinguishedNameObjectList()
        ~generateDnl() DistinguishedNameList
        ~indexFromCode(code String) int
        ~indexFromName(name String) int
        ~containsWithCode(code String) boolean
        ~containsWithName(name String) boolean
        ~removeFromName(name String) void
        ~getFromCode(code String) DistinguishedNameObject
    }

    class DistinguishedNameObjectFactory {
        <<singleton>>
        -USER_NAME String$
        -DNOF DistinguishedNameObjectFactory$
        -method Encryption
        -dnol DistinguishedNameObjectList
        -encryptionMap HashMap
        +getInstance(userName String, encryptionMethod String, encryptionKey String) DistinguishedNameObjectFactory$
        -DistinguishedNameObjectFactory(userName String, encryptionMethod String, encryptionKey String)
        #clone() Object
        +createDnoFromAdd(name String, argument String) void
        +createDnoFromFile(name String, argument String) void
        +getDnoFromCode(code String) DistinguishedNameObject
        +dnolContainsWithCode(code String) boolean
        +dnolContainsWithName(name String) boolean
        +removeDnoFromName(name String) void
        +generateDnl() DistinguishedNameList
        +displayDnol() void
        +toString() String
    }
}

namespace exceptionpackage {
    class ClientError
    %% Pas encore connecté donc pas possible de faire des commandes

    class LoginError
    %% CONNECT alors qu'on est déjà connecté
    %% Nom de client déjà utilisé (refus du serveur)

    class SyntaxError
    %% Commande inconnue
    %% Le nom doit contenir que des minuscules

    class DataError
    %% Création d'un objet avec un nom déjà existant
    %% Ajouter un fichier qui n'existe pas
    %% Supprimer un objet qui n'existe pas
    %% Échec de l'écriture du fichier (téléchargement)

    class ServerError
    %% Utiliser un algorithme de chiffrement qui n'existe pas
    %% Clé de chiffrement invalide
    %% Faire un GET ou un PRIVATE vers un client qui n'existe pas
}

namespace java_API {
    class Serializable {
        <<interface>>
    }

    class ArrayList

    class Exception
}
```

```mermaid
classDiagram

%% + Public
%% - Private
%% # Protected
%% ~ Package/Internal
%% $ Static

%% ---------- Implémentation et composition ----------
Encryption <|.. Cesar : implémente
Encryption <|.. Vigenere : implémente
MainServer "1" *-- "*" Quintuplet : global (un par client)

namespace encryptionpackage {
    class Encryption {
        <<interface>>
        +getCodeFromName(name String) String
        +getNameFromCode(code String) String
    }

    class EncryptionCreator {
        <<interface>>
        +create(key String) Encryption
    }

    class Cesar {
        -key int
        -ALPHABET String$
        +Cesar(key String)
        +getCodeFromName(name String) String
        +getNameFromCode(code String) String
    }

    class Vigenere {
        -key String
        -ALPHABET String$
        +Vigenere(key String)
        +getCodeFromName(name String) String
        +getNameFromCode(code String) String
    }
}

namespace clientpackage {
    class Command {
        <<interface>>
        ~run(scan Scanner) void
    }

    class Client {
        -CLIENT_NAME String$
        -DNOF DistinguishedNameObjectFactory$
        -RUNNING boolean$
        -CONNECTED boolean$
        -sock Socket$
        -port int$
        -ip String$
        -out ObjectOutputStream$
        -receivedObjects ArrayList$
        +main(args String[]) void$
        -helpCommand() void$
        -connectCommand(scan Scanner) void$
        -addCommand(scan Scanner) void$
        -fileCommand(scan Scanner) void$
        -delCommand(scan Scanner) void$
        -listCommand() void$
        -displayCommand() void$
        -getCommand(scan Scanner) void$
        -privateCommand(scan Scanner) void$
        -quitCommand() void$
    }
}

namespace server {
    class Quintuplet {
        -first Socket
        -second DistinguishedNameList
        -third ArrayList
        -fourth ArrayList
        -fifth ArrayList
        ~getFirst() Socket
        ~getSecond() DistinguishedNameList
        ~getThird() ArrayList
        ~getFourth() ArrayList
        ~getFifth() ArrayList
    }

    class MainServer {
        -global HashMap$
        +main(args String[]) void$
        -handleDialog(sock Socket) void$
        -startSendThread(out ObjectOutputStream, me String) void$
    }
}
```
