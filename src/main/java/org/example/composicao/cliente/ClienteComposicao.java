package org.example.composicao.cliente;

public class ClienteComposicao {

    private  String nome;
    private  Documento documento;
    private  Endereco endereco;
    private  Contato contato;

    public ClienteComposicao(String nome, Documento documento,
                             Endereco endereco, Contato contato) {

        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("Nome não pode ser vazio");
        }

        this.nome = nome;
        this.documento = documento;
        this.endereco = endereco;
        this.contato = contato;
    }

    public String getNome() {
        return nome;
    }

    public Documento getDocumento() {
        return documento;
    }

    public Endereco getEndereco() {
        return endereco;
    }

    public Contato getContato() {
        return contato;
    }


    public String resumo() {
        return """
                Cliente: %s
                Documento: %s
                Endereço: %s
                Contato: %s
               """.formatted(nome, documento, endereco, contato);
    }

    @Override
    public String toString() {
        return "ClienteComposicao{" +
                "nome='" + nome + '\'' +
                ", documento=" + documento +
                ", endereco=" + endereco +
                ", contato=" + contato +
                '}';
    }
}
