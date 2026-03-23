package Main;

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.image.BufferedImage;
import java.io.IOException;

public class Main {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> showMenu());
    }

    public static void showMenu() {
        BufferedImage background = null;
        try {
            background = ImageIO.read(Main.class.getResourceAsStream("/res/Player/Gamebackground.png"));
        } catch (IOException e) {
            e.printStackTrace();
        }

        JFrame menuWindow = new JFrame("Game Menu");
        menuWindow.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        menuWindow.setSize(500, 500);
        menuWindow.setLocationRelativeTo(null);

        // Custom panel that paints the background image
        BufferedImage finalBackground = background;
        JPanel backgroundPanel = new JPanel() {
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                if (finalBackground != null) {
                    g.drawImage(finalBackground, 0, 0, getWidth(), getHeight(), this);
                }
            }
        };
        backgroundPanel.setLayout(new GridBagLayout());

        JButton startButton = new JButton("Start Game");
        JButton exitButton = new JButton("Exit");

        startButton.setPreferredSize(new Dimension(150, 40));
        exitButton.setPreferredSize(new Dimension(150, 40));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.gridy = 0;
        backgroundPanel.add(startButton, gbc);
        gbc.gridy = 1;
        backgroundPanel.add(exitButton, gbc);

        menuWindow.setContentPane(backgroundPanel);

        // Action for Start Game
        startButton.addActionListener((ActionEvent e) -> {
            menuWindow.dispose();

            JFrame gameWindow = new JFrame("My 2D Game");
            gameWindow.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            gameWindow.setResizable(false);

            Gamepanel gamePanel = new Gamepanel();
            gameWindow.add(gamePanel);
            gameWindow.pack();
            gameWindow.setLocationRelativeTo(null);
            gameWindow.setVisible(true);

            gamePanel.setupGame();
            gamePanel.startGameThread();
        });

        // Action for Exit
        exitButton.addActionListener(e -> System.exit(0));

        menuWindow.setVisible(true);
    }
}
