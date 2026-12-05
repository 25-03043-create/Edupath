package edupath;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Modal, one-question-at-a-time quiz for a recommended college program. */
public class CourseQuizDialog extends JDialog {
    private static final Color NAVY = new Color(7, 23, 51);
    private static final Color BLUE = new Color(52, 117, 210);
    private static final Color TEXT = new Color(37, 54, 85);
    private static final Color MUTED = new Color(112, 128, 151);

    private final CollegeProgram program;
    private final List<QuizQuestion> questions;
    private final List<Integer> answerOrder = new ArrayList<>();
    private int questionIndex;
    private int correctCount;
    private int incorrectCount;
    private boolean answered;

    private final JLabel progressLabel = new JLabel();
    private final JLabel questionLabel = new JLabel();
    private final JPanel choicesPanel = new JPanel();
    private final JScrollPane choicesScrollPane = new JScrollPane();
    private final ButtonGroup answerGroup = new ButtonGroup();
    private final JRadioButton[] answerButtons = new JRadioButton[4];
    private final JLabel feedbackLabel = new JLabel(" ");
    private final JButton submitButton = new JButton("Submit Answer");
    private final JButton nextButton = new JButton("Next Question");
    private final JPanel body = new JPanel(new BorderLayout(0, 15));

    public CourseQuizDialog(Window owner, CollegeProgram program) {
        super(owner, "EduPath | Course Exploration Quiz", ModalityType.APPLICATION_MODAL);
        this.program = program;
        this.questions = CourseQuizData.getQuestions(program.getCode());

        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setSize(690, 540);
        setMinimumSize(new Dimension(610, 470));
        setResizable(true);
        setLocationRelativeTo(owner);
        buildInterface();
        resetQuiz();
    }

    private void buildInterface() {
        JPanel root = new JPanel(new BorderLayout());
        root.setBackground(new Color(235, 241, 250));

        JPanel header = new JPanel();
        header.setLayout(new BoxLayout(header, BoxLayout.Y_AXIS));
        header.setBackground(NAVY);
        header.setBorder(new EmptyBorder(22, 27, 20, 27));
        JLabel eyebrow = new JLabel("EDUPATH  /  COURSE EXPLORATION QUIZ");
        eyebrow.setFont(new Font("Segoe UI", Font.BOLD, 10));
        eyebrow.setForeground(new Color(105, 190, 255));
        JLabel title = new JLabel(program.getName());
        title.setFont(new Font("Segoe UI", Font.BOLD, 23));
        title.setForeground(Color.WHITE);
        JLabel subtitle = new JLabel("Explore beginner concepts related to this college program.");
        subtitle.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        subtitle.setForeground(new Color(185, 204, 232));
        header.add(eyebrow);
        header.add(Box.createVerticalStrut(8));
        header.add(title);
        header.add(Box.createVerticalStrut(5));
        header.add(subtitle);
        root.add(header, BorderLayout.NORTH);

        body.setOpaque(false);
        body.setBorder(new EmptyBorder(23, 28, 16, 28));
        progressLabel.setFont(new Font("Segoe UI", Font.BOLD, 12));
        progressLabel.setForeground(BLUE);
        questionLabel.setFont(new Font("Segoe UI", Font.BOLD, 18));
        questionLabel.setForeground(TEXT);
        questionLabel.setVerticalAlignment(SwingConstants.TOP);
        questionLabel.setBorder(new EmptyBorder(9, 0, 5, 0));

        JPanel questionArea = new JPanel(new BorderLayout(0, 8));
        questionArea.setOpaque(false);
        questionArea.add(progressLabel, BorderLayout.NORTH);
        questionArea.add(questionLabel, BorderLayout.CENTER);
        body.add(questionArea, BorderLayout.NORTH);

        choicesPanel.setOpaque(false);
        choicesPanel.setLayout(new BoxLayout(choicesPanel, BoxLayout.Y_AXIS));
        for (int i = 0; i < answerButtons.length; i++) {
            JRadioButton option = new JRadioButton();
            option.setFont(new Font("Segoe UI", Font.PLAIN, 14));
            option.setForeground(TEXT);
            option.setOpaque(true);
            option.setBackground(Color.WHITE);
            option.setBorder(new EmptyBorder(11, 13, 11, 13));
            option.setAlignmentX(Component.LEFT_ALIGNMENT);
            // Let the HTML text determine the option height so long answers wrap
            // instead of being clipped to a fixed 54-pixel row.
            option.setMaximumSize(new Dimension(Integer.MAX_VALUE, Integer.MAX_VALUE));
            option.setPreferredSize(null);
            answerGroup.add(option);
            answerButtons[i] = option;
            choicesPanel.add(option);
            choicesPanel.add(Box.createVerticalStrut(8));
        }
        // Keep every answer reachable even when long choices need more vertical
        // space than the dialog can currently provide.
        choicesScrollPane.setViewportView(choicesPanel);
        choicesScrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        choicesScrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        choicesScrollPane.setWheelScrollingEnabled(true);
        choicesScrollPane.getVerticalScrollBar().setUnitIncrement(18);
        choicesScrollPane.setBorder(BorderFactory.createEmptyBorder());
        choicesScrollPane.setOpaque(false);
        choicesScrollPane.getViewport().setOpaque(false);
        choicesScrollPane.setPreferredSize(new Dimension(620, 225));
        body.add(choicesScrollPane, BorderLayout.CENTER);

        JPanel bottom = new JPanel(new BorderLayout(8, 12));
        bottom.setOpaque(false);
        feedbackLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        feedbackLabel.setForeground(TEXT);
        bottom.add(feedbackLabel, BorderLayout.CENTER);
        JPanel actions = new JPanel(new FlowLayout(FlowLayout.RIGHT, 9, 0));
        actions.setOpaque(false);
        styleButton(submitButton, BLUE, Color.WHITE);
        styleButton(nextButton, new Color(25, 130, 91), Color.WHITE);
        nextButton.setEnabled(false);
        submitButton.addActionListener(e -> submitAnswer());
        nextButton.addActionListener(e -> nextQuestion());
        actions.add(submitButton);
        actions.add(nextButton);
        bottom.add(actions, BorderLayout.SOUTH);
        body.add(bottom, BorderLayout.SOUTH);
        root.add(body, BorderLayout.CENTER);
        setContentPane(root);
    }

