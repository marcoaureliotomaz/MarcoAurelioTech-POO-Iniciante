package org.example.composicao.cliente;

public class Documento {

    private  String cpf;
    private  String rg;

    public Documento(String cpf, String rg) {
        if (cpf == null || cpf.isBlank()) {
            throw new IllegalArgumentException("CPF não pode ser vazio.");
        }

        this.cpf = cpf;
        this.rg = rg; // RG pode ser opcional em alguns cadastros
    }

    public String getCpf() {
        return cpf;
    }

    public String getRg() {
        return rg;
    }

    @Override
    public String toString() {
        return "Documento{" +
                "cpf='" + cpf + '\'' +
                ", rg='" + rg + '\'' +
                '}';
    }
}
