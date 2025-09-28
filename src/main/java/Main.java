import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

public class Main {
    private static final Scanner SC = new Scanner(System.in);
    private static final DateTimeFormatter DTF = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

    private static List<User> users = new ArrayList<>();
    private static List<Event> events = new ArrayList<>();
    private static User currentUser = null;

    public static void main(String[] args) {
        seedUsers();

        while (true) {
            if (currentUser == null) {
                menuNoUser();
            } else {
                menuWithUser();
            }
        }
    }

    private static void seedUsers() {
        users.add(new User("Lucas", "lucas@example.com", "Recife"));
        users.add(new User("Maria", "maria@example.com", "Recife"));
    }

    private static void menuNoUser() {
        System.out.println("\n1) Entrar\n2) Cadastrar usuário\n3) Listar eventos\n4) Sair");
        System.out.print("Escolha: ");
        String op = SC.nextLine();
        switch (op) {
            case "1": login(); break;
            case "2": registerUser(); break;
            case "3": listEvents(); break;
            case "4": System.exit(0); break;
            default: System.out.println("Opção inválida."); break;
        }
    }

    private static void menuWithUser() {
        System.out.println("\nUsuário: " + currentUser.getNome());
        System.out.println("1) Criar evento\n2) Listar eventos\n3) Confirmar participação\n4) Cancelar participação\n5) Ver eventos ocorrendo agora\n6) Sair");
        System.out.print("Escolha: ");
        String op = SC.nextLine();
        switch (op) {
            case "1": createEvent(); break;
            case "2": listEvents(); break;
            case "3": joinEvent(); break;
            case "4": cancelEvent(); break;
            case "5": showHappeningNow(); break;
            case "6": currentUser = null; break;
            default: System.out.println("Opção inválida."); break;
        }
    }

    private static void login() {
        System.out.println("Usuários:");
        users.forEach(u -> System.out.println(u));
        System.out.print("Digite o id do usuário: ");
        int id = Integer.parseInt(SC.nextLine());
        currentUser = users.stream().filter(u -> u.getId() == id).findFirst().orElse(null);
        if (currentUser == null) System.out.println("Usuário não encontrado.");
    }

    private static void registerUser() {
        System.out.print("Nome: "); String nome = SC.nextLine();
        System.out.print("Email: "); String email = SC.nextLine();
        System.out.print("Cidade: "); String cidade = SC.nextLine();
        currentUser = new User(nome, email, cidade);
        users.add(currentUser);
        System.out.println("Usuário cadastrado e logado!");
    }

    private static void createEvent() {
        System.out.print("Nome: "); String nome = SC.nextLine();
        System.out.print("Endereco: "); String end = SC.nextLine();
        System.out.print("Categoria Disponíveis: " + Category.listALL());
        System.out.print("Categoria: ");
        String catInput = SC.nextLine();
        Category cat = Category.fromString(catInput);
        System.out.print("Data e hora (yyyy-MM-dd HH:mm): "); 
        LocalDateTime dt = LocalDateTime.parse(SC.nextLine(), DTF);
        System.out.print("Descrição: "); String desc = SC.nextLine();
        Event e = new Event(nome, end, cat, dt, desc);
        events.add(e);
        System.out.println("Evento criado!");
    }

    private static void listEvents() {
        events.sort(Comparator.comparing(Event::getHorario));
        events.forEach(System.out::println);
    }

    private static void joinEvent() {
        listEvents();
        System.out.print("Digite o id do evento para participar: ");
        int id = Integer.parseInt(SC.nextLine());
        Event e = events.stream().filter(ev -> ev.getId() == id).findFirst().orElse(null);
        if (e != null) { e.addParticipant(currentUser.getId()); System.out.println("Presença confirmada!"); }
        else System.out.println("Evento não encontrado.");
    }

    private static void cancelEvent() {
        System.out.print("Digite o id do evento para cancelar participação: ");
        int id = Integer.parseInt(SC.nextLine());
        Event e = events.stream().filter(ev -> ev.getId() == id).findFirst().orElse(null);
        if (e != null) { e.removeParticipant(currentUser.getId()); System.out.println("Participação cancelada!"); }
        else System.out.println("Evento não encontrado.");
    }

    private static void showHappeningNow() {
        events.stream().filter(Event::isHappeningNow).forEach(System.out::println);
    }
}
