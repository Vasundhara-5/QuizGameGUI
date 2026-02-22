import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Random;

public class QuizGameGUI extends JFrame implements ActionListener {

    String[] questions = {
            "What is JVM?",
            "Which keyword is used to inherit a class?",
            "Which method is the entry point of Java?",
            "Which of these is not a primitive data type?",
            "Which package is auto imported?",
            "Which operator compares values?",
            "Size of int?",
            "Keyword used to create object?",
            "Runtime exception example?",
            "Which is platform independent?"
    };

    String[][] options = {
            {"Java Virtual Machine", "Java Variable Machine", "Java Visual Model", "None"},
            {"extends", "inherit", "super", "implements"},
            {"start()", "main()", "run()", "init()"},
            {"int", "float", "String", "char"},
            {"java.util", "java.lang", "java.io", "java.net"},
            {"=", "==", "!=", "<"},
            {"2 bytes", "4 bytes", "8 bytes", "Depends"},
            {"new", "create", "object", "class"},
            {"IOException", "SQLException", "NullPointerException", "EOFException"},
            {"C", "C++", "Java", "Assembly"}
    };

    int[] answers = {1,1,2,3,2,2,2,1,3,3};
    int[] rewards = {1000,2000,3000,5000,8000,12000,20000,30000,50000,100000};

    int current = 0;
    int totalReward = 0;
    int correctCount = 0;

    JLabel questionLabel, rewardLabel, titleLabel;
    JRadioButton opt1, opt2, opt3, opt4;
    ButtonGroup bg;
    JButton nextBtn, pollBtn, fiftyBtn;

    boolean pollUsed = false;
    boolean fiftyUsed = false;

    Random rand = new Random();

