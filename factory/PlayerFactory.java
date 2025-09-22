package factory;
import components.Bot;
import components.Human;
import src.Player;

public class PlayerFactory {
    
    public enum PlayerType {
        HUMAN, BOT
    }
    
    public static Player createPlayer(PlayerType type, String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Player name cannot be null or empty");
        }
        
        switch (type) {
            case HUMAN:
                return new Human(name);
            case BOT:
                return new Bot(name);
            default:
                throw new IllegalArgumentException("Unknown player type: " + type);
        }
    }
    
    public static Player createHumanPlayer(String name) {
        return createPlayer(PlayerType.HUMAN, name);
    }
    
    public static Player createBotPlayer(String name) {
        return createPlayer(PlayerType.BOT, name);
    }
}