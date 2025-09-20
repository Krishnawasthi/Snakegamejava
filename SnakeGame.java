import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.Random;

public class SnakeGame extends JPanel implements ActionListener, KeyListener {
    private static final int GRID_SIZE = 20;
    private static final int TILE_SIZE = 25;
    private static final int SCREEN_SIZE = GRID_SIZE * TILE_SIZE;

    private ArrayList<Point> snake;
    private Point food;
    private char direction = 'R';
    private boolean running = false;
    private Timer timer;
    private Random random;

    public SnakeGame() {
        setPreferredSize(new Dimension(SCREEN_SIZE, SCREEN_SIZE));
        setBackground(Color.BLACK);
        setFocusable(true);
        addKeyListener(this);

        random = new Random();
        startGame();
    }

    public void startGame() {
        snake = new ArrayList<>();
        snake.add(new Point(5, 5));
        spawnFood();
        running = true;
        timer = new Timer(150, this); // Slower speed (150ms vs previous 100ms)
        timer.start();
    }

    public void spawnFood() {
        int x = random.nextInt(GRID_SIZE);
        int y = random.nextInt(GRID_SIZE);
        food = new Point(x, y);
    }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        if (running) {
            // Draw food (apple-like)
            g2d.setColor(new Color(200, 0, 0));
            g2d.fillOval(food.x * TILE_SIZE + 5, food.y * TILE_SIZE + 5, TILE_SIZE - 10, TILE_SIZE - 10);

            // Draw snake
            drawSnake(g2d);

            // Draw score
            g2d.setColor(Color.WHITE);
            g2d.drawString("Score: " + (snake.size() - 1), 10, 20);
        } else {
            gameOver(g2d);
        }
    }

    private void drawSnake(Graphics2D g2d) {
        for (int i = 0; i < snake.size(); i++) {
            Point p = snake.get(i);
            int x = p.x * TILE_SIZE;
            int y = p.y * TILE_SIZE;

            // Calculate segment size (tapers toward tail)
            int segmentSize = TILE_SIZE - (i * TILE_SIZE / (snake.size() * 2));
            segmentSize = Math.max(segmentSize, TILE_SIZE / 2); // Minimum size

            if (i == 0) { // Head
                // Draw head
                g2d.setColor(new Color(0, 100, 0));
                g2d.fillOval(x + 2, y + 2, segmentSize - 4, segmentSize - 4);

                // Draw eyes
                g2d.setColor(Color.YELLOW);
                int eyeSize = segmentSize / 4;
                switch (direction) {
                    case 'U':
                        g2d.fillOval(x + segmentSize/4, y + segmentSize/8, eyeSize, eyeSize);
                        g2d.fillOval(x + segmentSize/2, y + segmentSize/8, eyeSize, eyeSize);
                        break;
                    case 'D':
                        g2d.fillOval(x + segmentSize/4, y + segmentSize/2, eyeSize, eyeSize);
                        g2d.fillOval(x + segmentSize/2, y + segmentSize/2, eyeSize, eyeSize);
                        break;
                    case 'L':
                        g2d.fillOval(x + segmentSize/8, y + segmentSize/4, eyeSize, eyeSize);
                        g2d.fillOval(x + segmentSize/8, y + segmentSize/2, eyeSize, eyeSize);
                        break;
                    case 'R':
                        g2d.fillOval(x + segmentSize/2, y + segmentSize/4, eyeSize, eyeSize);
                        g2d.fillOval(x + segmentSize/2, y + segmentSize/2, eyeSize, eyeSize);
                        break;
                }
            } else { // Body
                // Draw body segment with scale pattern
                g2d.setColor(new Color(0, 150, 0));
                g2d.fillOval(x + TILE_SIZE/4, y + TILE_SIZE/4, segmentSize/2, segmentSize/2);

                // Draw scales
                g2d.setColor(new Color(0, 200, 0));
                g2d.drawOval(x + TILE_SIZE/4, y + TILE_SIZE/4, segmentSize/2, segmentSize/2);
            }
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (running) {
            move();
            checkCollision();
            checkFood();
            repaint();
        }
    }

    public void move() {
        Point head = new Point(snake.get(0));

        switch (direction) {
            case 'U': head.y--; break;
            case 'D': head.y++; break;
            case 'L': head.x--; break;
            case 'R': head.x++; break;
        }

        snake.add(0, head);
        if (!head.equals(food)) {
            snake.remove(snake.size() - 1);
        }
    }

    public void checkCollision() {
        Point head = snake.get(0);

        // Check wall collision
        if (head.x < 0 || head.x >= GRID_SIZE || head.y < 0 || head.y >= GRID_SIZE) {
            running = false;
            return;
        }

        // Check self collision
        for (int i = 1; i < snake.size(); i++) {
            if (head.equals(snake.get(i))) {
                running = false;
                return;
            }
        }
    }

    public void checkFood() {
        if (snake.get(0).equals(food)) {
            spawnFood();
        }
    }

    public void gameOver(Graphics g) {
        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial", Font.BOLD, 40));
        FontMetrics metrics = getFontMetrics(g.getFont());

        String msg = "Game Over";
        g.drawString(msg,
                (SCREEN_SIZE - metrics.stringWidth(msg)) / 2,
                SCREEN_SIZE / 2 - 20);

        String score = "Score: " + (snake.size() - 1);
        g.drawString(score,
                (SCREEN_SIZE - metrics.stringWidth(score)) / 2,
                SCREEN_SIZE / 2 + 20);
    }

    @Override
    public void keyPressed(KeyEvent e) {
        switch (e.getKeyCode()) {
            case KeyEvent.VK_UP:
                if (direction != 'D') direction = 'U';
                break;
            case KeyEvent.VK_DOWN:
                if (direction != 'U') direction = 'D';
                break;
            case KeyEvent.VK_LEFT:
                if (direction != 'R') direction = 'L';
                break;
            case KeyEvent.VK_RIGHT:
                if (direction != 'L') direction = 'R';
                break;
            case KeyEvent.VK_SPACE:
                if (!running) {
                    startGame();
                    repaint();
                }
                break;
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {}
    @Override
    public void keyTyped(KeyEvent e) {}

    public static void main(String[] args) {
        JFrame frame = new JFrame("Snake Game");
        SnakeGame game = new SnakeGame();

        frame.add(game);
        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}