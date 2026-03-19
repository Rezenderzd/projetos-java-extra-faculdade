package br.com.alura.viacep.rua;

public class Rua {
    private String nome;
    private String cidade;
    private String uf;
    private String bairro;

    public Rua (String nome, String cidade, String uf, String bairro){
        this.setNome(nome);
        this.setCidade(cidade);
        this.setUf(uf);
        this.setBairro(bairro);
    }

    public Rua (RuaViacep ruaViacep){
        this.setNome(ruaViacep.logradouro());
        this.setCidade(ruaViacep.localidade());
        this.setUf(ruaViacep.uf());
        this.setBairro(ruaViacep.bairro());
    }

    public String getNome() {
        return nome;
    }

    private void setNome(String nome) {
        this.nome = nome;
    }

    public String getCidade() {
        return cidade;
    }

    private void setCidade(String cidade) {
        this.cidade = cidade;
    }

    public String getUf() {
        return uf;
    }

    private void setUf(String uf) {
        this.uf = uf;
    }

    public String getBairro() {
        return bairro;
    }

    private void setBairro(String bairro) {
        this.bairro = bairro;
    }
}