    private void styleButton(JButton button, Color background, Color foreground) {
        button.setFont(new Font("Segoe UI", Font.BOLD, 12));
        button.setForeground(foreground);
        button.setBackground(background);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setOpaque(true);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setBorder(new EmptyBorder(10, 17, 10, 17));
    }

    private void resetQuiz() {
        questionIndex = 0;
        correctCount = 0;
        incorrectCount = 0;
        answerOrder.clear();
        for (int i = 0; i < 4; i++) answerOrder.add(i);
        Collections.shuffle(answerOrder);
        showQuestion();
    }

    private void showQuestion() {
        answered = false;
        QuizQuestion question = questions.get(questionIndex);
        progressLabel.setText("QUESTION " + (questionIndex + 1) + " OF " + questions.size());
        questionLabel.setText("<html><div style='width:570px'>" + escapeHtml(question.getQuestion()) + "</div></html>");
        String[] choices = question.getChoices();
        answerGroup.clearSelection();
        for (int i = 0; i < 4; i++) {
            answerButtons[i].setText("<html><div style='width:520px'>" + (char)('A' + i) + ". " + escapeHtml(choices[answerOrder.get(i)]) + "</div></html>");
            answerButtons[i].setEnabled(true);
            answerButtons[i].setBackground(Color.WHITE);
        }
        // Every new question starts at the top of the answer list.
        choicesScrollPane.getVerticalScrollBar().setValue(0);
        feedbackLabel.setText("Select one answer, then submit it to see feedback.");
        feedbackLabel.setForeground(MUTED);
        submitButton.setEnabled(true);
        nextButton.setEnabled(false);
        nextButton.setText(questionIndex == questions.size() - 1 ? "View Results" : "Next Question");
    }

