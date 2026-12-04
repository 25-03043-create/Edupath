
package edupath;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.plaf.basic.BasicScrollBarUI;
import java.awt.*;
import java.util.List;

public class ResultsDialog extends JDialog {

    private final Color NAVY = new Color(7, 23, 51);
    private final Color BLUE = new Color(52, 117, 210);
    private final Color TEXT = new Color(37, 54, 85);
    private final Color MUTED = new Color(112, 128, 151);
    private final Student studentProfile;
    private final List<RecommendationResult> recommendationResults;

    public ResultsDialog(
        JFrame owner,
        Student student,
        List<RecommendationResult> results
    ) {

        super(owner, "EduPath | Your Recommendations", true);
        this.studentProfile = student;
        this.recommendationResults = results == null ? List.of() : List.copyOf(results);

        setSize(900, 740);
        setMinimumSize(new Dimension(750, 620));
        setLocationRelativeTo(owner);

        JPanel root = new JPanel(new BorderLayout(0, 0));
        root.setBackground(new Color(235, 241, 250));

        // HEADER
        root.add(createHeader(student, results), BorderLayout.NORTH);

        // RESULTS
        JPanel cards = new JPanel();

        cards.setOpaque(false);
        cards.setLayout(
            new BoxLayout(cards, BoxLayout.Y_AXIS)
        );

        if (results != null && !results.isEmpty()) {

            int rank = 1;

            for (RecommendationResult result : results) {

                cards.add(createResultCard(rank, result));

                cards.add(
                    Box.createVerticalStrut(15)
                );

                rank++;
            }

        } else {

            JLabel empty = new JLabel(
                "No recommendations available."
            );

            empty.setFont(
                new Font("Segoe UI", Font.PLAIN, 15)
            );

            cards.add(empty);
        }

        JScrollPane scroll = new JScrollPane(cards);

        scroll.setBorder(null);
        scroll.setOpaque(false);

        scroll.getViewport().setOpaque(false);

        scroll.setHorizontalScrollBarPolicy(
            JScrollPane.HORIZONTAL_SCROLLBAR_NEVER
        );

        scroll.setVerticalScrollBarPolicy(
            JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED
        );

        scroll.getVerticalScrollBar().setUI(
            new GlassScrollBarUI()
        );

        scroll.getVerticalScrollBar().setPreferredSize(
            new Dimension(9, 0)
        );

        scroll.getVerticalScrollBar().setUnitIncrement(18);

        JPanel content = new JPanel(new BorderLayout());

        content.setOpaque(false);

        content.setBorder(
            new EmptyBorder(20, 22, 10, 22)
        );

        content.add(scroll, BorderLayout.CENTER);

        root.add(content, BorderLayout.CENTER);

        // FOOTER
        root.add(createFooter(), BorderLayout.SOUTH);

        setContentPane(root);
    }

    // ==========================================
    // HEADER
    // ==========================================

