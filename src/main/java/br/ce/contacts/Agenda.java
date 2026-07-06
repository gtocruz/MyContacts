package br.ce.contacts;

import java.util.*;

public class Agenda {
    private HashMap<String, String> contatos;

    public Agenda() {
        this.contatos = new HashMap<>();
    }

    public void adicionarContato(String nome, String telefone) {
        Contato contato = new Contato(nome, telefone);
        contatos.put(nome, telefone);
        System.out.println("Contato adicionado: " + contato.getNome() + ", Telefone: " + contato.getTelefone());
    }

    public void listarContatos() {
        if (contatos.isEmpty()) {
            System.out.println("Nenhum contato na agenda.");
        } else {
            System.out.println("Contatos na agenda:");
            for (Map.Entry<String, String> entry : contatos.entrySet()) {
                System.out.println("Nome: " + entry.getKey() + ", Telefone: " + entry.getValue());
            }
        }
    }

    public void buscarContato(String nome) {
        boolean encontrado = false;
        for (Map.Entry<String, String> entry : contatos.entrySet()) {
            if (entry.getKey().equalsIgnoreCase(nome)) {
                System.out.println("Contato encontrado: " + entry.getKey() + ", Telefone: " + entry.getValue());
                encontrado = true;
                break;
            }
        }
        if (!encontrado) {
            System.out.println("Contato não encontrado.");
        }
    }

    public void removerContato(String nome) {
        boolean removido = false;
        if (contatos.isEmpty() || nome == null || nome.trim().isEmpty()) {
            System.out.println("Nenhum contato encontrado.");

        } else {

            for (Map.Entry<String, String> entry : contatos.entrySet()) {
                if (entry.getKey().equalsIgnoreCase(nome)) {
                    contatos.remove(entry.getKey());
                    System.out.println("Contato removido: " + entry.getKey() + ", Telefone: " + entry.getValue());
                    removido = true;
                    break;
                }
            }
            if (!removido) {
                System.out.println("Contato não encontrado.");
            }
        }
    }

}