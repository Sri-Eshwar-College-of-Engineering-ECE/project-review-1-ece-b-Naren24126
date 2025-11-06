package gaming;

import java.util.*;
import java.util.ArrayList;
import java.util.List;


public class GameHub {
    private Map<String, Player> players;
    private List<Lobby> lobbies;
    private Matchmaking matchmaking;
    private Scanner scanner;

    public GameHub() {
        this.players = new HashMap<>();
        this.lobbies = new ArrayList<>();
        this.matchmaking = new Matchmaking(lobbies);
        this.scanner = new Scanner(System.in);
    }

    public static void main(String[] args) {
        GameHub gameHub = new GameHub();
        gameHub.run();
    }

    public void run() {
        System.out.println("Welcome to GameHub - Real-Time Multiplayer Game Lobby System");
        while (true) {
            System.out.println("\n1. Register\n2. Login\n3. Create Lobby\n4. Join Lobby\n5. View Lobbies\n6. Quick Match\n7. Exit");
            System.out.print("Choose an option: ");
            int choice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    register();
                    break;
                case 2:
                    login();
                    break;
                case 3:
                    createLobby();
                    break;
                case 4:
                    joinLobby();
                    break;
                case 5:
                    viewLobbies();
                    break;
                case 6:
                    quickMatch();
                    break;
                case 7:
                    System.out.println("Goodbye!");
                    return;
                default:
                    System.out.println("Invalid option.");
            }
        }
    }

    private void register() {
        System.out.print("Enter username: ");
        String username = scanner.nextLine();
        System.out.print("Enter password: ");
        String password = scanner.nextLine();
        if (players.containsKey(username)) {
            System.out.println("Username already exists.");
        } else {
            players.put(username, new Player(username, password));
            System.out.println("Registration successful.");
        }
    }

    private void login() {
        System.out.print("Enter username: ");
        String username = scanner.nextLine();
        System.out.print("Enter password: ");
        String password = scanner.nextLine();
        Player player = players.get(username);
        if (player != null && player.checkPassword(password)) {
            System.out.println("Login successful. Welcome, " + username + "!");
            lobbyMenu(player);
        } else {
            System.out.println("Invalid credentials.");
        }
    }

    private void lobbyMenu(Player player) {
        while (true) {
            System.out.println("\nLobby Menu for " + player.getUsername());
            System.out.println("1. View Current Lobby\n2. Chat\n3. Leave Lobby\n4. Back to Main");
            System.out.print("Choose: ");
            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    viewCurrentLobby(player);
                    break;
                case 2:
                    chat(player);
                    break;
                case 3:
                    leaveLobby(player);
                    return;
                case 4:
                    return;
                default:
                    System.out.println("Invalid option.");
            }
        }
    }

    private void viewCurrentLobby(Player player) {
        for (Lobby lobby : lobbies) {
            if (lobby.getPlayers().contains(player)) {
                System.out.println("Current Lobby: " + lobby.getName());
                System.out.println("Members: " + lobby.getPlayers());
                if (lobby.isFull()) {
                    lobby.startGame();
                    System.out.println("Game started!");
                }
                return;
            }
        }
        System.out.println("Not in any lobby.");
    }

    private void chat(Player player) {
        for (Lobby lobby : lobbies) {
            if (lobby.getPlayers().contains(player)) {
                System.out.println("Chat in " + lobby.getName() + ":");
                for (String msg : lobby.getChatMessages()) {
                    System.out.println(msg);
                }
                System.out.print("Enter message: ");
                String message = scanner.nextLine();
                lobby.addChatMessage(player.getUsername() + ": " + message);
                return;
            }
        }
        System.out.println("Not in any lobby.");
    }

    private void leaveLobby(Player player) {
        for (Lobby lobby : lobbies) {
            if (lobby.getPlayers().contains(player)) {
                lobby.leave(player);
                System.out.println("Left lobby: " + lobby.getName());
                return;
            }
        }
        System.out.println("Not in any lobby.");
    }

    private void createLobby() {
        System.out.print("Enter lobby name: ");
        String name = scanner.nextLine();
        System.out.print("Enter max players: ");
        int maxPlayers = 0;
        try {
            maxPlayers = scanner.nextInt();
            scanner.nextLine();
        } catch (InputMismatchException e) {
            System.out.println("Invalid input. Please enter a number.");
            scanner.nextLine(); // consume invalid input
            return;
        }
        lobbies.add(new Lobby(name, maxPlayers));
        System.out.println("Lobby created: " + name);
    }

    private void joinLobby() {
        System.out.print("Enter lobby name: ");
        String name = scanner.nextLine();
        for (Lobby lobby : lobbies) {
            if (lobby.getName().equals(name)) {
                System.out.print("Enter your username: ");
                String username = scanner.nextLine();
                Player player = players.get(username);
                if (player != null && lobby.join(player)) {
                    System.out.println("Joined lobby: " + name);
                } else {
                    System.out.println("Cannot join lobby.");
                }
                return;
            }
        }
        System.out.println("Lobby not found.");
    }

    private void viewLobbies() {
        if (lobbies.isEmpty()) {
            System.out.println("No lobbies available.");
        } else {
            for (Lobby lobby : lobbies) {
                System.out.println(lobby);
            }
        }
    }

    private void quickMatch() {
        System.out.print("Enter your username: ");
        String username = scanner.nextLine();
        Player player = players.get(username);
        if (player != null) {
            Lobby lobby = matchmaking.quickJoin(player);
            if (lobby != null) {
                System.out.println("Joined lobby: " + lobby.getName());
            } else {
                System.out.println("No available lobbies.");
            }
        } else {
            System.out.println("Player not found.");
        }
    }
}
