package components;
import java.util.List;

import src.Board;
import src.Dice;
import src.GameConfig;
import src.PathModifier;
import src.Player;
import utils.InputManager;

public class Human implements Player {
    private String name;
    private int currentCell;
    
    public Human(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Player name cannot be null or empty");
        }
        this.name = name.trim();
        this.currentCell = 0; 
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public void makeMove(Board board, Dice dice) {
        System.out.print(name + GameConfig.ROLL_DICE_MSG);
        InputManager.getInstance().waitForEnter();
        int roll = dice.roll();
        int newPosition = currentCell + roll;
        if (newPosition <= board.getSize()) {
            currentCell = newPosition;
            List<PathModifier> modifiers = board.getPathModifiersAt(currentCell);
            for (PathModifier modifier : modifiers) {
                modifier.applyEffect(this);
            }
        }
    }

    @Override
    public void setPosition(int end) {
        this.currentCell = end;
    }

    @Override
    public int getPosition() {
        return currentCell;
    }
}
