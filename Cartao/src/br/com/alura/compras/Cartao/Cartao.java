package br.com.alura.compras.Cartao;

import java.util.ArrayList;
import java.util.List;

public class Cartao {
    private double limit;
    private double saldo;
    private List<Compra> compras;

    public Cartao (double limit){
        this.limit = limit;
        this.saldo = limit;
        this.compras = new ArrayList<>();
    }

    public boolean lancaCompra(Compra compra){
        if(this.saldo >= compra.getValor()){
            this.saldo-= compra.getValor();
            this.compras.add(compra);
            return true;
        }else{
            return false;
        }
    }

    public double getSaldo() {
        return saldo;
    }

    public List<Compra> getCompras() {
        return compras;
    }

}
