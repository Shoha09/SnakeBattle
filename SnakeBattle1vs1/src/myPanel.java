import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Random;

// about the project
// MY FIRST GAME ABOUT SNAKE BATTLE WHERE 2 PLAYER CAN PLAY AGAINST EACH OTHER

public class myPanel extends JPanel implements ActionListener {

    Random rand;
    Timer timer;

    int delay = 150;
    boolean gameRunning;

    int gamePanelWidth = 1500;
    int gamePanelHeight = 750;

    boolean snake1BitedSnake2 = false;
    boolean snake2BitedSnake1 = false;
    boolean snake1BitedItself = false;
    boolean snake2BitedItself = false;
    boolean snake1BitedWall = false;
    boolean snake2BitedWall = false;
    boolean theyBitedEachHeads = false;

    int snakesBodyDiameter = 25;
    int snakesGameUnits = (gamePanelWidth * gamePanelHeight) / snakesBodyDiameter;

    String snake1SkinColorString = "yellow";
    Color snake1SkinColor = new Color(0, 255, 255);
    int snake1bodyParts = 6;
    int[] snake1bodyX = new int[snakesGameUnits];
    int[] snake1bodyY = new int[snakesGameUnits];

    String snake2SkinColorString = "blue";
    Color snake2SkinColor = new Color(0, 0, 255);
    int snake2bodyParts = 6;
    int[] snake2bodyX = new int[snakesGameUnits];
    int[] snake2bodyY = new int[snakesGameUnits];

    int appleX;
    int appleY;

    int magicalAppleX;
    int magicalAppleY;

    int magicalAppleChastota = 2;

    char snake1direction = 'R';
    char snake2direction = 'l';


    myPanel() {
        rand = new Random();

        snake1bodyX[0] = 0;
        snake1bodyY[0] = 0;

        snake2bodyX[0] = gamePanelWidth - snakesBodyDiameter;
        snake2bodyY[0] = gamePanelHeight - snakesBodyDiameter;

        this.setPreferredSize(new Dimension(gamePanelWidth, gamePanelHeight));
        this.addKeyListener(new myKeyAdapter1());
        this.addKeyListener(new myKeyAdapter2());
        this.setBackground(Color.black);
        this.setFocusable(true);

        startGame();
    }

