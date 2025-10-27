import java.awt.*;
import java.util.List;
import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        ScoreDAO dao = new ScoreDAO("flappy_scores.db");

        JFrame frame = new JFrame("Flappy Bird - Java");

        GamePanel panel = new GamePanel(dao);

        JButton showScoresButton = new JButton("Show Last 5 Scores");

        // Prevent the button from receiving keyboard focus
        showScoresButton.setFocusable(false);

        // Add action listener for mouse clicks only
        showScoresButton.addActionListener(e -> {
            List<Integer> lastFive = dao.getLastFiveScores();
            StringBuilder msg = new StringBuilder("Last 5 Scores:\n");
            if (lastFive.isEmpty()) {
                msg.append("No scores yet!");
            } else {
                for (int score : lastFive) {
                    msg.append(score).append("\n");
                }
            }
            JOptionPane.showMessageDialog(frame, msg.toString(), "Score History", JOptionPane.INFORMATION_MESSAGE);
        });

        frame.setLayout(new BorderLayout());
        frame.add(showScoresButton, BorderLayout.NORTH);
        frame.add(panel, BorderLayout.CENTER);

        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);

        panel.start();
    }
}
