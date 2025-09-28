/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author lucas
 */
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.HashSet;
import java.util.Set;


public class Event {
    private static int NEXT_ID = 1;
    private int id;
    private String nome;
    private String endereco;
    private Category categoria;
    private LocalDateTime horario;
    private String descricao;
    private Set<Integer> participants = new HashSet<>();
    
    
    private static final DateTimeFormatter DTF = DateTimeFormatter.ofPattern("yyyy-MM-dd- HH:mm");
    
    public Event(String nome, String endereco, Category categoria, LocalDateTime horario, String descricao) {
        this.id = NEXT_ID++;
        this.nome = nome;
        this.endereco = endereco;
        this.categoria = categoria;
        this.horario = horario;
        this.descricao = descricao;
    }
    
    
    public int getId() { return id; }
    public String getNome() { return nome; }
    public LocalDateTime getHorario() { return horario; }
    public Category getCategoria() { return categoria; }
    public Set<Integer> getParticipants() { return participants; }
    
    
    public void addParticipant(int userId) { participants.add(userId); }
    public void removeParticipant(int userId) { participants.remove(userId); }
    
    public boolean isHappeningNow() {
        LocalDateTime now = LocalDateTime.now();
        return now.isAfter(horario.minusMinutes(1))&& now.isBefore(horario.plusHours(3));    
    }
    
    public boolean isPast() {
        return LocalDateTime.now().isAfter(horario.plusHours(3));
    }
    
    @Override
    public String toString() {
        String status = isHappeningNow() ? "[OCORRENDO]" : isPast() ? "[PASSOU]" : "[FUTURO]";
        return status + " " + id + ") " + nome + " - " + categoria + " - " + horario.format(DTF);
    }
    
}