    public void startGame() {
        timer = new Timer(delay, this);
        timer.start();
        spawnApples();
        gameRunning = true;
    }

    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        draw(g);
    }

    public void draw(Graphics g) {
         if(gameRunning) {
             for (int i = 0; i < gamePanelWidth + gamePanelHeight / snakesBodyDiameter; i++) {
                 g.drawLine(i * snakesBodyDiameter, 0, i * snakesBodyDiameter, gamePanelHeight);
                 g.drawLine(0, i * snakesBodyDiameter, gamePanelWidth, i * snakesBodyDiameter);
             }

            g.setColor(Color.red);
            g.fillOval(appleX, appleY, snakesBodyDiameter, snakesBodyDiameter);

            if(magicalAppleChastota == 0) {
                g.setColor(new Color(rand.nextInt(255), rand.nextInt(255), rand.nextInt(255)));
                g.fillOval(magicalAppleX, magicalAppleY, snakesBodyDiameter, snakesBodyDiameter);
            }

            boolean snake1skinColorChage = false;
            for (int i = 0; i < snake1bodyParts; i++) {
                if(snake1skinColorChage) {
                    g.setColor(snake1SkinColor);
                    g.fillRect(snake1bodyX[i], snake1bodyY[i], snakesBodyDiameter, snakesBodyDiameter);
                    snake1skinColorChage = false;
                }else {
                    g.setColor(snake1SkinColor.darker());
                    g.fillRect(snake1bodyX[i], snake1bodyY[i], snakesBodyDiameter, snakesBodyDiameter);
                    snake1skinColorChage = true;
                }
            }

             boolean snake2skinColorChange = false;
             for (int i = 0; i < snake2bodyParts; i++) {
                 if(snake2skinColorChange) {
                     g.setColor(snake2SkinColor);
                     g.fillRect(snake2bodyX[i], snake2bodyY[i], snakesBodyDiameter, snakesBodyDiameter);
                     snake2skinColorChange = false;
                 }else {
                     g.setColor(snake2SkinColor.darker());
                     g.fillRect(snake2bodyX[i], snake2bodyY[i], snakesBodyDiameter, snakesBodyDiameter);
                     snake2skinColorChange = true;
                 }
             }

             g.setColor(snake1SkinColor);
             g.setFont(new Font("Ink Free",Font.BOLD, 40));
             g.drawString("snake1 body length: "+snake1bodyParts, 0, gamePanelHeight - 5);

             g.setColor(snake2SkinColor);
             g.setFont(new Font("Ink Free",Font.BOLD, 40));
             FontMetrics metricsSnake2 = getFontMetrics(g.getFont());
             g.drawString("snake2 body length: "+snake2bodyParts, gamePanelWidth - metricsSnake2.stringWidth("snake2 Score: "+snake1bodyParts), 30);
        }else {
            gameEnd(g);
        }
    }

    public void spawnApples() {
        appleX = rand.nextInt((gamePanelWidth / snakesBodyDiameter)) * snakesBodyDiameter;
        appleY = rand.nextInt((gamePanelHeight / snakesBodyDiameter)) * snakesBodyDiameter;

        magicalAppleX = rand.nextInt((gamePanelWidth / snakesBodyDiameter)) * snakesBodyDiameter;
        magicalAppleY = rand.nextInt((gamePanelHeight / snakesBodyDiameter)) * snakesBodyDiameter;

        if(magicalAppleChastota == 0) {
            magicalAppleChastota = 2;
            for(int i = 0; i < snake1bodyParts; i++) {
                if(magicalAppleX == snake1bodyX[i] && magicalAppleY == snake1bodyY[i]) {
                    spawnApples();
                    break;
                }
            }

            for(int i = 0; i < snake2bodyParts; i++) {
                if(magicalAppleX == snake2bodyX[i] && magicalAppleY == snake2bodyY[i]) {
                    spawnApples();
                    break;
                }
            }
        }

        for(int i = 0; i < snake1bodyParts; i++) {
            if(appleX == snake1bodyX[i] && appleY == snake1bodyY[i]) {
                spawnApples();
                break;
            }
        }

        for(int i = 0; i < snake2bodyParts; i++) {
            if(appleX == snake2bodyX[i] && appleY == snake2bodyY[i]) {
               spawnApples();
               break;
            }
        }
    }

    public void move() {
        for(int i = snake1bodyParts; i > 0; i--) {
            snake1bodyX[i] = snake1bodyX[i - 1];
            snake1bodyY[i] = snake1bodyY[i - 1];
        }
        for(int i = snake2bodyParts; i > 0; i--) {
            snake2bodyX[i] = snake2bodyX[i - 1];
            snake2bodyY[i] = snake2bodyY[i - 1];
        }

        switch (snake1direction) {
            case 'L':
                snake1bodyX[0] -= snakesBodyDiameter;
                break;
            case 'R':
                snake1bodyX[0] += snakesBodyDiameter;
                break;
            case 'U':
                snake1bodyY[0] -= snakesBodyDiameter;
                break;
            case 'D':
                snake1bodyY[0] += snakesBodyDiameter;
                break;
        }
        switch (snake2direction) {
            case 'l':
                snake2bodyX[0] -= snakesBodyDiameter;
                break;
            case 'r':
                snake2bodyX[0] += snakesBodyDiameter;
                break;
            case 'u':
                snake2bodyY[0] -= snakesBodyDiameter;
                break;
            case 'd':
                snake2bodyY[0] += snakesBodyDiameter;
                break;
        }
    }

    public void checkApples() {
        if(snake1bodyX[0] == appleX && snake1bodyY[0] == appleY) {
            spawnApples();
            snake1bodyParts++;
            magicalAppleChastota--;
        }
        if(snake2bodyX[0] == appleX && snake2bodyY[0] == appleY) {
            spawnApples();
            snake2bodyParts++;
            magicalAppleChastota--;
        }

        if(snake1bodyX[0] == magicalAppleX && snake1bodyY[0] == magicalAppleY) {
            spawnApples();
            snake1bodyParts += 3;
            magicalAppleChastota--;
        }
        if(snake2bodyX[0] == magicalAppleX && snake2bodyY[0] == magicalAppleY) {
            spawnApples();
            snake2bodyParts += 3;
            magicalAppleChastota--;
        }
    }

    public void checkCollisions() {

        if(snake1bodyX[0] == snake2bodyX[0] && snake1bodyY[0] == snake2bodyY[0]) {
            gameRunning = false;
            theyBitedEachHeads = true;
        }else if(snake1bodyX[1] == snake2bodyX[1] && snake1bodyY[1] == snake2bodyY[1]) {
            gameRunning = false;
            theyBitedEachHeads = true;
        }

        for (int i = 2; i < snake2bodyParts; i++) {
            if (snake1bodyX[0] == snake2bodyX[i] && snake1bodyY[0] == snake2bodyY[i]) {
                gameRunning = false;
                snake1BitedSnake2 = true;
                break;
            }
        }
        for (int i = 2; i < snake1bodyParts; i++) {
            if (snake2bodyX[0] == snake1bodyX[i] && snake2bodyY[0] == snake1bodyY[i]) {
                gameRunning = false;
                snake2BitedSnake1 = true;
                break;
            }
        }

        for(int i = snake1bodyParts; i > 0; i--) {
            if (snake1bodyX[0] == snake1bodyX[i] && snake1bodyY[0] == snake1bodyY[i]) {
                gameRunning = false;
                snake1BitedItself = true;
                break;
            }
        }
        if(snake1bodyX[0] < 0 || snake1bodyX[0] > gamePanelWidth || snake1bodyY[0] < 0 || snake1bodyY[0] > gamePanelHeight) {
            gameRunning = false;
            snake1BitedWall = true;
        }
        if(!gameRunning) {
            timer.stop();
        }

        for(int i = snake2bodyParts; i > 0; i--) {
            if (snake2bodyX[0] == snake2bodyX[i] && snake2bodyY[0] == snake2bodyY[i]) {
                gameRunning = false;
                snake2BitedItself = true;
                break;
            }
        }
        if(snake2bodyX[0] < 0 || snake2bodyX[0] > gamePanelWidth || snake2bodyY[0] < 0 || snake2bodyY[0] > gamePanelHeight) {
            gameRunning = false;
            snake2BitedWall = true;
        }
        if(!gameRunning) {
            timer.stop();
        }

    }

    public void gameEnd(Graphics g) {
        this.setBackground(Color.GREEN);
        g.setColor(Color.yellow);
        g.setFont( new Font("berlin sans fb",Font.BOLD, 20));
        FontMetrics metrics2 = getFontMetrics(g.getFont());

        if(theyBitedEachHeads) {
            g.drawString(snake2SkinColorString + "Snake and " + snake1SkinColorString + "Snake bited each-other", (gamePanelWidth - metrics2.stringWidth(snake2SkinColorString + "Snake and " + snake1SkinColorString + "Snake bited each-other"))/2, gamePanelHeight/3);
            g.drawString("and both died", (gamePanelWidth - metrics2.stringWidth("and both died"))/2, gamePanelHeight/2);
            g.drawString("DRAW!", (gamePanelWidth - metrics2.stringWidth("Draw!"))/2, gamePanelHeight / 4);
        }else if(snake1BitedSnake2) {
            g.drawString(snake1SkinColorString + "Snake WON " + snake2SkinColorString + "Snake by biting his skin!", (gamePanelWidth - metrics2.stringWidth(snake2SkinColorString + "Snake won " + snake1SkinColorString + "Snake by biting his skin"))/2, gamePanelHeight/2);
        }else if(snake2BitedSnake1) {
            g.drawString(snake2SkinColorString + "Snake WON " + snake1SkinColorString +"Snake by biting his skin!", (gamePanelWidth - metrics2.stringWidth(snake1SkinColorString + "Snake won blueSnake by biting his skin"))/2, gamePanelHeight/2);
        }else if(snake1BitedItself) {
            g.drawString(snake1SkinColorString + "Snake bited and killed itself", (gamePanelWidth - metrics2.stringWidth(snake2SkinColorString + "Snake bited and killed itself"))/2, gamePanelHeight/2);
            g.drawString(snake2SkinColorString + "Snake WON!", (gamePanelWidth - metrics2.stringWidth(snake1SkinColorString + "Snake WON!"))/2, gamePanelHeight / 4);
        }else if(snake2BitedItself) {
            g.drawString(snake2SkinColorString + "Snake bited and killed itself", (gamePanelWidth - metrics2.stringWidth(snake1SkinColorString + "Snake bited and killed itself"))/2, gamePanelHeight/2);
            g.drawString(snake1SkinColorString + "Snake WON!", (gamePanelWidth - metrics2.stringWidth(snake1SkinColorString + "Snake WON!"))/2, gamePanelHeight / 4);
        }else if(snake1BitedWall) {
            g.drawString(snake1SkinColorString + "Snake collapsed wall and died", (gamePanelWidth - metrics2.stringWidth(snake2SkinColorString + "Snake collapsed wall and died"))/2, gamePanelHeight/2);
            g.drawString(snake2SkinColorString + "Snake WON!", (gamePanelWidth - metrics2.stringWidth(snake1SkinColorString + "Snake WON!"))/2, gamePanelHeight / 4);
        }else if(snake2BitedWall) {
            g.drawString(snake2SkinColorString + "Snake collapsed wall and died", (gamePanelWidth - metrics2.stringWidth(snake1SkinColorString + "Snake collapsed wall and died"))/2, gamePanelHeight/2);
            g.drawString(snake1SkinColorString + "Snake WON!", (gamePanelWidth - metrics2.stringWidth(snake1SkinColorString + "Snake WON!"))/2, gamePanelHeight / 4);
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if(gameRunning) {
            move();
            checkCollisions();
            checkApples();
        }
        repaint();
    }

    public class myKeyAdapter1 extends KeyAdapter {
        @Override
        public void keyPressed(KeyEvent e) {
            switch (e.getKeyCode()) {
                case KeyEvent.VK_W:
                    if(snake1direction != 'D') {
                        snake1direction = 'U';
                    }
                    break;
                case KeyEvent.VK_A:
                    if(snake1direction != 'R') {
                        snake1direction = 'L';
                    }
                    break;
                case KeyEvent.VK_S:
                    if(snake1direction != 'U') {
                        snake1direction = 'D';
                    }
                    break;
                case KeyEvent.VK_D:
                    if(snake1direction != 'L') {
                        snake1direction = 'R';
                    }
                    break;
            }
        }
    }

    public class myKeyAdapter2 extends KeyAdapter {
        @Override
        public void keyPressed(KeyEvent e) {
            switch (e.getKeyCode()) {
                case KeyEvent.VK_LEFT:
                    if(snake2direction != 'r') {
                        snake2direction = 'l';
                    }
                    break;
                case KeyEvent.VK_RIGHT:
                    if(snake2direction != 'l') {
                        snake2direction = 'r';
                    }
                    break;
                case KeyEvent.VK_UP:
                    if(snake2direction != 'd') {
                        snake2direction = 'u';
                    }
                    break;
                case KeyEvent.VK_DOWN:
                    if(snake2direction != 'u') {
                        snake2direction = 'd';
                    }
                    break;
            }
        }
    }

}
