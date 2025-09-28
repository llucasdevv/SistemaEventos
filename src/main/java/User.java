/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author lucas
 */
public class User {
    private static int NEXT_ID = 1;
    private int id;
    private String nome;
    private String email;
    private String cidade;

    public User(String nome, String email, String cidade) {
        this.id = NEXT_ID++;
        this.nome = nome;
        this.email = email;
        this.cidade = cidade;
    }

    public int getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }
    
    public String getEmail() {
        return email;
    }
    
    public String getCidade() {
        return cidade;
    }
    

    @Override
    public String toString() {
        return id + ") " + nome + " - " + email + " - " + cidade;
    }
}
