package api.projeto;

import java.util.HashMap;

public class Carrinho {

    HashMap<String,Double> itens = new HashMap<>();

    public void adicionarItem(String nome, double preco){
        itens.put(nome,preco);
    }

    public void removerItem(String nome){
        itens.remove(nome);
    }

    public int totalItens(){
        return itens.size();
    }

    public double total(){
        double soma = 0;

        for(double valor : itens.values()){
            soma += valor;
        }

        return soma;
    }
}