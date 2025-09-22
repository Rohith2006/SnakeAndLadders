package components;

import src.GameConfig;
import src.PathModifier;
import src.Player;

public class Snake implements PathModifier {
    private int startCell;
    private int endCell;

    public Snake(int startCell, int endCell) {
        if (startCell <= endCell) {
            throw new IllegalArgumentException(GameConfig.INVALID_SNAKE_MSG);
        }
        this.startCell = startCell;
        this.endCell = endCell;
    }

    public int getStart() {
        return startCell;
    }

    public int getEnd() {
        return endCell;
    }

    @Override
    public void applyEffect(Player player) {
        player.setPosition(endCell);
        System.out.println(player.getName() + GameConfig.SNAKE_MSG + endCell);
    }
}
