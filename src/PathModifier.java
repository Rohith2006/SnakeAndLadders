package src;
public interface PathModifier {
    int getStart();
    int getEnd();
    void applyEffect(Player player);
}
