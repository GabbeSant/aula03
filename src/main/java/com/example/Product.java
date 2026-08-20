package com.example;

public class Product {
    String nome;
    double valor;
    int quantidadeProdutos;

    public void Comprar(){
        
        
        if (quantidadeProdutos == 0) {
            System.out.println("acabou meu parceiro");
            return;
        }
        quantidadeProdutos = quantidadeProdutos - 1;

    }

    public void exibirProduto() {
        System.out.printf("Produto: %s com preço: %.2f, compre agora", nome, valor);
    }
}
