package br.com.alura.viacep.rua;

import java.util.ArrayList;
import java.util.List;

public class ListaRuas {
    private List<Rua> listaRuas = new ArrayList<>();


    public List<Rua> getListaRuas() {
        return listaRuas;
    }

    private void setListaRuas(List<Rua> listaRuas) {
        this.listaRuas = listaRuas;
    }

    public void adicionaRua(Rua rua){
        this.listaRuas.add(rua);
    }
}
