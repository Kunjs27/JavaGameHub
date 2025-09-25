import javax.swing.*;

public class App {
    public static void main(String[] args) throws Exception {
        int boardWidth = 600;
        int boardHeight = boardWidth;
        JFrame frame = new JFrame("The Snake Game");
        frame.setSize(boardWidth, boardHeight);
        frame.setLocationRelativeTo(null); // Places the frame in the center
        frame.setResizable(false);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        SnakeGame snakeGame = new SnakeGame(boardWidth, boardHeight);
        frame.add(snakeGame);
        frame.pack(); 
        frame.setVisible(true); // Make the frame visible after all components are added
        snakeGame.requestFocus(); // Now the snake will be listening for key events
    }
}
