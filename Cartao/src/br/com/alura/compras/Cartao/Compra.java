package br.com.alura.compras.Cartao;

public class Compra{
    double valor;
    String nome;

    public Compra(double valor, String nome){
        this.nome = nome;
        this.valor = valor;
    }

    public double getValor() {
        return valor;
    }

    public String getNome() {
        return nome;
    }

//    @Override
//    public int compareTo(Compra outraCompra) {
//        return Double.valueOf(this.valor).compareTo(Double.valueOf(outraCompra.getValor()));
//    }
}
