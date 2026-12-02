package org.ads;

public class Aldeao extends Personagem implements Coletor, Guerreiro{


    @Override
    public String coletarMadeira(){
        return " ";
    }

    @Override
    public String coletarOuro(){
        return "Aldeao coleta ouro";
    }

    @Override
    public String atacar(){
        return "Ataque";
    }
}
