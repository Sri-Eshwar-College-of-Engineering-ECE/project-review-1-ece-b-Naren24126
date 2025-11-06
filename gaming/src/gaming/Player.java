package gaming;

public class Player {
    private String username;
    private String password;
    private Status status;

    public enum Status {
        ONLINE, IN_LOBBY, IN_GAME
    }

    public Player(String username, String password) {
        this.username = username;
        this.password = password;
        this.status = Status.ONLINE;
    }

    public String getUsername() {
        return username;
    }

    public boolean checkPassword(String password) {
        return this.password.equals(password);
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return username + " (" + status + ")";
    }
}
