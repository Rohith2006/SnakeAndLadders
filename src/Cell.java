package src;
import java.util.ArrayList;
import java.util.List;

public class Cell {
    private int cellNumber;
    private List<PathModifier> pathModifiers;


    public Cell(int cellNumber) {
        this.cellNumber = cellNumber;
        this.pathModifiers = new ArrayList<>();
    }

   public List<PathModifier> getPathModifiers() {
       return pathModifiers;
   }

   public void addPathModifier(PathModifier modifier) {
       pathModifiers.add(modifier);
   }

   public String getCellNumber() {
       return String.valueOf(cellNumber);
   }
}
