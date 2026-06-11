import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class FlashcardApp {
    
    static class Flashcard {
        String question;
        String answer;
        
        Flashcard(String q, String a) {
            this.question = q;
            this.answer = a;
        }
    }

    private ArrayList<Flashcard> deck = new ArrayList<>();
    private int currentIndex = 0;
    private boolean showingQuestion = true;

    // UI Components
    private JFrame frame;
    private JLabel cardLabel;
    private JLabel countLabel;
    private JButton actionButton;
    private JButton prevButton;
    private JButton nextButton;

    public FlashcardApp() {
        // baseline cards
        deck.add(new Flashcard("What is the capital of France?", "Paris"));
        deck.add(new Flashcard("What is 5 + 5?", "10"));
        deck.add(new Flashcard("What company am I interning at?", "CodeAlpha"));

        initUI();
    }

    private void initUI() {
        frame = new JFrame("CodeAlpha Flashcard Quiz App");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(550, 400);
        frame.setLayout(new BorderLayout(15, 15));

        // Top Panel: Card Counter and Management Actions
        JPanel topPanel = new JPanel(new BorderLayout());
        countLabel = new JLabel("Card 1 of " + deck.size());
        countLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        countLabel.setBorder(BorderFactory.createEmptyBorder(10, 15, 0, 0));
        
        JPanel managementPanel = new JPanel();
        JButton addButton = new JButton("Add Card");
        JButton deleteButton = new JButton("Delete Card");
        managementPanel.add(addButton);
        managementPanel.add(deleteButton);
        
        topPanel.add(countLabel, BorderLayout.WEST);
        topPanel.add(managementPanel, BorderLayout.EAST);

        // Center Panel: Flashcard Display Layout
        JPanel cardPanel = new JPanel(new GridBagLayout());
        cardPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createEmptyBorder(10, 20, 10, 20),
            BorderFactory.createLineBorder(new Color(180, 180, 180), 2, true)
        ));
        cardPanel.setBackground(Color.WHITE);
        
        cardLabel = new JLabel(deck.get(currentIndex).question);
        cardLabel.setFont(new Font("Arial", Font.BOLD, 20));
        cardPanel.add(cardLabel);

        // Bottom Panel: Navigation Controls
        JPanel controlPanel = new JPanel();
        controlPanel.setLayout(new BoxLayout(controlPanel, BoxLayout.Y_AXIS));
        controlPanel.setBorder(BorderFactory.createEmptyBorder(0, 0, 15, 0));
        
        actionButton = new JButton("Show Answer");
        actionButton.setFont(new Font("Arial", Font.PLAIN, 14));
        actionButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        JPanel navPanel = new JPanel();
        prevButton = new JButton("◀ Previous");
        nextButton = new JButton("Next ▶");
        navPanel.add(prevButton);
        navPanel.add(nextButton);
        navPanel.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        controlPanel.add(actionButton);
        controlPanel.add(Box.createRigidArea(new Dimension(0, 8)));
        controlPanel.add(navPanel);

        // --- BUTTON INTERACTION LOGIC ---

        actionButton.addActionListener(e -> {
            if (deck.isEmpty()) return;
            if (showingQuestion) {
                cardLabel.setText(deck.get(currentIndex).answer);
                actionButton.setText("Show Question");
            } else {
                cardLabel.setText(deck.get(currentIndex).question);
                actionButton.setText("Show Answer");
            }
            showingQuestion = !showingQuestion;
        });

        nextButton.addActionListener(e -> {
            if (currentIndex < deck.size() - 1) {
                currentIndex++;
                updateCardDisplay();
            }
        });

        prevButton.addActionListener(e -> {
            if (currentIndex > 0) {
                currentIndex--;
                updateCardDisplay();
            }
        });

        addButton.addActionListener(e -> {
            JTextField qField = new JTextField();
            JTextField aField = new JTextField();
            Object[] message = {
                "Question:", qField,
                "Answer:", aField
            };

            int option = JOptionPane.showConfirmDialog(frame, message, "Add New Flashcard", JOptionPane.OK_CANCEL_OPTION);
            if (option == JOptionPane.OK_OPTION && !qField.getText().trim().isEmpty() && !aField.getText().trim().isEmpty()) {
                deck.add(new Flashcard(qField.getText().trim(), aField.getText().trim()));
                currentIndex = deck.size() - 1;
                updateCardDisplay();
            }
        });

        deleteButton.addActionListener(e -> {
            if (deck.isEmpty()) return;
            deck.remove(currentIndex);
            if (currentIndex >= deck.size() && currentIndex > 0) {
                currentIndex--;
            }
            updateCardDisplay();
        });

        // Assemble Window Frame Layout
        frame.add(topPanel, BorderLayout.NORTH);
        frame.add(cardPanel, BorderLayout.CENTER);
        frame.add(controlPanel, BorderLayout.SOUTH);
        
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    private void updateCardDisplay() {
        if (deck.isEmpty()) {
            cardLabel.setText("No flashcards left! Click 'Add Card'.");
            countLabel.setText("Card 0 of 0");
            actionButton.setEnabled(false);
            return;
        }
        actionButton.setEnabled(true);
        cardLabel.setText(deck.get(currentIndex).question);
        actionButton.setText("Show Answer");
        countLabel.setText("Card " + (currentIndex + 1) + " of " + deck.size());
        showingQuestion = true;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new FlashcardApp());
    }
}