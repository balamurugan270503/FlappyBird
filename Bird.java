import java.awt.*;
import javax.swing.*;

public class Bird {
    public int x, y;
    public final int WIDTH = 40;
    public final int HEIGHT = 30;

    private double velocity = 0;
    private final double gravity = 0.6;
    private final double flapStrength = -8;

    private Image birdImage;

    public Bird(int x, int y) {
        this.x = x;
        this.y = y;
        birdImage = new ImageIcon("500-5001041_flappy-bird-images-flappy-bird-png-transparent-png.png").getImage();
    }

    public void flap() {
        velocity = flapStrength;
    }

    public void update() {
        velocity += gravity;
        y += velocity;

        // Prevent the bird from going below the ground
        if (y > 600 - HEIGHT) { 
            y = 600 - HEIGHT;
            velocity = 0;
        }

        // Prevent it from going above the top
        if (y < 0) {
            y = 0;
            velocity = 0;
        }
    }

    public void draw(Graphics g) {
        g.drawImage(birdImage, x, y, WIDTH, HEIGHT, null);
    }

    public Rectangle getBounds() {
        return new Rectangle(x, y, WIDTH, HEIGHT);
    }
}