    private JPanel createHeader(
        Student student,
        List<RecommendationResult> results
    ) {

        JPanel header = new JPanel(new BorderLayout(10, 12));

        header.setBackground(NAVY);

        header.setBorder(
            new EmptyBorder(23, 28, 22, 28)
        );

        JPanel titlePanel = new JPanel();

        titlePanel.setOpaque(false);

        titlePanel.setLayout(
            new BoxLayout(titlePanel, BoxLayout.Y_AXIS)
        );

        JLabel brand = new JLabel("EDUPATH  /  COLLEGE PROGRAM GUIDE");

        brand.setFont(
            new Font("Segoe UI", Font.BOLD, 10)
        );

        brand.setForeground(
            new Color(105, 190, 255)
        );

        JLabel title = new JLabel("Your Best College Matches");

        title.setFont(
            new Font("Segoe UI", Font.BOLD, 27)
        );

        title.setForeground(Color.WHITE);

        JLabel subtitle = new JLabel(
            "Here are the programs that match your profile."
        );

        subtitle.setFont(
            new Font("Segoe UI", Font.PLAIN, 13)
        );

        subtitle.setForeground(
            new Color(185, 204, 232)
        );

        titlePanel.add(brand);
        titlePanel.add(Box.createVerticalStrut(9));
        titlePanel.add(title);
        titlePanel.add(Box.createVerticalStrut(5));
        titlePanel.add(subtitle);

        header.add(titlePanel, BorderLayout.CENTER);

        // STUDENT INFORMATION

        JPanel studentPanel = new JPanel(
            new GridLayout(1, 2, 25, 0)
        );

        studentPanel.setOpaque(false);

        JPanel namePanel = new JPanel();

        namePanel.setOpaque(false);

        namePanel.setLayout(
            new BoxLayout(namePanel, BoxLayout.Y_AXIS)
        );

        JLabel studentLabel = new JLabel("STUDENT");

        studentLabel.setFont(
            new Font("Segoe UI", Font.BOLD, 10)
        );

        studentLabel.setForeground(
            new Color(135, 165, 205)
        );

        JLabel studentName = new JLabel(
            student.getName()
        );

        studentName.setFont(
            new Font("Segoe UI", Font.BOLD, 14)
        );

        studentName.setForeground(Color.WHITE);

        namePanel.add(studentLabel);
        namePanel.add(Box.createVerticalStrut(5));
        namePanel.add(studentName);

        JPanel matchPanel = new JPanel();

        matchPanel.setOpaque(false);

        matchPanel.setLayout(
            new BoxLayout(matchPanel, BoxLayout.Y_AXIS)
        );

        JLabel matchesLabel = new JLabel("PROGRAM MATCHES");

        matchesLabel.setFont(
            new Font("Segoe UI", Font.BOLD, 10)
        );

        matchesLabel.setForeground(
            new Color(135, 165, 205)
        );

        JLabel matchCount = new JLabel(
            results == null ? "0" : String.valueOf(results.size())
        );

        matchCount.setFont(
            new Font("Segoe UI", Font.BOLD, 14)
        );

        matchCount.setForeground(Color.WHITE);

        matchPanel.add(matchesLabel);
        matchPanel.add(Box.createVerticalStrut(5));
        matchPanel.add(matchCount);

        studentPanel.add(namePanel);
        studentPanel.add(matchPanel);

        JPanel bottom = new JPanel(new BorderLayout());

        bottom.setOpaque(false);

        bottom.add(
            new JSeparator() {
                @Override
                protected void paintComponent(Graphics g) {
                    g.setColor(new Color(75, 105, 145));
                    g.fillRect(0, 0, getWidth(), 1);
                }
            },
            BorderLayout.NORTH
        );

        bottom.add(
            studentPanel,
            BorderLayout.CENTER
        );

        bottom.setBorder(
            new EmptyBorder(15, 0, 0, 0)
        );

        header.add(bottom, BorderLayout.SOUTH);

        return header;
    }

    // ==========================================
    // RESULT CARD
    // ==========================================

