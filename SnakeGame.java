import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.Random;
import javax.swing.*;
//game loop to constantly redraw the frames


public class SnakeGame extends JPanel implements ActionListener, KeyListener{
    //class to keep track x and y possitions of tile (25 by 25 px) used to move the snake
    private class Tile{
        int x;
        int y;
        Tile(int x, int y) {
            this.x = x;
            this.y = y; 
    }
}
    int boardWidth;
    int boardHeight;
    int tileSize = 25;
    //snake 
    Tile snakeHead;
    ArrayList<Tile> snakeBody;    
    

    //food
    Tile food;
    Random random; 

    //game logic
    Timer gameLoop;
    int velocityX;
    int velocityY;
    //gameover conditions
    boolean gameOver = false;
 


    //background
    Image backgroundImage;
    Image appleImage;
    //constucture
    SnakeGame(int boardWidth , int boardHeight){

     this.boardWidth = boardWidth;
     this.boardHeight = boardHeight;
     setPreferredSize(new Dimension(this.boardWidth, this.boardHeight));

     backgroundImage = new ImageIcon("D:\\kunj\\JAVA mini project\\bg_img.png").getImage();
     appleImage = new ImageIcon("D:\\kunj\\JAVA mini project\\apple_image.png").getImage(); // Load the apple image

     
     addKeyListener(this);
     setFocusable(true);  

     // default starting place of the snake
     snakeHead = new Tile(5,5);
     snakeBody = new ArrayList<Tile>();
     //food placing
     food = new Tile(10,10);
     random = new Random();
     placeFood();

     velocityX = 0;
     velocityY = 0;

     gameLoop = new Timer(100, this);
     gameLoop.start();
    }
    //used for drawing graphic g
    protected void paintComponent(Graphics g) {
    super.paintComponent(g);
    if (backgroundImage != null) {
        g.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), this);
    }
    draw(g);
    }
    public void draw(Graphics g){
        //grid lines
      /*  for(int i=0; i< boardWidth/tileSize; i++){
            g.drawLine(i*tileSize, 0, i*tileSize, boardHeight);//vertcal lines 
            g.drawLine(0, i*tileSize, boardWidth, i*tileSize);//horizontal lines
        } */

        //food
        int appleSize = tileSize ; // Set the apple size to twice the tile size
        g.drawImage(appleImage, food.x * tileSize, food.y * tileSize, appleSize, appleSize, this); // Use apple image with new size

    // Snake HEAD - Change color to your desired color (e.g., green)
    g.setColor(Color.GRAY); // Set the color for the snake head
    g.fillRect(snakeHead.x * tileSize, snakeHead.y * tileSize, tileSize, tileSize);

    // Snake BODY
    g.setColor(Color.BLUE); // Set the color for the snake body
    for (int i = 0; i < snakeBody.size(); i++) {
        Tile snakePart = snakeBody.get(i);
        g.fillRect(snakePart.x * tileSize, snakePart.y * tileSize, tileSize, tileSize);
    }

    // SCORES/TEXT 
    g.setFont(new Font("Arial", Font.BOLD, 16));
    if (gameOver) {
        g.setColor(Color.RED);
        g.drawString("Game Over: " + snakeBody.size(), tileSize - 16, tileSize);
    } else {
        g.setColor(Color.BLUE);
        g.drawString("Score: " + snakeBody.size(), tileSize - 16, tileSize);
    }
    String restartMessage = "Press 'R' to Restart";
        FontMetrics metrics = g.getFontMetrics(g.getFont());
        int x = boardWidth - metrics.stringWidth(restartMessage) - 10; // 10 pixels from the right
        int y = tileSize; // Top line
        g.drawString(restartMessage, x, y);
    }
     // to place the food at randow location
    public  void placeFood(){
    food.x = random.nextInt(boardWidth/tileSize); //600/25 = 24 so our random possition will be between 0 to 24
    food.y = random.nextInt(boardHeight/tileSize); 
    }
    public static void main(String[] args) {
    
}
//function to detect colition between the snake head and food
public  boolean  collision(Tile tile1, Tile tile2)
{
return tile1.x == tile2.x && tile1.y == tile2.y;
}

//MOVE FUNCTION 
    public void move(){
        //for eating food
        if(collision(snakeHead, food)){
            snakeBody.add(new Tile(food.x, food.y));
            placeFood();
        }
        //snake BODY MOVMENT (itrating backwards)
        for(int i = snakeBody.size()-1 ; i >= 0 ; i--){
            Tile snakePart = snakeBody.get(i);
            if(i == 0 ){
                snakePart.x = snakeHead.x;
                snakePart.y = snakeHead.y;
            }
            else{
                Tile prevsnakePart = snakeBody.get(i-1);
                snakePart.x = prevsnakePart.x;
                snakePart.y = prevsnakePart.y;
            }
        }
    

        //snake head
        //this is going to be called every 100 milliseconds and we are updating the x and y position of the snake
        snakeHead.x += velocityX; 
        snakeHead.y += velocityY;

        //gameover conditions 
        //1> snake coliding with its own body

        for(int i = 0; i < snakeBody.size(); i++){
            Tile snakePart = snakeBody.get(i);
        //if we collied with the snake head

          if(collision(snakeHead, snakePart)){
            gameOver = true;
          }

        }

        //2> snake coliding with the walls


        /*  tilesize < 0 ie is the x position passes the x wall; > boardwidth that means that the position passe the right wall;
         if .y< 0 that means it has snake has gone up pass the frame; if > boardHeight the snake has gone down pass the frame  */
        if (snakeHead.x * tileSize < 0 || snakeHead.x * tileSize > boardWidth ||
            snakeHead.y * tileSize < 0 || snakeHead.y * tileSize > boardHeight)
    {
    gameOver = true;
    }    
       
    
    }
    @Override
    public void actionPerformed(ActionEvent e) {
        if (gameOver) {
            gameLoop.stop(); // Stop the game loop
            return; // Exit the method if the game is over
        }
        
        move(); // Update the game state
        repaint(); // Redraw the game
    }
    public void keyPressed(KeyEvent e) {
        if (gameOver && e.getKeyCode() == KeyEvent.VK_R) {
            resetGame(); // Restart the game if 'R' is pressed
        } else {
            if (e.getKeyCode() == KeyEvent.VK_UP && velocityY != 1) {
                velocityX = 0;
                velocityY = -1;
            } else if (e.getKeyCode() == KeyEvent.VK_DOWN && velocityY != -1) {
                velocityX = 0;
                velocityY = 1;
            } else if (e.getKeyCode() == KeyEvent.VK_LEFT && velocityX != 1) {
                velocityX = -1;
                velocityY = 0;
            } else if (e.getKeyCode() == KeyEvent.VK_RIGHT && velocityX != -1) {
                velocityX = 1;
                velocityY = 0;
            }
        }
    }
    public void resetGame() {
        // Reset the snake's starting position
        snakeHead = new Tile(5, 5);
        snakeBody.clear(); // Clear the snake body
    
        // Reset food position
        placeFood();
    
        // Reset game variables
        velocityX = 0;
        velocityY = 0;
        gameOver = false;
    
        // Restart the game loop
        gameLoop.start();
    }


    //do not need  
    @Override
    public void keyTyped(KeyEvent e) {}
    @Override
    public void keyReleased(KeyEvent e) {}
}