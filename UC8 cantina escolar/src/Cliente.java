/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author VICTORFANTIANTONIETT
 */
public class Cliente {
    private int id;
    private String nome;
    private String email;
    private String numero;

    public Cliente(int id, String nome, String email, String numero) {
        this.id = id;
        this.nome = limparNome(nome);
        this.email = email;
        this.numero = numero;
    }
    
    public Cliente(String nome, String email, String numero) {
        this(0, nome, email, numero);
    }
    
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = limparNome(nome);
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    @Override
    public String toString() {
        return "Cliente{" + "id=" + id + ", nome=" + nome + ", email=" + email + ", numero=" + numero + '}';
    }
    
    private static String limparNome(String nome) {
        return nome == null ?"" : nome.trim().replaceAll("\\a+", " ");
    }
}
