package gameproject.game;

public abstract class Game {
    protected String gameName;

    public Game(String gameName) {
        this.gameName = gameName;
    }

    public void printGameInfo() {
        System.out.println("Oyun: " + gameName);
    }

    public abstract void play();
}