package src;
import java.util.HashMap;
import java.util.Map;

public class GameConfig {
    public static final int DEFAULT_BOARD_SIZE = 100;
    public static final int DEFAULT_STARTING_CELL = 1;
    public static final int DEFAULT_WINNING_CELL = 100;
    public static final int MIN_PLAYERS = 2;
    public static final int MAX_PLAYERS = 4;
    
    public static final int DEFAULT_DICE_MIN = 1;
    public static final int DEFAULT_DICE_MAX = 6;
    
    public static final String ROLL_DICE_MSG = ", press Enter to roll the dice...";
    public static final String POSITION_MSG = " is now at position ";
    public static final String WINNER_MSG = " wins!";
    public static final String LADDER_MSG = " climbed a ladder! Moved up to cell ";
    public static final String SNAKE_MSG = " got bitten by a snake! Moved down to cell ";
    public static final String CELL_OUT_OF_BOUNDS_MSG = "Cell number out of bounds";
    public static final String INVALID_SNAKE_MSG = "Start cell must be greater than end cell for a snake.";
    
    public static Map<Integer, Integer> getDefaultLadders() {
        Map<Integer, Integer> ladders = new HashMap<>();
        ladders.put(11, 26);
        ladders.put(20, 29);
        ladders.put(87, 94);
        ladders.put(28, 84);
        ladders.put(51, 67);
        return ladders;
    }
    
    public static Map<Integer, Integer> getDefaultSnakes() {
        Map<Integer, Integer> snakes = new HashMap<>();
        snakes.put(16, 6);
        snakes.put(47, 26); 
        snakes.put(49, 11);
        snakes.put(56, 53);
        snakes.put(62, 19);
        return snakes;
    }
}