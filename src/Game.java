package src;
import java.util.ArrayList;
import java.util.List;

import factory.BoardFactory;

public class Game {
    private Board board;
    private List<Player> players;
    private Dice dice;
    private int currentPlayerIndex;
    private boolean gameFinished;

    public Game(Board board, Dice dice) {
        if (board == null) throw new IllegalArgumentException("Board cannot be null");
        if (dice == null) throw new IllegalArgumentException("Dice cannot be null");
        
        this.board = board;
        this.dice = dice;
        this.players = new ArrayList<>();
        this.currentPlayerIndex = 0;
        this.gameFinished = false;
    }

    public Game() {
        this(BoardFactory.createStandardBoard(), 
             new Dice(GameConfig.DEFAULT_DICE_MIN, GameConfig.DEFAULT_DICE_MAX));
    }

    public void addPlayer(Player player) {
        if (player == null) {
            throw new IllegalArgumentException("Player cannot be null");
        }
        if (players.size() >= board.getMaxPlayers()) {
            throw new IllegalArgumentException("Cannot add more than " + board.getMaxPlayers() + " players");
        }
        if (!players.contains(player)) {
            players.add(player);
        }
    }

    public void removePlayer(Player player) {
        players.remove(player);
    }

    public void start() {
        if (players.size() < board.getMinPlayers()) {
            throw new IllegalArgumentException("Need at least " + board.getMinPlayers() + " players to start");
        }
        if (players.size() > board.getMaxPlayers()) {
            throw new IllegalArgumentException("Cannot have more than " + board.getMaxPlayers() + " players");
        }
        
        System.out.println("Game started with " + players.size() + " players!");
        board.printPathModifiers();
        
        while (!gameFinished) {
            processTurn();
        }
    }

    private void processTurn() {
        Player currentPlayer = players.get(currentPlayerIndex);
        
        currentPlayer.makeMove(board, dice);
        System.out.println(currentPlayer.getName() + GameConfig.POSITION_MSG + currentPlayer.getPosition());
        
        if (currentPlayer.getPosition() >= board.getWinningCell()) {
            System.out.println(currentPlayer.getName() + GameConfig.WINNER_MSG);
            gameFinished = true;
            return;
        }
        
        currentPlayerIndex = (currentPlayerIndex + 1) % players.size();
    }

    public Board getBoard() {
        return board;
    }

    public List<Player> getPlayers() {
        return new ArrayList<>(players);
    }

    public boolean isGameFinished() {
        return gameFinished;
    }

    public Player getCurrentPlayer() {
        if (players.isEmpty()) return null;
        return players.get(currentPlayerIndex);
    }
}