    private void submitAnswer() {
        if (answered) return;
        int selected = -1;
        for (int i = 0; i < 4; i++) if (answerButtons[i].isSelected()) selected = i;
        if (selected < 0) {
            JOptionPane.showMessageDialog(this, "Please select an answer before continuing.",
                "Answer Required", JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        answered = true;
        QuizQuestion question = questions.get(questionIndex);
        int originalChoice = answerOrder.get(selected);
        boolean isCorrect = originalChoice == question.getCorrectAnswer();
        if (isCorrect) correctCount++; else incorrectCount++;

        for (JRadioButton button : answerButtons) button.setEnabled(false);
        String correctLetter = String.valueOf((char) ('A' + answerOrder.indexOf(question.getCorrectAnswer())));
        String message = (isCorrect ? "Correct! " : "Not quite. Correct answer: " + correctLetter + ". ")
            + question.getExplanation();
        feedbackLabel.setText("<html><div style='width:560px'>" + escapeHtml(message) + "</div></html>");
        feedbackLabel.setForeground(isCorrect ? new Color(25, 130, 91) : new Color(176, 92, 45));
        submitButton.setEnabled(false);
        nextButton.setEnabled(true);
    }

    private void nextQuestion() {
        if (!answered) return;
        if (questionIndex < questions.size() - 1) {
            questionIndex++;
            Collections.shuffle(answerOrder);
            showQuestion();
        } else {
            showResults();
        }
    }

    private void showResults() {
        int total = questions.size();
        double percentage = correctCount * 100.0 / total;
        String explanation;
        if (percentage >= 80) explanation = "Excellent work! You demonstrated a strong understanding of these introductory concepts.";
        else if (percentage >= 60) explanation = "Good effort! You understand several fundamentals. Review the explanations and try again to strengthen your knowledge.";
        else explanation = "This quiz is a starting point for exploration. Review the explanations and retake it to practice the basic concepts.";

        JPanel resultPanel = new JPanel();
        resultPanel.setBackground(new Color(235, 241, 250));
        resultPanel.setBorder(new EmptyBorder(30, 35, 25, 35));
        resultPanel.setLayout(new BoxLayout(resultPanel, BoxLayout.Y_AXIS));

        JLabel heading = new JLabel("Quiz Completed!");
        heading.setFont(new Font("Segoe UI", Font.BOLD, 25));
        heading.setForeground(NAVY);
        heading.setAlignmentX(Component.CENTER_ALIGNMENT);
        JLabel course = new JLabel(program.getName());
        course.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        course.setForeground(MUTED);
        course.setAlignmentX(Component.CENTER_ALIGNMENT);
        JLabel score = new JLabel(String.format("%.0f%%", percentage));
        score.setFont(new Font("Segoe UI", Font.BOLD, 48));
        score.setForeground(BLUE);
        score.setAlignmentX(Component.CENTER_ALIGNMENT);
        JLabel counts = new JLabel("Total: " + total + "    |    Correct: " + correctCount + "    |    Incorrect: " + incorrectCount);
        counts.setFont(new Font("Segoe UI", Font.BOLD, 13));
        counts.setForeground(TEXT);
        counts.setAlignmentX(Component.CENTER_ALIGNMENT);
        JTextArea note = new JTextArea(explanation);
        note.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        note.setForeground(TEXT);
        note.setOpaque(false);
        note.setEditable(false);
        note.setLineWrap(true);
        note.setWrapStyleWord(true);
        note.setMaximumSize(new Dimension(520, 65));
        note.setAlignmentX(Component.CENTER_ALIGNMENT);
        resultPanel.add(Box.createVerticalGlue());
        resultPanel.add(heading);
        resultPanel.add(Box.createVerticalStrut(7));
        resultPanel.add(course);
        resultPanel.add(Box.createVerticalStrut(18));
        resultPanel.add(score);
        resultPanel.add(Box.createVerticalStrut(8));
        resultPanel.add(counts);
        resultPanel.add(Box.createVerticalStrut(20));
        resultPanel.add(note);
        resultPanel.add(Box.createVerticalGlue());

        JPanel actions = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 12));
        actions.setBackground(new Color(235, 241, 250));
        JButton retake = new JButton("Retake Quiz");
        JButton back = new JButton("Back to Recommendations");
        styleButton(retake, BLUE, Color.WHITE);
        styleButton(back, NAVY, Color.WHITE);
        retake.addActionListener(e -> {
            Window owner = getOwner();
            dispose();
            CourseQuizDialog freshQuiz = new CourseQuizDialog(owner, program);
            freshQuiz.setVisible(true);
        });
        back.addActionListener(e -> dispose());
        actions.add(retake);
        actions.add(back);
        JPanel resultRoot = new JPanel(new BorderLayout());
        resultRoot.add(resultPanel, BorderLayout.CENTER);
        resultRoot.add(actions, BorderLayout.SOUTH);
        setContentPane(resultRoot);
        revalidate();
        repaint();
    }

    private String escapeHtml(String value) {
        return value.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;")
            .replace("\"", "&quot;").replace("'", "&#39;");
    }
}
