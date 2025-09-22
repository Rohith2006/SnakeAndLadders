package utils;
import java.util.Scanner;

public class InputManager {
    private static InputManager instance;
    private Scanner scanner;
    
    private InputManager() {
        this.scanner = new Scanner(System.in);
    }
    
    public static InputManager getInstance() {
        if (instance == null) {
            instance = new InputManager();
        }
        return instance;
    }
    
    public void waitForEnter() {
        scanner.nextLine();
    }
    
    public String readLine() {
        return scanner.nextLine();
    }
    
    public void close() {
        if (scanner != null) {
            scanner.close();
        }
    }
}