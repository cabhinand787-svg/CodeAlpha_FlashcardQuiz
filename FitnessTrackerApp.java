import javax.swing.*;
import javax.swing.border.TitledBorder;
import java.awt.*;
import java.util.ArrayList;

public class FitnessTrackerApp {

    static class Workout {
        String type;
        int duration;

        Workout(String type, int duration) {
            this.type = type;
            this.duration = duration;
        }
    }

    private ArrayList<Workout> workoutHistory = new ArrayList<>();
    private int dailyGoalMinutes = 0;
    private int totalMinutesExercised = 0;

    // UI Components
    private JFrame frame;
    private JTextField goalField;
    private JTextField workoutTypeField;
    private JTextField durationField;
    private JTextArea historyTextArea;
    private JLabel progressLabel;
    private JProgressBar goalProgressBar;

    public FitnessTrackerApp() {
        initUI();
    }

    private void initUI() {
        frame = new JFrame("CodeAlpha Fitness Tracker");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(580, 550);
        frame.setLayout(new BorderLayout(15, 15));
        frame.getContentPane().setBackground(new Color(240, 244, 248)); // Soft, clean background

        // --- COLORS & FONTS ---
        Color primaryColor = new Color(30, 41, 59);     // Deep Slate Navy
        Color accentColor = new Color(59, 130, 246);    // Vibrant Electric Blue
        Color successColor = new Color(34, 197, 94);    // Energetic Green
        Font mainFont = new Font("Segoe UI", Font.PLAIN, 14);
        Font headerFont = new Font("Segoe UI", Font.BOLD, 14);

        // --- TOP PANEL: GOAL SETTING (Vibrant Header Card) ---
        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 15));
        topPanel.setBackground(primaryColor);
        topPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        JLabel goalTitleLabel = new JLabel("Set Your Daily Goal (minutes):");
        goalTitleLabel.setFont(new Font("Segoe UI", Font.BOLD, 15));
        goalTitleLabel.setForeground(Color.WHITE);
        
        goalField = new JTextField(6);
        goalField.setFont(mainFont);
        goalField.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));
        
        JButton setGoalButton = new JButton("Update Goal");
        setGoalButton.setFont(headerFont);
        setGoalButton.setBackground(accentColor);
        setGoalButton.setForeground(Color.WHITE);
        setGoalButton.setFocusPainted(false);
        setGoalButton.setBorder(BorderFactory.createEmptyBorder(6, 15, 6, 15));
        
        topPanel.add(goalTitleLabel);
        topPanel.add(goalField);
        topPanel.add(setGoalButton);

        // --- CENTER PANEL: LOGGING & HISTORY ---
        JPanel centerPanel = new JPanel(new GridLayout(1, 2, 15, 15));
        centerPanel.setBackground(new Color(240, 244, 248));
        centerPanel.setBorder(BorderFactory.createEmptyBorder(5, 15, 5, 15));

        // Left Side Card: Input Form
        JPanel inputPanel = new JPanel();
        inputPanel.setLayout(new BoxLayout(inputPanel, BoxLayout.Y_AXIS));
        inputPanel.setBackground(Color.WHITE);
        TitledBorder inputBorder = BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(new Color(218, 226, 235), 1, true), "Log New Workout"
        );
        inputBorder.setTitleFont(headerFont);
        inputBorder.setTitleColor(primaryColor);
        inputPanel.setBorder(BorderFactory.createCompoundBorder(inputBorder, BorderFactory.createEmptyBorder(15, 15, 15, 15)));

        workoutTypeField = new JTextField();
        workoutTypeField.setFont(mainFont);
        durationField = new JTextField();
        durationField.setFont(mainFont);
        
        JButton logWorkoutButton = new JButton("＋ Add Activity");
        logWorkoutButton.setFont(headerFont);
        logWorkoutButton.setBackground(primaryColor);
        logWorkoutButton.setForeground(Color.WHITE);
        logWorkoutButton.setFocusPainted(false);
        logWorkoutButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        logWorkoutButton.setMaximumSize(new Dimension(200, 35));

        JLabel label1 = new JLabel("Activity Type:");
        label1.setFont(headerFont);
        JLabel label2 = new JLabel("Duration (mins):");
        label2.setFont(headerFont);

        inputPanel.add(label1);
        inputPanel.add(Box.createRigidArea(new Dimension(0, 5)));
        inputPanel.add(workoutTypeField);
        inputPanel.add(Box.createRigidArea(new Dimension(0, 15)));
        inputPanel.add(label2);
        inputPanel.add(Box.createRigidArea(new Dimension(0, 5)));
        inputPanel.add(durationField);
        inputPanel.add(Box.createRigidArea(new Dimension(0, 25)));
        inputPanel.add(logWorkoutButton);

        // Right Side Card: History Log View
        JPanel historyPanel = new JPanel(new BorderLayout());
        historyPanel.setBackground(Color.WHITE);
        TitledBorder historyBorder = BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(new Color(218, 226, 235), 1, true), "Today's Activities"
        );
        historyBorder.setTitleFont(headerFont);
        historyBorder.setTitleColor(primaryColor);
        historyPanel.setBorder(BorderFactory.createCompoundBorder(historyBorder, BorderFactory.createEmptyBorder(10, 10, 10, 10)));
        
        historyTextArea = new JTextArea();
        historyTextArea.setFont(new Font("Consolas", Font.PLAIN, 14));
        historyTextArea.setEditable(false);
        historyTextArea.setBackground(new Color(250, 251, 252));
        JScrollPane scrollPane = new JScrollPane(historyTextArea);
        scrollPane.setBorder(BorderFactory.createLineBorder(new Color(230, 235, 240)));
        historyPanel.add(scrollPane, BorderLayout.CENTER);

        centerPanel.add(inputPanel);
        centerPanel.add(historyPanel);

        // --- BOTTOM PANEL: PROGRESS TRACKING ---
        JPanel bottomPanel = new JPanel();
        bottomPanel.setLayout(new BoxLayout(bottomPanel, BoxLayout.Y_AXIS));
        bottomPanel.setBackground(Color.WHITE);
        TitledBorder progressBorder = BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(new Color(218, 226, 235), 1, true), "Goal Tracker Dashboard"
        );
        progressBorder.setTitleFont(headerFont);
        progressBorder.setTitleColor(primaryColor);
        bottomPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createEmptyBorder(0, 15, 15, 15),
            BorderFactory.createCompoundBorder(progressBorder, BorderFactory.createEmptyBorder(15, 15, 15, 15))
        ));

        progressLabel = new JLabel("Total: 0 mins / Goal: Not configured");
        progressLabel.setFont(new Font("Segoe UI", Font.BOLD, 15));
        progressLabel.setForeground(primaryColor);
        progressLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        goalProgressBar = new JProgressBar(0, 100);
        goalProgressBar.setValue(0);
        goalProgressBar.setStringPainted(true);
        goalProgressBar.setFont(headerFont);
        goalProgressBar.setForeground(successColor); // Vibrant green loading fill
        goalProgressBar.setBackground(new Color(233, 236, 239));
        goalProgressBar.setPreferredSize(new Dimension(500, 30));
        goalProgressBar.setMaximumSize(new Dimension(520, 30));

        bottomPanel.add(progressLabel);
        bottomPanel.add(Box.createRigidArea(new Dimension(0, 12)));
        bottomPanel.add(goalProgressBar);

        // --- ACTION LOGIC LISTENERS ---

        setGoalButton.addActionListener(e -> {
            try {
                int goal = Integer.parseInt(goalField.getText().trim());
                if (goal > 0) {
                    dailyGoalMinutes = goal;
                    updateProgressDisplay();
                    JOptionPane.showMessageDialog(frame, "Goal configured to " + goal + " minutes!", "Goal Set", JOptionPane.INFORMATION_MESSAGE);
                } else {
                    JOptionPane.showMessageDialog(frame, "Please type a positive integer.", "Input Error", JOptionPane.ERROR_MESSAGE);
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(frame, "Invalid input. Please enter numbers only.", "Input Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        logWorkoutButton.addActionListener(e -> {
            String type = workoutTypeField.getText().trim();
            String durationStr = durationField.getText().trim();

            if (type.isEmpty() || durationStr.isEmpty()) {
                JOptionPane.showMessageDialog(frame, "Please fill out both entry fields.", "Input Missing", JOptionPane.WARNING_MESSAGE);
                return;
            }

            try {
                int duration = Integer.parseInt(durationStr);
                if (duration <= 0) {
                    JOptionPane.showMessageDialog(frame, "Duration must be positive.", "Input Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                Workout workout = new Workout(type, duration);
                workoutHistory.add(workout);
                totalMinutesExercised += duration;

                historyTextArea.append(String.format(" » %-12s (%d mins)\n", type, duration));
                workoutTypeField.setText("");
                durationField.setText("");
                
                updateProgressDisplay();

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(frame, "Please type numbers into the duration box.", "Input Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        frame.add(topPanel, BorderLayout.NORTH);
        frame.add(centerPanel, BorderLayout.CENTER);
        frame.add(bottomPanel, BorderLayout.SOUTH);
        
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    private void updateProgressDisplay() {
        if (dailyGoalMinutes == 0) {
            progressLabel.setText("Total: " + totalMinutesExercised + " mins / Goal: Not configured");
            goalProgressBar.setValue(0);
            return;
        }

        progressLabel.setText("Total: " + totalMinutesExercised + " mins / Goal: " + dailyGoalMinutes + " mins");
        
        int percentage = (int) (((double) totalMinutesExercised / dailyGoalMinutes) * 100);
        if (percentage > 100) {
            goalProgressBar.setValue(100);
            goalProgressBar.setString("Goal Smashed! (" + percentage + "%)");
        } else {
            goalProgressBar.setValue(percentage);
            goalProgressBar.setString(percentage + "% Completed");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new FitnessTrackerApp());
    }
}