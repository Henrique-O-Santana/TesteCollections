package OperacoesBasicas;

import java.util.ArrayList;
import java.util.List;

public class CarrinhoCompra {
    private List<Item> Carrinho;

    public CarrinhoCompra() {
        this.Carrinho = new ArrayList<>();
    }

    public void adicionarItem(String nome, double preco, int quantidade){
        Carrinho.add(new Item(nome, preco, quantidade));
    }

    public void removerItem(String nome){
        List carrinhoRemover = new ArrayList<>();
        for (Item t : Carrinho){
            if (t.getNome().equalsIgnoreCase(nome))
                carrinhoRemover.add(t);
        }
        Carrinho.removeAll(carrinhoRemover);
    }

    public double calcularValorTotal(){
        double precoTotal = 0;

        for (Item item : Carrinho){
            precoTotal += item.preco*item.quantidade;
        }
        return precoTotal;
    }

    public void exibirItens(){
        System.out.println(Carrinho);
    }

    public static void main(String[] args) {
        CarrinhoCompra carrinho = new CarrinhoCompra();

        System.out.println("O preço total do carrinho é: "+carrinho.calcularValorTotal());
        carrinho.adicionarItem("Item1", 12, 2);
        carrinho.adicionarItem("Item1", 12, 2);
        carrinho.adicionarItem("Item2", 20, 1);

        carrinho.exibirItens();
        System.out.println("O preço total do carrinho é: "+carrinho.calcularValorTotal());

        carrinho.removerItem("Item1");
        carrinho.exibirItens();
        System.out.println("O preço total do carrinho é: "+carrinho.calcularValorTotal());
    }
}
