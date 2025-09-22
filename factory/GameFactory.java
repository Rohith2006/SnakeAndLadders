package factory;
import java.util.ArrayList;
import java.util.List;

import src.Board;
import src.Dice;
import src.Game;
import src.GameConfig;
import src.Player;

public class GameFactory {
    
    public static Game createStandardGame() {
        Board board = BoardFactory.createStandardBoard();
        Dice dice = new Dice(GameConfig.DEFAULT_DICE_MIN, GameConfig.DEFAULT_DICE_MAX);
        
        return new Game(board, dice);
    }
    
    public static Game createCustomGame(Board board, Dice dice) {
        if (board == null) {
            throw new IllegalArgumentException("Board cannot be null");
        }
        if (dice == null) {
            throw new IllegalArgumentException("Dice cannot be null");
        }
        
        return new Game(board, dice);
    }
    
    public static Game createGameWithPlayers(List<Player> players) {
        Game game = createStandardGame();
        
        if (players != null) {
            for (Player player : players) {
                game.addPlayer(player);
            }
        }
        
        return game;
    }
    
    public static Game createDemoGame() {
        List<Player> players = new ArrayList<>();
        players.add(PlayerFactory.createHumanPlayer("Alice"));
        players.add(PlayerFactory.createHumanPlayer("Bob"));
        
        return createGameWithPlayers(players);
    }
}