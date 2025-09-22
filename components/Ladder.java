package components;

import src.GameConfig;
import src.PathModifier;
import src.Player;

public class Ladder implements PathModifier {
    private int start;
    private int end;

    public Ladder(int start, int end) {
        this.start = start;
        this.end = end;
    }

    public int getStart() {
        return start;
    }

    public int getEnd() {
        return end;
    }

    @Override
    public void applyEffect(Player player) {
        player.setPosition(end);
        System.out.println(player.getName() + GameConfig.LADDER_MSG + end);
    }
}
