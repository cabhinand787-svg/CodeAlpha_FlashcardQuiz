import javax.swing.*;
import java.awt.*;
import java.util.Random;

public class QuoteGeneratorApp {

    // Class to store the quote text and its author
    static class Quote {
        String text;
        String author;

        Quote(String text, String author) {
            this.text = text;
            this.author = author;
        }
    }

    private Quote[] quoteBank = {
        new Quote("The only way to do great work is to love what you do.", "Steve Jobs"),
        new Quote("Success is not final, failure is not fatal: it is the courage to continue that counts.", "Winston Churchill"),
        new Quote("Believe you can and you're halfway there.", "Theodore Roosevelt"),
        new Quote("It always seems impossible until it's done.", "Nelson Mandela"),
        new Quote("Strive not to be a success, but rather to be of value.", "Albert Einstein"),
        new Quote("An investment in knowledge pays the best interest.", "Benjamin Franklin"),
        new Quote("The mind is everything. What you think you become.", "Buddha"),
        new Quote("If you want to shine like a sun, first burn like a sun.", "A.P.J. Abdul Kalam")
    };

    private JFrame frame;
    private JTextArea quoteLabel;
    private JLabel authorLabel;
    private JButton newQuoteButton;
    private Random random = new Random();

    public QuoteGeneratorApp() {
        initUI();
        displayRandomQuote(); // Show the first random quote when app opens
    }

    private void initUI() {
        frame = new JFrame("CodeAlpha Random Quote Generator");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(500, 350);
        frame.setLayout(new BorderLayout(20, 20));
        frame.getContentPane().setBackground(new Color(245, 247, 250)); // Light minimal background

        // Display Area (Quote Container)
        JPanel centerPanel = new JPanel();
        centerPanel.setLayout(new BoxLayout(centerPanel, BoxLayout.Y_AXIS));
        centerPanel.setBackground(Color.WHITE);
        centerPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createEmptyBorder(20, 20, 20, 20),
            BorderFactory.createLineBorder(new Color(220, 224, 230), 1, true)
        ));

        // Text area to clearly display the quote text
        quoteLabel = new JTextArea();
        quoteLabel.setFont(new Font("Georgia", Font.ITALIC, 18));
        quoteLabel.setLineWrap(true);
        quoteLabel.setWrapStyleWord(true);
        quoteLabel.setEditable(false);
        quoteLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        quoteLabel.setBackground(Color.WHITE);
        
        // Label to show the author name clearly
        authorLabel = new JLabel();
        authorLabel.setFont(new Font("Arial", Font.BOLD, 14));
        authorLabel.setForeground(new Color(100, 110, 120));
        authorLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        centerPanel.add(Box.createVerticalGlue());
        centerPanel.add(quoteLabel);
        centerPanel.add(Box.createRigidArea(new Dimension(0, 15)));
        centerPanel.add(authorLabel);
        centerPanel.add(Box.createVerticalGlue());

        // Bottom Button Panel
        JPanel bottomPanel = new JPanel();
        bottomPanel.setBackground(new Color(245, 247, 250));
        bottomPanel.setBorder(BorderFactory.createEmptyBorder(0, 0, 20, 0));

        newQuoteButton = new JButton("New Quote");
        newQuoteButton.setFont(new Font("Arial", Font.BOLD, 14));
        newQuoteButton.setBackground(new Color(70, 130, 180)); // Steel blue clean button
        newQuoteButton.setForeground(Color.WHITE);
        newQuoteButton.setFocusPainted(false);
        newQuoteButton.setBorder(BorderFactory.createEmptyBorder(10, 25, 10, 25));

        // Logic to switch quote on click
        newQuoteButton.addActionListener(e -> displayRandomQuote());
        bottomPanel.add(newQuoteButton);

        frame.add(centerPanel, BorderLayout.CENTER);
        frame.add(bottomPanel, BorderLayout.SOUTH);
        
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    private void displayRandomQuote() {
        int index = random.nextInt(quoteBank.length);
        Quote selectedQuote = quoteBank[index];
        quoteLabel.setText("\"" + selectedQuote.text + "\"");
        authorLabel.setText("- " + selectedQuote.author);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new QuoteGeneratorApp());
    }
}