    private JPanel createResultCard(
        int rank,
        RecommendationResult result
    ) {

        boolean isTopMatch = rank == 1;

        Color cardColor = Color.WHITE;

        GlassCard card = new GlassCard(
            cardColor,
            isTopMatch ? 20 : 16
        );

        card.setLayout(
            new BorderLayout(0, 15)
        );

        card.setBorder(
            new EmptyBorder(19, 21, 19, 21)
        );

        card.setAlignmentX(Component.LEFT_ALIGNMENT);

        CollegeProgram program = result.getProgram();

        // TOP ROW

        JPanel topRow = new JPanel(new BorderLayout());

        topRow.setOpaque(false);

        JLabel rankLabel = new JLabel(
            String.format("%02d   %s", rank, rank == 1
                ? "TOP RECOMMENDATION"
                : "RECOMMENDED PROGRAM")
        );

        rankLabel.setFont(
            new Font("Segoe UI", Font.BOLD, 10)
        );

        rankLabel.setForeground(
            isTopMatch ? BLUE : MUTED
        );

        topRow.add(rankLabel, BorderLayout.WEST);

        if (isTopMatch) {

            JLabel badge = new JLabel("BEST MATCH");

            badge.setFont(
                new Font("Segoe UI", Font.BOLD, 10)
            );

            badge.setForeground(
                new Color(25, 130, 91)
            );

            badge.setOpaque(true);

            badge.setBackground(
                new Color(224, 247, 235)
            );

            badge.setBorder(
                new EmptyBorder(6, 11, 6, 11)
            );

            topRow.add(badge, BorderLayout.EAST);
        }

        // PROGRAM NAME

        JLabel programName = new JLabel(
            program.getName()
        );

        programName.setFont(
            new Font("Segoe UI", Font.BOLD, 20)
        );

        programName.setForeground(TEXT);

        // SCORE

        double score = result.getTotalScore();

        JLabel percentage = new JLabel(
            String.format("%.1f%%", score)
        );

        percentage.setFont(
            new Font("Segoe UI", Font.BOLD, 27)
        );

        percentage.setForeground(
            isTopMatch ? BLUE : new Color(65, 100, 155)
        );

        JLabel matchText = new JLabel("COMPATIBILITY MATCH");

        matchText.setFont(
            new Font("Segoe UI", Font.BOLD, 9)
        );

        matchText.setForeground(MUTED);

        JPanel scorePanel = new JPanel();

        scorePanel.setOpaque(false);

        scorePanel.setLayout(
            new BoxLayout(scorePanel, BoxLayout.Y_AXIS)
        );

        scorePanel.add(percentage);
        scorePanel.add(Box.createVerticalStrut(2));
        scorePanel.add(matchText);

        // SCORE PROGRESS

        ScoreBar totalBar = new ScoreBar(
            score,
            isTopMatch
                ? new Color(48, 126, 220)
                : new Color(100, 145, 205)
        );

        totalBar.setPreferredSize(
            new Dimension(100, 9)
        );

        totalBar.setMaximumSize(
            new Dimension(Integer.MAX_VALUE, 9)
        );

        // DESCRIPTION

        JTextArea description = new JTextArea(
            program.getDescription()
        );

        description.setFont(
            new Font("Segoe UI", Font.PLAIN, 13)
        );

        description.setForeground(
            new Color(87, 101, 125)
        );

        description.setLineWrap(true);
        description.setWrapStyleWord(true);
        description.setEditable(false);
        description.setOpaque(false);

        description.setBorder(
            new EmptyBorder(2, 0, 2, 0)
        );

        // BREAKDOWN TITLE

        JLabel breakdownTitle = new JLabel(
            "COMPATIBILITY BREAKDOWN"
        );

        breakdownTitle.setFont(
            new Font("Segoe UI", Font.BOLD, 10)
        );

        breakdownTitle.setForeground(
            new Color(65, 82, 112)
        );

        JPanel breakdown = new JPanel(
            new GridLayout(0, 2, 20, 12)
        );

        breakdown.setOpaque(false);

        breakdown.add(createScoreRow(
            "Interests", result.getInterestScore(), "30%"
        ));

        breakdown.add(createScoreRow(
            "Skills", result.getSkillScore(), "25%"
        ));

        breakdown.add(createScoreRow(
            "Favorite Subjects", result.getSubjectScore(), "20%"
        ));

        breakdown.add(createScoreRow(
            "Academic Grades", result.getGradeScore(), "15%"
        ));

        breakdown.add(createScoreRow(
            "SHS Strand Alignment", result.getStrandScore(), "10%"
        ));

        // CARD CONTENT

        JPanel center = new JPanel();

        center.setOpaque(false);

        center.setLayout(
            new BoxLayout(center, BoxLayout.Y_AXIS)
        );

        center.add(topRow);
        center.add(Box.createVerticalStrut(13));
        center.add(programName);
        center.add(Box.createVerticalStrut(10));

        center.add(scorePanel);
        center.add(Box.createVerticalStrut(8));

        center.add(totalBar);

        center.add(Box.createVerticalStrut(12));
        center.add(description);

        JSeparator separator = new JSeparator();

        separator.setForeground(
            new Color(226, 232, 242)
        );

        separator.setBackground(
            new Color(226, 232, 242)
        );

        center.add(Box.createVerticalStrut(9));
        center.add(separator);
        center.add(Box.createVerticalStrut(12));
        center.add(breakdownTitle);
        center.add(Box.createVerticalStrut(12));
        center.add(breakdown);

        JSeparator infoSeparator = new JSeparator();
        center.add(Box.createVerticalStrut(14));
        center.add(infoSeparator);
        center.add(Box.createVerticalStrut(12));

        JLabel learningTitle = new JLabel("WHAT YOU CAN LEARN IN THIS COURSE");
        learningTitle.setFont(new Font("Segoe UI", Font.BOLD, 10));
        learningTitle.setForeground(new Color(65, 82, 112));
        center.add(learningTitle);
        center.add(Box.createVerticalStrut(7));
        JTextArea learningText = new JTextArea("• " + String.join("\n• ", program.getCoreLearnings()));
        learningText.setEditable(false); learningText.setOpaque(false);
        learningText.setLineWrap(true); learningText.setWrapStyleWord(true);
        learningText.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        learningText.setForeground(TEXT);
        center.add(learningText);

        center.add(Box.createVerticalStrut(12));
        JLabel jobsTitle = new JLabel("POSSIBLE CAREER OPPORTUNITIES");
        jobsTitle.setFont(new Font("Segoe UI", Font.BOLD, 10));
        jobsTitle.setForeground(new Color(65, 82, 112));
        center.add(jobsTitle);
        center.add(Box.createVerticalStrut(7));
        JTextArea jobsText = new JTextArea("• " + String.join("\n• ", program.getPossibleJobs()));
        jobsText.setEditable(false); jobsText.setOpaque(false);
        jobsText.setLineWrap(true); jobsText.setWrapStyleWord(true);
        jobsText.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        jobsText.setForeground(TEXT);
        center.add(jobsText);

        // Suggestions are derived only from the recommended program's existing skill tags.
        java.util.List<String> missingSkills = new java.util.ArrayList<>();
        for (String skill : new java.util.TreeSet<String>(program.getSkills())) {
            if (!studentProfile.getSkills().contains(skill)) missingSkills.add(skill);
        }

        center.add(Box.createVerticalStrut(14));
        JLabel suggestedSkillsTitle = new JLabel("SUGGESTED SKILLS TO IMPROVE");
        suggestedSkillsTitle.setFont(new Font("Segoe UI", Font.BOLD, 10));
        suggestedSkillsTitle.setForeground(new Color(65, 82, 112));
        center.add(suggestedSkillsTitle);
        center.add(Box.createVerticalStrut(7));

        JTextArea suggestedSkillsText;
        if (missingSkills.isEmpty()) {
            suggestedSkillsText = new JTextArea(
                "Your selected skills already cover the skills listed for this program.");
        } else {
            StringBuilder suggestions = new StringBuilder();
            for (String skill : missingSkills) {
                suggestions.append("• ").append(skill)
                    .append(" — This skill is included in the program's existing skill requirements and can help prepare you for its coursework.\n");
            }
            suggestedSkillsText = new JTextArea(suggestions.toString().trim());
        }
        suggestedSkillsText.setEditable(false);
        suggestedSkillsText.setOpaque(false);
        suggestedSkillsText.setLineWrap(true);
        suggestedSkillsText.setWrapStyleWord(true);
        suggestedSkillsText.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        suggestedSkillsText.setForeground(TEXT);
        center.add(suggestedSkillsText);

        center.add(Box.createVerticalStrut(15));
        JButton takeQuiz = new JButton("Take Course Quiz");
        takeQuiz.setFont(new Font("Segoe UI", Font.BOLD, 12));
        takeQuiz.setForeground(Color.WHITE);
        takeQuiz.setBackground(BLUE);
        takeQuiz.setFocusPainted(false);
        takeQuiz.setBorderPainted(false);
        takeQuiz.setOpaque(true);
        takeQuiz.setCursor(new Cursor(Cursor.HAND_CURSOR));
        takeQuiz.setBorder(new EmptyBorder(10, 18, 10, 18));
        takeQuiz.setAlignmentX(Component.LEFT_ALIGNMENT);
        takeQuiz.addActionListener(e -> {
            CourseQuizDialog quiz = new CourseQuizDialog(this, program);
            quiz.setVisible(true);
        });
        center.add(takeQuiz);

        card.add(center, BorderLayout.CENTER);

        card.setMaximumSize(
            new Dimension(Integer.MAX_VALUE, Integer.MAX_VALUE)
        );

        return card;
    }

