package src;
public interface Player {

    String getName();

    int getPosition();
    void setPosition(int end);

    void makeMove(Board board, Dice dice);
}
