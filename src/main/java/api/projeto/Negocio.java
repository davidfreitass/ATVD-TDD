package api.projeto;

public class Negocio {

    public double desconto(double valor){
        return valor * 0.9;
    }

    public double descontoVIP(double valor){
        return valor * 0.8;
    }

    public double media(double n1, double n2){
        return (n1+n2)/2;
    }

    public boolean aprovado(double media){
        return media >= 7;
    }
}