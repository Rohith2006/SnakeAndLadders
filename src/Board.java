package src;
import java.util.List;
import java.util.Map;

import components.Ladder;
import components.Snake;

public class Board {
    private List<Cell> cells;
    private int totalCells;
    private int winningCell;
    private int startingCell;
    private int maxPlayers;
    private int minPlayers;

    public Board(List<Cell> cells, int startingCell, int winningCell, int minPlayers, int maxPlayers) {
        this.cells = cells;
        this.totalCells = cells.size();
        this.startingCell = startingCell;
        this.winningCell = winningCell;
        this.minPlayers = minPlayers;
        this.maxPlayers = maxPlayers;
    }
    public List<Cell> getCells() {
        return cells;
    }
    public int getTotalCells() {
        return totalCells;
    }
    public int getWinningCell() {
        return winningCell;
    }
    public int getStartingCell() {
        return startingCell;
    }
    public int getMaxPlayers() {
        return maxPlayers;
    }
    public int getMinPlayers() {
        return minPlayers;
    }
    public Cell getCell(int cellNumber) {
        if (cellNumber < 1 || cellNumber > totalCells) {
            throw new IllegalArgumentException(GameConfig.CELL_OUT_OF_BOUNDS_MSG);
        }
        return cells.get(cellNumber - 1);
    }

    public void printPathModifiers() {
        for (Cell cell : cells) {
            List<PathModifier> modifiers = cell.getPathModifiers();
            if (!modifiers.isEmpty()) {
                System.out.print("Cell " + cell.getCellNumber() + ": ");
                for (PathModifier modifier : modifiers) {
                    if (modifier instanceof Snake) {
                        Snake snake = (Snake) modifier;
                        System.out.print("Snake to " + snake.getEnd() + " ");
                    } else if (modifier instanceof Ladder) {
                        Ladder ladder = (Ladder) modifier;
                        System.out.print("Ladder to " + ladder.getEnd() + " ");
                    }
                }
                System.out.println();
            }
        }
    }
    public void setLadders(Map<Integer, Integer> laddersCellNumbers) {
        for (Map.Entry<Integer, Integer> entry : laddersCellNumbers.entrySet()) {
            int start = entry.getKey();
            int end = entry.getValue();
            Cell cell = getCell(start);
            cell.addPathModifier(new Ladder(start, end));
        }
    }
    public void setSnakes(Map<Integer, Integer> snakesCellNumbers) {
        for (Map.Entry<Integer, Integer> entry : snakesCellNumbers.entrySet()) {
            int start = entry.getKey();
            int end = entry.getValue();
            Cell cell = getCell(start);
            cell.addPathModifier(new Snake(start, end));
        }
    }
    public int getSize() {
        return cells.size();
    }
    public List<PathModifier> getPathModifiersAt(int currentCell) {
        Cell cell = getCell(currentCell);
        return cell.getPathModifiers();
    }
}