    // ==========================================
    // INDIVIDUAL SCORE ROW
    // ==========================================

    private JPanel createScoreRow(
        String name,
        double value,
        String weight
    ) {

        JPanel panel = new JPanel();

        panel.setOpaque(false);

        panel.setLayout(
            new BoxLayout(panel, BoxLayout.Y_AXIS)
        );

        JPanel labels = new JPanel(
            new BorderLayout()
        );

        labels.setOpaque(false);

        JLabel title = new JLabel(name);

        title.setFont(
            new Font("Segoe UI", Font.PLAIN, 11)
        );

        title.setForeground(TEXT);

        JLabel percentage = new JLabel(
            String.format("%.1f%%  ·  %s", value, weight)
        );

        percentage.setFont(
            new Font("Segoe UI", Font.BOLD, 10)
        );

        percentage.setForeground(
            new Color(76, 105, 148)
        );

        labels.add(title, BorderLayout.WEST);
        labels.add(percentage, BorderLayout.EAST);

        ScoreBar bar = new ScoreBar(
            value,
            new Color(88, 151, 218)
        );

        bar.setPreferredSize(
            new Dimension(100, 6)
        );

        bar.setMaximumSize(
            new Dimension(Integer.MAX_VALUE, 6)
        );

        panel.add(labels);
        panel.add(Box.createVerticalStrut(7));
        panel.add(bar);

        return panel;
    }

