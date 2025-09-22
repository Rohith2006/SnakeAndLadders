package factory;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import src.Board;
import src.Cell;
import src.GameConfig;

public class BoardFactory {
    
    public static Board createStandardBoard() {
        return createBoard(GameConfig.DEFAULT_BOARD_SIZE, 
                          GameConfig.DEFAULT_STARTING_CELL, 
                          GameConfig.DEFAULT_WINNING_CELL,
                          GameConfig.getDefaultSnakes(),
                          GameConfig.getDefaultLadders());
    }
    
    public static Board createCustomBoard(int boardSize, int startingCell, int winningCell,
                                        Map<Integer, Integer> snakes, Map<Integer, Integer> ladders) {
        if (boardSize <= 0) {
            throw new IllegalArgumentException("Board size must be positive");
        }
        if (startingCell < 1 || startingCell > boardSize) {
            throw new IllegalArgumentException("Starting cell must be between 1 and " + boardSize);
        }
        if (winningCell < 1 || winningCell > boardSize) {
            throw new IllegalArgumentException("Winning cell must be between 1 and " + boardSize);
        }
        return createBoard(boardSize, startingCell, winningCell, snakes, ladders);
    }
    
    private static Board createBoard(int boardSize, int startingCell, int winningCell,
                                   Map<Integer, Integer> snakes, Map<Integer, Integer> ladders) {
        List<Cell> cells = createCells(boardSize);
        Board board = new Board(cells, startingCell, winningCell, 
                              GameConfig.MIN_PLAYERS, GameConfig.MAX_PLAYERS);
        
        if (snakes != null) {
            board.setSnakes(snakes);
        }
        if (ladders != null) {
            board.setLadders(ladders);
        }
        
        return board;
    }
    
    private static List<Cell> createCells(int boardSize) {
        List<Cell> cells = new ArrayList<>();
        for (int i = 1; i <= boardSize; i++) {
            cells.add(new Cell(i));
        }
        return cells;
    }
}