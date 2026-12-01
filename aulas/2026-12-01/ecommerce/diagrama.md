```mermaid
    classDiagram
    Conta "1"*--"0..*" Venda
    Venda "1" -- "1"Pagamento
    Venda "1"*-- "1..*"ItemDeVenda
    ItemDeVenda "1..*" o-- "1" Produto
    Venda "0..*" -- "1" ESituacao
    
    Pagamento <|-- Pix
    Pagamento <|-- Cartao
    Cartao "0..*"--"1" ETipoCartao
    Cartao "0..*"--"1" Ebandeira
    
    class Conta{
        
    }
    class Pagamento{
        <<abstract>>
        - BigDecimal taxaPercentual 
        - BigDecimal taxaFixa
        +calcularCustoProcessamento() double
    }
    class Produto{
        
    }
    class Venda{
        
    }
    class ESituacao{
        
    }
    
    class Pix{
        
    }
    
    class Cartao{
        - ETipoCartao tipoCartao
        - Ebandeira bandeira
        - String CVV
        - String numero
        - LocalDate validade
    }
    
    class ETipoCartao{
        <<enumeration>>
        - String CREDITO
        - String DEBITO
 }
 
    class Ebandeira{
    <<enumeration>>
    }
    
    
    
```