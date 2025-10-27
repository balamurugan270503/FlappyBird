import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ScoreDAO {
    private final String url;

    public ScoreDAO(String dbFilePath) {
        this.url = "jdbc:sqlite:" + dbFilePath;
        createTable();
    }

    private void createTable() {
        String sql = """
            CREATE TABLE IF NOT EXISTS scores (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                score INTEGER NOT NULL,
                created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
            )
        """;

        try (Connection conn = DriverManager.getConnection(url);
             Statement st = conn.createStatement()) {
            st.execute(sql);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void saveScore(int score) {
        String sql = "INSERT INTO scores(score) VALUES(?)";

        try (Connection conn = DriverManager.getConnection(url);
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, score);
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public List<Integer> getLastFiveScores() {
        List<Integer> list = new ArrayList<>();
        String sql = """
            SELECT score
            FROM scores
            ORDER BY created_at DESC
            LIMIT 5
        """;

        try (Connection conn = DriverManager.getConnection(url);
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                list.add(rs.getInt("score"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
}
