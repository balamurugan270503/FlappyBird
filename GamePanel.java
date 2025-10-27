import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.List;
import javax.swing.*;

public class GamePanel extends JPanel {
    private final int WIDTH = 480, HEIGHT = 640;
    private Bird bird;
    private final List<Pipe> pipes = new ArrayList<>();
    private int score = 0;
    private boolean gameOver = false;
    private final Timer timer;
    private final ScoreDAO dao;

    public GamePanel(ScoreDAO dao) {
        this.dao = dao;
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setBackground(Color.cyan);
        bird = new Bird(120, HEIGHT / 2);
        pipes.add(new Pipe(WIDTH, HEIGHT));

        timer = new Timer(16, e -> gameLoop());
        setupControls();
    }

    private void setupControls() {
        getInputMap(WHEN_IN_FOCUSED_WINDOW).put(KeyStroke.getKeyStroke("SPACE"), "flap");
        getActionMap().put("flap", new AbstractAction() {
            public void actionPerformed(ActionEvent e) {
                if (!gameOver) bird.flap(); 
                else restart();
            }
        });
    }

    public void start() {
        timer.start();
    }

    private void gameLoop() {
        if (!gameOver) {
            bird.update();

            for (Pipe p : pipes) p.update();
            pipes.removeIf(Pipe::isOffScreen);

            if (pipes.isEmpty() || pipes.get(pipes.size() - 1).x < WIDTH - 220)
                pipes.add(new Pipe(WIDTH, HEIGHT));

            Rectangle birdRect = bird.getBounds();
            for (Pipe p : pipes) {
                if (birdRect.intersects(p.getTopRect()) || birdRect.intersects(p.getBottomRect(HEIGHT))) {
                    endGame();
                }
            }

            if (bird.y > HEIGHT - bird.HEIGHT || bird.y < 0) {
                endGame();
            }

            for (Pipe p : pipes) {
                if (!p.passed && p.x + p.width < bird.x) {
                    p.passed = true;
                    score++;
                }
            }
        }

        repaint();
    }

    private void endGame() {
        gameOver = true;
        dao.saveScore(score);  // Just save score, no popups here
    }

    private void restart() {
        bird = new Bird(120, HEIGHT / 2);
        pipes.clear();
        pipes.add(new Pipe(WIDTH, HEIGHT));
        score = 0;
        gameOver = false;
        timer.start();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        for (Pipe p : pipes) p.draw(g, HEIGHT);
        bird.draw(g);

        g.setColor(Color.black);
        g.setFont(new Font("Arial", Font.BOLD, 20));
        g.drawString("Score: " + score, 20, 30);

        if (gameOver) {
            g.setFont(new Font("Arial", Font.BOLD, 36));
            g.setColor(Color.red);
            g.drawString("GAME OVER", 120, 300);
            g.setFont(new Font("Arial", Font.PLAIN, 16));
            g.setColor(Color.black);
            g.drawString("Press SPACE to restart", 140, 340);
        }
    }
}