    public QuizGameGUI(String playerName) {

        setTitle("JAVA QUIZ GAME - Player: " + playerName);
        setSize(750, 520);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // ===== HEADER =====
        JPanel header = new JPanel();
        header.setBackground(new Color(44, 62, 80));
        titleLabel = new JLabel(" JAVA QUIZ GAME ");
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 26));
        header.add(titleLabel);
        add(header, BorderLayout.NORTH);

        // ===== CENTER =====
        JPanel center = new JPanel(new GridLayout(6,1,10,10));
        center.setBorder(BorderFactory.createEmptyBorder(20, 60, 20, 60));
        center.setBackground(new Color(236, 240, 241));

        questionLabel = new JLabel();
        questionLabel.setFont(new Font("Arial", Font.BOLD, 17));
        center.add(questionLabel);

        opt1 = createOptionButton();
        opt2 = createOptionButton();
        opt3 = createOptionButton();
        opt4 = createOptionButton();

        bg = new ButtonGroup();
        bg.add(opt1); bg.add(opt2);
        bg.add(opt3); bg.add(opt4);

        center.add(opt1);
        center.add(opt2);
        center.add(opt3);
        center.add(opt4);

        add(center, BorderLayout.CENTER);

        // ===== FOOTER =====
        JPanel footer = new JPanel(new FlowLayout(FlowLayout.CENTER,20,10));
        footer.setBackground(new Color(189, 195, 199));

        nextBtn = createStyledButton("Next");
        pollBtn = createStyledButton("Audience Poll");
        fiftyBtn = createStyledButton("50-50");

        footer.add(nextBtn);
        footer.add(pollBtn);
        footer.add(fiftyBtn);

        rewardLabel = new JLabel("Reward: ₹0");
        rewardLabel.setFont(new Font("Arial", Font.BOLD, 14));
        footer.add(rewardLabel);

        add(footer, BorderLayout.SOUTH);

        loadQuestion();
        setVisible(true);
    }

    // Styled Option Button (Colored)
    JRadioButton createOptionButton() {
        JRadioButton btn = new JRadioButton();
        btn.setFont(new Font("Arial", Font.PLAIN, 15));
        btn.setBackground(new Color(52, 152, 219));
        btn.setForeground(Color.WHITE);
        btn.setOpaque(true);
        return btn;
    }

    JButton createStyledButton(String text) {
        JButton btn = new JButton(text);
        btn.setFocusPainted(false);
        btn.setBackground(new Color(41, 128, 185));
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("Arial", Font.BOLD, 14));
        btn.addActionListener(this);
        return btn;
    }

    void loadQuestion() {
        if (current < questions.length) {

            questionLabel.setText("Q" + (current+1) + ": " + questions[current]);

            opt1.setText(options[current][0]);
            opt2.setText(options[current][1]);
            opt3.setText(options[current][2]);
            opt4.setText(options[current][3]);

            opt1.setEnabled(true);
            opt2.setEnabled(true);
            opt3.setEnabled(true);
            opt4.setEnabled(true);

            bg.clearSelection();
        }
    }

    int getSelected() {
        if (opt1.isSelected()) return 1;
        if (opt2.isSelected()) return 2;
        if (opt3.isSelected()) return 3;
        if (opt4.isSelected()) return 4;
        return 0;
    }

    public void actionPerformed(ActionEvent e) {

        // ===== NEXT BUTTON =====
        if (e.getSource() == nextBtn) {

            int choice = getSelected();

            if (choice == 0) {
                JOptionPane.showMessageDialog(this, "Please select an option!");
                return;
            }

            if (choice == answers[current]) {

                correctCount++;
                totalReward = rewards[current];
                rewardLabel.setText("Reward: ₹" + totalReward);

                JOptionPane.showMessageDialog(this, "Correct Answer!");

                current++;

                if (current == questions.length) {
                    JOptionPane.showMessageDialog(this,
                            "Quiz Completed!\nCorrect Answers: "
                            + correctCount + "\nTotal Reward: ₹" + totalReward);
                    System.exit(0);
                }

                loadQuestion();

            } else {

                JOptionPane.showMessageDialog(this,
                        "Wrong Answer!\nGame Over\nTotal Reward: ₹" + totalReward);
                System.exit(0);
            }
        }

        // ===== AUDIENCE POLL (Original Logic Restored) =====
        if (e.getSource() == pollBtn) {

            if (pollUsed) {
                JOptionPane.showMessageDialog(this, "Audience Poll already used!");
                return;
            }

            pollUsed = true;

            int[] percent = new int[4];
            int correctIndex = answers[current] - 1;

            percent[correctIndex] = 55 + rand.nextInt(16); // 55–70%
            int remaining = 100 - percent[correctIndex];

            int r1 = rand.nextInt(remaining);
            int r2 = rand.nextInt(remaining - r1);
            int r3 = remaining - r1 - r2;

            int idx = 0;
            for (int i = 0; i < 4; i++) {
                if (i != correctIndex) {
                    percent[i] = (idx == 0) ? r1 : (idx == 1) ? r2 : r3;
                    idx++;
                }
            }

            String message = "Audience Poll Result:\n";
            for (int i = 0; i < 4; i++) {
                message += "Option " + (i+1) + " → " + percent[i] + "%\n";
            }

            JOptionPane.showMessageDialog(this, message);
        }

        // ===== 50-50 (Original Logic Restored) =====
        if (e.getSource() == fiftyBtn) {

            if (fiftyUsed) {
                JOptionPane.showMessageDialog(this, "50-50 already used!");
                return;
            }

            fiftyUsed = true;

            int correct = answers[current];
            int wrong;

            do {
                wrong = rand.nextInt(4) + 1;
            } while (wrong == correct);

            opt1.setEnabled(false);
            opt2.setEnabled(false);
            opt3.setEnabled(false);
            opt4.setEnabled(false);

            if (correct == 1 || wrong == 1) opt1.setEnabled(true);
            if (correct == 2 || wrong == 2) opt2.setEnabled(true);
            if (correct == 3 || wrong == 3) opt3.setEnabled(true);
            if (correct == 4 || wrong == 4) opt4.setEnabled(true);
        }
    }

    // ===== LOGIN =====
    public static void main(String[] args) {

        String username = JOptionPane.showInputDialog("Enter Username:");
        String password = JOptionPane.showInputDialog("Enter Password:");

        if (username.equals("admin") && password.equals("1122")) {

            String playerName = JOptionPane.showInputDialog("Enter Player Name:");
            new QuizGameGUI(playerName);

        } else {
            JOptionPane.showMessageDialog(null, "Invalid Login!");
            System.exit(0);
        }
    }
}