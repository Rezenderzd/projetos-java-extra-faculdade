package br.com.alura.listatelefonica;

import java.util.ArrayList;
import java.util.List;

public class ListaContatos {
    private List<Contato> lista;

    public ListaContatos(){
        this.lista = new ArrayList<>();
    }

    public void adicionar(Contato contato){
        if(String.valueOf(contato.getNumero()).length() < 8){
            System.out.println("Numero não contém a quantidade de caracteres mínimas.");
        }
        else{
            lista.add(contato);
        }
    }

    public List<Contato> getLista(){
        return lista;
    }
}
