import factory.GameFactory;
import factory.PlayerFactory;
import src.Game;
import utils.InputManager;

public class Application {

    public static void main(String[] args) {
        try {
            // Game game = GameFactory.createDemoGame();
            Game game = GameFactory.createStandardGame();
            game.addPlayer(PlayerFactory.createHumanPlayer("Alice"));
            game.addPlayer(PlayerFactory.createBotPlayer("AI Bob"));

            game.start();
            
        } catch (Exception e) {
            System.err.println("Game error: " + e.getMessage());
        } finally {
            InputManager.getInstance().close();
        }
    }
}
