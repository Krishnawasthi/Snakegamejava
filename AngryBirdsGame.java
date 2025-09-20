import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

public class AngryBirdsGame extends JPanel implements ActionListener, MouseListener, MouseMotionListener {
    private Timer timer;
    private Bird bird;
    private Target pig;
    private boolean isDragging = false;
    private Point slingshotPos = new Point(100, 400);
    private ArrayList<Point> trajectory = new ArrayList<>();

    public AngryBirdsGame() {
        setPreferredSize(new Dimension(800, 600));
        setBackground(Color.CYAN);
        timer = new Timer(16, this); // ~60 FPS
        bird = new Bird(slingshotPos.x, slingshotPos.y);
        pig = new Target(600, 450);
        addMouseListener(this);
        addMouseMotionListener(this);
        timer.start();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        drawSlingshot(g);
        bird.draw(g);
        pig.draw(g);
        drawTrajectory(g);
    }

    private void drawSlingshot(Graphics g) {
        g.setColor(Color.BLACK);
        g.drawLine(slingshotPos.x - 20, slingshotPos.y + 20, slingshotPos.x, slingshotPos.y);
        g.drawLine(slingshotPos.x + 20, slingshotPos.y + 20, slingshotPos.x, slingshotPos.y);
    }

    private void drawTrajectory(Graphics g) {
        g.setColor(Color.GRAY);
        for (Point p : trajectory) {
            g.fillOval(p.x, p.y, 2, 2);
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (bird.isFlying) {
            bird.update();
            trajectory.add(new Point((int) bird.x, (int) bird.y));
            checkCollision();
        }
        repaint();
    }

    private void checkCollision() {
        Rectangle birdBounds = new Rectangle((int) bird.x, (int) bird.y, 20, 20);
        Rectangle pigBounds = new Rectangle((int) pig.x, (int) pig.y, 30, 30);
        if (birdBounds.intersects(pigBounds)) {
            pig.isHit = true;
            bird.isFlying = false;
            JOptionPane.showMessageDialog(this, "Pig Hit! Game Over!");
            timer.stop();
        }
    }

    @Override
    public void mousePressed(MouseEvent e) {
        if (!bird.isFlying && bird.contains(e.getPoint())) {
            isDragging = true;
        }
    }

    @Override
    public void mouseDragged(MouseEvent e) {
        if (isDragging) {
            bird.x = e.getX();
            bird.y = e.getY();
            // Limit dragging range
            double dx = bird.x - slingshotPos.x;
            double dy = bird.y - slingshotPos.y;
            double dist = Math.sqrt(dx * dx + dy * dy);
            if (dist > 50) {
                double angle = Math.atan2(dy, dx);
                bird.x = slingshotPos.x + Math.cos(angle) * 50;
                bird.y = slingshotPos.y + Math.sin(angle) * 50;
            }
            repaint();
        }
    }

    @Override
    public void mouseReleased(MouseEvent e) {
        if (isDragging) {
            isDragging = false;
            bird.launch(slingshotPos.x - bird.x, slingshotPos.y - bird.y);
            trajectory.clear();
        }
    }

    @Override public void mouseClicked(MouseEvent e) {}
    @Override public void mouseEntered(MouseEvent e) {}
    @Override public void mouseExited(MouseEvent e) {}
    @Override public void mouseMoved(MouseEvent e) {}

    public static void main(String[] args) {
        JFrame frame = new JFrame("Angry Birds");
        AngryBirdsGame game = new AngryBirdsGame();
        frame.add(game);
        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}

class Bird {
    double x, y;
    double vx, vy;
    boolean isFlying = false;
    private static final double GRAVITY = 0.5;

    public Bird(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public void draw(Graphics g) {
        g.setColor(Color.RED);
        g.fillOval((int) x - 10, (int) y - 10, 20, 20);
    }

    public void update() {
        x += vx;
        y += vy;
        vy += GRAVITY;
        if (y > 600) isFlying = false; // Ground collision
    }

    public void launch(double dx, double dy) {
        vx = dx * 0.2; // Scale for realistic speed
        vy = dy * 0.2;
        isFlying = true;
    }

    public boolean contains(Point p) {
        return Math.sqrt(Math.pow(p.x - x, 2) + Math.pow(p.y - y, 2)) < 10;
    }
}

class Target {
    double x, y;
    boolean isHit = false;

    public Target(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public void draw(Graphics g) {
        if (!isHit) {
            g.setColor(Color.GREEN);
            g.fillOval((int) x - 15, (int) y - 15, 30, 30);
        }
    }
}