    // ==========================================
    // FOOTER
    // ==========================================

    private JPanel createFooter() {

        JPanel footer = new JPanel(
            new BorderLayout(12, 12)
        );

        footer.setBackground(
            new Color(235, 241, 250)
        );

        footer.setBorder(
            new EmptyBorder(10, 22, 19, 22)
        );

        JTextArea disclaimer = new JTextArea(
            "IMPORTANT: These recommendations are for educational guidance only. " +
            "They are based on the information you provided and do not determine " +
            "admission, qualification, or acceptance into any college program. " +
            "Check each college's official admission requirements and speak " +
            "with a guidance counselor."
        );

        disclaimer.setFont(
            new Font("Segoe UI", Font.PLAIN, 11)
        );

        disclaimer.setForeground(
            new Color(115, 91, 45)
        );

        disclaimer.setBackground(
            new Color(255, 248, 226)
        );

        disclaimer.setLineWrap(true);
        disclaimer.setWrapStyleWord(true);
        disclaimer.setEditable(false);

        disclaimer.setBorder(
            new EmptyBorder(11, 14, 11, 14)
        );

        footer.add(disclaimer, BorderLayout.CENTER);

        JPanel actions = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        actions.setOpaque(false);

        JButton compare = new JButton("Compare Recommended Programs");
        compare.setFont(new Font("Segoe UI", Font.BOLD, 13));
        compare.setForeground(Color.WHITE);
        compare.setBackground(new Color(55, 95, 175));
        compare.setFocusPainted(false);
        compare.setBorderPainted(false);
        compare.setOpaque(true);
        compare.setBorder(new EmptyBorder(12, 18, 12, 18));
        compare.setCursor(new Cursor(Cursor.HAND_CURSOR));
        compare.setEnabled(recommendationResults.size() >= 2);
        compare.addActionListener(e -> new CourseComparisonDialog(
            (Frame) getOwner(), recommendationResults, true
        ).setVisible(true));

        JButton close = new JButton("Close Results");

        close.setFont(
            new Font("Segoe UI", Font.BOLD, 13)
        );

        close.setForeground(Color.WHITE);

        close.setBackground(
            new Color(49, 101, 183)
        );

        close.setFocusPainted(false);
        close.setBorderPainted(false);
        close.setOpaque(true);

        close.setCursor(
            new Cursor(Cursor.HAND_CURSOR)
        );

        close.setBorder(
            new EmptyBorder(12, 25, 12, 25)
        );

        close.addActionListener(e -> dispose());

        actions.add(compare);
        actions.add(close);
        footer.add(actions, BorderLayout.SOUTH);

        return footer;
    }

    // ==========================================
    // CUSTOM PROGRESS BAR
    // ==========================================

    private static class ScoreBar extends JPanel {

