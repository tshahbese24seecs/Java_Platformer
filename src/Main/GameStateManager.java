package Main;

public class GameStateManager {
    private GameState currentState;

    public GameStateManager(GameState state) {
        this.currentState = state;
    }

    public GameState get() {
        return currentState;
    }

    public void set(GameState state) {
        this.currentState = state;
    }
}
