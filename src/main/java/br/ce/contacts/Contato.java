package br.ce.contacts;

public class Contato {

    private String nome;
    private String telefone;

    public Contato(String nome, String telefone) {
        this.nome = nome;
        this.telefone = telefone;
    }
        String getNome(){
            return nome;
        }

        String getTelefone(){
            return telefone;
        }

        public void setTelefone(String telefone){
            this.telefone = telefone;
        }
    }

