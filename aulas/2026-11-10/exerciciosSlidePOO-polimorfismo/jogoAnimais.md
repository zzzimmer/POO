Nesse caso, uma das razões de Animal não pode ser uma inteface, é que seus atributos pertenceriam a interface e não as classes. 

```mermaid
classDiagram
    class Animal{
        <<abstract>>
        - int hp
        - int stamina
        - int velocidadeMaxima
        - Edieta edieta
        +emitirSom() String
        
    }
    
    class Aereo{
        <<interface>>
        - int altitudeMaxima
        
        +voar(int stamina) String
    }
    
    class Terreste{
        <<interface>>
        - int 
    }
```