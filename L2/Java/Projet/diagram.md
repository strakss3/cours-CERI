```mermaid
classDiagram

class arrayList
arrayList <|-- DistinguishedNameList : dérive
arrayList <|-- DistinguishedNameObjectList : dérive
DistinguishedNameObject *-- DistinguishedName : composition

namespace distinguishedpackage {
    class DistinguishedName {
        serialVersionUID
        name
        code
        DistinguishedName()
        getName()
        setName()
        toString()       
    }

    class DistinguishedNameList {
        serialVersionUID
        DistinguishedNameList()
        indexFromCode()
        indexFromName()
    }

    class DistinguishedNameObject {
        serialVersionUID
        dn
        object
        DistinguishedNameObject()
        DistinguishedName()
        InterfaceForObjectMessage()
        toString()
        downloadObject()
    }

    class DistinguishedNameObjectFactory {
        <<Singleton>>
        DNOF
        dnol
        encryptionMap
        method
        USER_NAME
        DistinguishedNameObjectFactory()
        createDnoFromAdd()
        createDnoFromFile()
        displayDnol()
        dnolContainsWithCode()
        dnolContainsWithName()
        generateDnl()
        getDnoFromCode()
        getInstance()
        removeDnoFromName()
        toString()
    }

    class DistinguishedNameObjectList {
        containsWithCode()
        containsWithName()
        generateDnl()
        getFromCode()
        indexFromCode()
        indexFromName()
        removeFromName()
    }

    class FileToBeSent {
        dest
        from
        object
        display()
        downloadObject()
        getDest()
        getFrom()
        getObject()
        setDest()
        setFrom()
        setObject()
        toString()
    }

    class MessageToBeSent {
        dest
        from
        object
        display()
        downloadObject()
        getDest()
        getFrom()
        getObject()
        setDest()
        setFrom()
        setObject()
        toString()
    }

    class RequestToBeSent {
        dest
        from
        object
        display()
        downloadObject()
        getDest()
        getFrom()
        getObject()
        setDest()
        setFrom()
        setObject()
        toString()
    }

    class StringToBeSent {
        dest
        from
        object
        display()
        downloadObject()
        getDest()
        getFrom()
        getObject()
        setDest()
        setFrom()
        setObject()
        toString()
    }

    class InterfaceForObjectMessage {
        <<Interface>>
        display()
        downloadObject()
        getDest()
        getFrom()
        getObject()
        setDest()
        setFrom()
        setObject()
    }

}

```