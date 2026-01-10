package org.example.encapsulamento.certo;

public class Cliente {

    private String nome;
    private String cpf;

    public Cliente(String nome, String cpf) {
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("Nome é obrigatório");
        }

        if (!ValidadorCPF.isValido(cpf)) {
            throw new IllegalArgumentException("CPF inválido");
        }

        this.nome = nome;
        this.cpf = cpf.replaceAll("\\D", "");
    }

    public String getNome() {
        return nome;
    }

    public String getCpf() {
        return cpf;
    }
}

