package gaming;

import java.util.ArrayList;
import java.util.List;

public class Lobby {
    private String name;
    private int maxPlayers;
    private List<Player> players;
    private List<String> chatMessages;
    private boolean inGame;

    public Lobby(String name, int maxPlayers) {
        this.name = name;
        this.maxPlayers = maxPlayers;
        this.players = new ArrayList<>();
        this.chatMessages = new ArrayList<>();
        this.inGame = false;
    }

    public String getName() {
        return name;
    }

    public int getMaxPlayers() {
        return maxPlayers;
    }

    public List<Player> getPlayers() {
        return players;
    }

    public boolean isFull() {
        return players.size() >= maxPlayers;
    }

    public boolean join(Player player) {
        if (!isFull() && !players.contains(player)) {
            players.add(player);
            player.setStatus(Player.Status.IN_LOBBY);
            chatMessages.add(player.getUsername() + " joined the lobby.");
            return true;
        }
        return false;
    }

    public void leave(Player player) {
        if (players.remove(player)) {
            player.setStatus(Player.Status.ONLINE);
            chatMessages.add(player.getUsername() + " left the lobby.");
        }
    }

    public void addChatMessage(String message) {
        chatMessages.add(message);
    }

    public List<String> getChatMessages() {
        return chatMessages;
    }

    public void startGame() {
        if (isFull()) {
            inGame = true;
            for (Player player : players) {
                player.setStatus(Player.Status.IN_GAME);
            }
            chatMessages.add("Game started!");
        }
    }

    public boolean isInGame() {
        return inGame;
    }

    @Override
    public String toString() {
        return name + " (" + players.size() + "/" + maxPlayers + ")";
    }
}
