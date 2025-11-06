package gaming;
import java.util.*;
import java.util.ArrayList;
import java.util.List;



public class Matchmaking {
    private List<Lobby> lobbies;
    private Random random;

    public Matchmaking(List<Lobby> lobbies) {
        this.lobbies = lobbies;
        this.random = new Random();
    }

    public Lobby quickJoin(Player player) {
        List<Lobby> availableLobbies = new ArrayList<>();
        for (Lobby lobby : lobbies) {
            if (!lobby.isFull() && !lobby.isInGame()) {
                availableLobbies.add(lobby);
            }
        }
        if (!availableLobbies.isEmpty()) {
            Lobby selectedLobby = availableLobbies.get(random.nextInt(availableLobbies.size()));
            selectedLobby.join(player);
            return selectedLobby;
        }
        return null;
    }
}
