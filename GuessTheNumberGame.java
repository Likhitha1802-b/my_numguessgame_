import javax.swing.*;
import java.awt.*;

import java.util.Random;

public class GuessTheNumberGame extends JFrame {
    private CardLayout cardLayout;
    private JPanel mainPanel, menuPanel, gamePanel;
    private JLabel highScoreLabel, guessLabel, resultLabel;
    private JTextField guessField;
    private JButton startButton, submitButton;
    private int highScore = 0, attempts = 0, targetNumber;
    private Random random = new Random();

    public GuessTheNumberGame() {
        setTitle("Guess the Number");
        setSize(400, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);

        createMenuPanel();
        createGamePanel();

        mainPanel.add(menuPanel, "Menu");
        mainPanel.add(gamePanel, "Game");

        add(mainPanel);
        setVisible(true);
    }

    private void createMenuPanel() {
        menuPanel = new BackgroundPanel("background.png"); // Background Image

        menuPanel.setLayout(new BoxLayout(menuPanel, BoxLayout.Y_AXIS));

        JLabel titleLabel = new JLabel("Guess the Number");
        titleLabel.setFont(new Font("Serif", Font.BOLD, 24));
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        highScoreLabel = new JLabel("High Score: " + highScore + " points");
        highScoreLabel.setFont(new Font("Serif", Font.BOLD, 18));
        highScoreLabel.setForeground(Color.YELLOW);
        highScoreLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel infoLabel = new JLabel("15 points for 5 games");
        infoLabel.setFont(new Font("Serif", Font.PLAIN, 14));
        infoLabel.setForeground(Color.WHITE);
        infoLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Custom Start Button with Image
        ImageIcon startIcon = new ImageIcon("start.png");
        startButton = new JButton(startIcon);
        startButton.setBorderPainted(false);
        startButton.setContentAreaFilled(false);
        startButton.setFocusPainted(false);
        startButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        startButton.addActionListener(e -> startGame());

        menuPanel.add(Box.createVerticalStrut(50));
        menuPanel.add(titleLabel);
        menuPanel.add(Box.createVerticalStrut(20));
        menuPanel.add(highScoreLabel);
        menuPanel.add(infoLabel);
        menuPanel.add(Box.createVerticalStrut(30));
        menuPanel.add(startButton);
    }

    private void createGamePanel() {
        gamePanel = new BackgroundPanel("background.png");

        gamePanel.setLayout(new BoxLayout(gamePanel, BoxLayout.Y_AXIS));

        guessLabel = new JLabel("Guess a number (1-100):");
        guessLabel.setFont(new Font("Serif", Font.BOLD, 18));
        guessLabel.setForeground(Color.WHITE);
        guessLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        guessField = new JTextField(5);
        guessField.setMaximumSize(new Dimension(100, 30));
        guessField.setAlignmentX(Component.CENTER_ALIGNMENT);

        submitButton = new JButton("Submit");
        submitButton.setFont(new Font("Arial", Font.BOLD, 14));
        submitButton.setBackground(Color.ORANGE);
        submitButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        submitButton.addActionListener(e -> checkGuess());

        resultLabel = new JLabel("");
        resultLabel.setFont(new Font("Serif", Font.BOLD, 16));
        resultLabel.setForeground(Color.YELLOW);
        resultLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        gamePanel.add(Box.createVerticalStrut(50));
        gamePanel.add(guessLabel);
        gamePanel.add(Box.createVerticalStrut(10));
        gamePanel.add(guessField);
        gamePanel.add(Box.createVerticalStrut(10));
        gamePanel.add(submitButton);
        gamePanel.add(Box.createVerticalStrut(20));
        gamePanel.add(resultLabel);
    }

    private void startGame() {
        targetNumber = random.nextInt(100) + 1;
        attempts = 0;
        resultLabel.setText("");
        guessField.setText("");
        cardLayout.show(mainPanel, "Game");
    }

    private void checkGuess() {
        try {
            int guess = Integer.parseInt(guessField.getText());
            attempts++;
            if (guess < targetNumber) {
                resultLabel.setText("Too Low! Try again.");
            } else if (guess > targetNumber) {
                resultLabel.setText("Too High! Try again.");
            } else {
                resultLabel.setText("Correct! You guessed it in " + attempts + " tries.");
                updateHighScore();
                returnToMenu();
            }
        } catch (NumberFormatException e) {
            resultLabel.setText("Enter a valid number!");
        }
    }

    private void updateHighScore() {
        int score = 15 - attempts;
        if (score > highScore) {
            highScore = score;
            highScoreLabel.setText("High Score: " + highScore + " points");
        }
    }

    private void returnToMenu() {
        Timer timer = new Timer(2000, e -> cardLayout.show(mainPanel, "Menu"));
        timer.setRepeats(false);
        timer.start();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(GuessTheNumberGame::new);
    }
}

// Custom JPanel to Draw Background Image
class BackgroundPanel extends JPanel {
    private Image backgroundImage;

    public BackgroundPanel(String imagePath) {
        try {
            backgroundImage = new ImageIcon(imagePath).getImage();
        } catch (Exception e) {
            System.out.println("Image not found: " + imagePath);
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (backgroundImage != null) {
            g.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), this);
        }
    }
}
