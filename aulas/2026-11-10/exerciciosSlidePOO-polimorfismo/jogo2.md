```mermaid
classDiagram
    class Edieta {
        <<enumeration>>
        CARNIVORO
        HERBIVORO
        ONIVORO
    }

    class Animal {
        <<abstract>>
        -int hp
        -int stamina
        -int velocidadeMaxima
        -Edieta dieta
        +emitirSom()* String
    }

    class Aereo {
        <<interface>>
        +voar(int stamina) String
        +getAltitudeMaxima() int
    }

    class Terrestre {
        <<interface>>
        +andar(int stamina) String
    }

    class Aquatico {
        <<interface>>
        +nadar(int stamina) String
    }

    class Arara {
        -int altitudeMaxima
    }

    class Morcego {
        -int altitudeMaxima
    }

    class Avestruz
    class Baleia
    class Pinguim
    class Ornitorrinco
    class Cachorro
    class Gato
    class Leao
    class Lobo
    class Macaco

    Animal --> Edieta

    Animal <|-- Arara
    Animal <|-- Morcego
    Animal <|-- Avestruz
    Animal <|-- Baleia
    Animal <|-- Pinguim
    Animal <|-- Ornitorrinco
    Animal <|-- Cachorro
    Animal <|-- Gato
    Animal <|-- Leao
    Animal <|-- Lobo
    Animal <|-- Macaco

    Aereo <|.. Arara
    Terrestre <|.. Arara

    Aereo <|.. Morcego

    Terrestre <|.. Avestruz
    Terrestre <|.. Cachorro
    Terrestre <|.. Gato
    Terrestre <|.. Leao
    Terrestre <|.. Lobo
    Terrestre <|.. Macaco

    Aquatico <|.. Baleia

    Aquatico <|.. Pinguim
    Terrestre <|.. Pinguim

    Aquatico <|.. Ornitorrinco
    Terrestre <|.. Ornitorrinco
```