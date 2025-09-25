import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;

public class GameLauncher implements ActionListener {

    JFrame frame;
    JButton snakeGameButton, flappyBirdButton, ticTacToeButton;

    public GameLauncher() {
        // Setup the frame
        frame = new JFrame("Game Launcher");
        frame.setSize(400, 300);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new GridLayout(3, 1));

        // Snake Game Button
        snakeGameButton = new JButton("Play Snake Game");
        snakeGameButton.addActionListener(this);
        frame.add(snakeGameButton);

        // Flappy Bird Button
        flappyBirdButton = new JButton("Play Flappy Bird");
        flappyBirdButton.addActionListener(this);
        frame.add(flappyBirdButton);

        // Tic Tac Toe Button
        ticTacToeButton = new JButton("Play Tic Tac Toe");
        ticTacToeButton.addActionListener(this);
        frame.add(ticTacToeButton);

        // Set frame visibility
        frame.setLocationRelativeTo(null); // Center on screen
        frame.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == snakeGameButton) {
            // Start Snake Game
            new Thread(() -> {
                try {
                    App.main(null);
                } catch (Exception e1) {
                    // TODO Auto-generated catch block
                    e1.printStackTrace();
                } // Launch Snake Game
            }).start();
        } else if (e.getSource() == flappyBirdButton) {
            // Start Flappy Bird
            new Thread(() -> {
                try {
                    Main flappyBirdApp = new Main();
                    flappyBirdApp.main(null);  
                } catch (Exception ex) {
                    ex.printStackTrace();
                }
            }).start(); // Start game in a separate thread
        } else if (e.getSource() == ticTacToeButton) {
            // Start Tic Tac Toe
            new TicTacToe(); 
        }
    }

    public static void main(String[] args) {
        // Launch the Game Launcher
        new GameLauncher();
    }
}
