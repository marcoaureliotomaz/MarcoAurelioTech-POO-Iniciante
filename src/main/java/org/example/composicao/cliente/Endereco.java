package org.example.composicao.cliente;

public class Endereco {

    private  String rua;
    private  String numero;
    private  String cidade;

    public Endereco(String rua, String numero, String cidade) {

        if (rua == null || rua.isBlank()) {
            throw new IllegalArgumentException("Rua não pode ser vazia.");
        }

        if (numero == null || numero.isBlank()) {
            throw new IllegalArgumentException("Número não pode ser vazio.");
        }

        if (cidade == null || cidade.isBlank()) {
            throw new IllegalArgumentException("Cidade não pode ser vazia.");
        }

        this.rua = rua;
        this.numero = numero;
        this.cidade = cidade;
    }

    public String getRua() {
        return rua;
    }

    public String getNumero() {
        return numero;
    }

    public String getCidade() {
        return cidade;
    }

    @Override
    public String toString() {
        return "Endereco{" +
                "rua='" + rua + '\'' +
                ", numero='" + numero + '\'' +
                ", cidade='" + cidade + '\'' +
                '}';
    }
}