        private final double value;
        private final Color fillColor;

        public ScoreBar(
            double value,
            Color fillColor
        ) {

            this.value = Math.max(0, Math.min(100, value));

            this.fillColor = fillColor;

            setOpaque(false);
        }

        @Override
        protected void paintComponent(Graphics g) {

            super.paintComponent(g);

            Graphics2D g2 = (Graphics2D) g.create();

            g2.setRenderingHint(
                RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON
            );

            int width = getWidth();
            int height = getHeight();

            g2.setColor(
                new Color(226, 233, 243)
            );

            g2.fillRoundRect(
                0, 0, width, height, height, height
            );

            int filledWidth = (int)(
                width * value / 100.0
            );

            if (filledWidth > 0) {

                g2.setColor(fillColor);

                g2.fillRoundRect(
                    0, 0,
                    filledWidth, height,
                    height, height
                );
            }

            g2.dispose();
        }
    }

    // ==========================================
    // GLASS CARD
    // ==========================================

    private static class GlassCard extends JPanel {

        private final Color background;
        private final int radius;

        public GlassCard(
            Color background,
            int radius
        ) {

            this.background = background;
            this.radius = radius;

            setOpaque(false);
        }

        @Override
        protected void paintComponent(Graphics g) {

            super.paintComponent(g);

            Graphics2D g2 = (Graphics2D) g.create();

            g2.setRenderingHint(
                RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON
            );

            // Soft shadow

            g2.setColor(
                new Color(30, 55, 95, 18)
            );

            g2.fillRoundRect(
                2, 3,
                getWidth() - 3,
                getHeight() - 3,
                radius, radius
            );

            // Main surface

            g2.setColor(background);

            g2.fillRoundRect(
                0, 0,
                getWidth() - 4,
                getHeight() - 5,
                radius, radius
            );

            // Glass gradient

            g2.setPaint(
                new GradientPaint(
                    0, 0,
                    new Color(255, 255, 255, 180),
                    0, getHeight(),
                    new Color(238, 245, 255, 90)
                )
            );

            g2.fillRoundRect(
                1, 1,
                getWidth() - 6,
                getHeight() - 7,
                radius, radius
            );

            // Border

            g2.setColor(
                new Color(255, 255, 255, 230)
            );

            g2.setStroke(
                new BasicStroke(1.2f)
            );

            g2.drawRoundRect(
                0, 0,
                getWidth() - 4,
                getHeight() - 5,
                radius, radius
            );

            g2.dispose();
        }
    }

    // ==========================================
    // TRANSPARENT SCROLLBAR
    // ==========================================

    private static class GlassScrollBarUI
        extends BasicScrollBarUI {

        @Override
        protected JButton createDecreaseButton(
            int orientation
        ) {

            return createEmptyButton();
        }

        @Override
        protected JButton createIncreaseButton(
            int orientation
        ) {

            return createEmptyButton();
        }

        private JButton createEmptyButton() {

            JButton button = new JButton();

            button.setPreferredSize(
                new Dimension(0, 0)
            );

            button.setMinimumSize(
                new Dimension(0, 0)
            );

            button.setMaximumSize(
                new Dimension(0, 0)
            );

            button.setOpaque(false);
            button.setBorderPainted(false);
            button.setFocusable(false);

            return button;
        }

        @Override
        protected void paintTrack(
            Graphics g,
            JComponent c,
            Rectangle bounds
        ) {

            // Transparent track
        }

        @Override
        protected void paintThumb(
            Graphics g,
            JComponent c,
            Rectangle bounds
        ) {

            if (bounds.isEmpty() ||
                !scrollbar.isEnabled()) {

                return;
            }

            Graphics2D g2 = (Graphics2D) g.create();

            g2.setRenderingHint(
                RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON
            );

            Color color = isDragging
                ? new Color(80, 140, 210, 210)
                : new Color(110, 150, 200, 125);

            int width = 6;

            int x = bounds.x +
                (bounds.width - width) / 2;

            g2.setColor(color);

            g2.fillRoundRect(
                x,
                bounds.y + 2,
                width,
                Math.max(0, bounds.height - 4),
                10, 10
            );

            g2.dispose();
        }
    }
}
