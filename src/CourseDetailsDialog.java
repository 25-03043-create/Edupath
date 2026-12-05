package edupath;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class CourseDetailsDialog extends JDialog {
    private static final Color NAVY = new Color(8, 27, 61);
    private static final Color BLUE = new Color(37, 112, 235);
    private static final Color TEXT = new Color(39, 55, 82);
    private static final Color MUTED = new Color(105, 122, 149);
    private static final Color CANVAS = new Color(242, 247, 255);
    private static final Color LINE = new Color(222, 232, 247);

    public CourseDetailsDialog(Window owner, CollegeProgram program) {
        super(owner, "Program Details | EduPath", ModalityType.APPLICATION_MODAL);
        setSize(760, 720);
        setMinimumSize(new Dimension(620, 580));
        setLocationRelativeTo(owner);

        JPanel root = new JPanel(new BorderLayout());
        root.setBackground(CANVAS);

        root.add(createHero(program), BorderLayout.NORTH);

        JPanel content = new JPanel();
        content.setOpaque(false);
        content.setBorder(new EmptyBorder(22, 26, 24, 26));
        content.setLayout(new BoxLayout(content, BoxLayout.Y_AXIS));

        addSection(content, "ABOUT THIS PROGRAM", program.getDescription());
        addInfoCards(content, program);
        addBulletSection(content, "WHAT YOU'LL LEARN", program.getCoreLearnings());
        addCareerSection(content, "POSSIBLE CAREER PATHS", program.getPossibleJobs());
        addBulletSection(content, "RELATED SENIOR HIGH SCHOOL STRANDS",
                new ArrayList<>(program.getRelatedStrands()));

        JScrollPane scroll = new JScrollPane(content);
        scroll.setBorder(null);
        scroll.setOpaque(false);
        scroll.getViewport().setOpaque(false);
        scroll.getVerticalScrollBar().setUnitIncrement(18);
        scroll.getVerticalScrollBar().setPreferredSize(new Dimension(9, 0));
        root.add(scroll, BorderLayout.CENTER);

        JPanel footer = new JPanel(new BorderLayout(12, 0));
        footer.setBackground(Color.WHITE);
        footer.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(1, 0, 0, 0, LINE),
                new EmptyBorder(12, 22, 12, 22)));

        JLabel note = new JLabel("ⓘ  Program information is a general guide. Check with your chosen college for official details.");
        note.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        note.setForeground(MUTED);

        JButton close = new JButton("Done");
        close.setFont(new Font("Segoe UI", Font.BOLD, 13));
        close.setForeground(Color.WHITE);
        close.setBackground(BLUE);
        close.setFocusPainted(false);
        close.setBorderPainted(false);
        close.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        close.setBorder(new EmptyBorder(11, 28, 11, 28));
        close.addActionListener(e -> dispose());

        footer.add(note, BorderLayout.CENTER);
        footer.add(close, BorderLayout.EAST);
        root.add(footer, BorderLayout.SOUTH);

        setContentPane(root);
    }

    private JPanel createHero(CollegeProgram p) {
        JPanel hero = new JPanel();
        hero.setLayout(new BoxLayout(hero, BoxLayout.Y_AXIS));
        hero.setBackground(NAVY);
        hero.setBorder(new EmptyBorder(25, 30, 26, 30));

        JLabel crumb = new JLabel("EDUPATH   /   PROGRAM DIRECTORY");
        crumb.setFont(new Font("Segoe UI", Font.BOLD, 10));
        crumb.setForeground(new Color(137, 194, 255));
        crumb.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel code = new JLabel(p.getCode());
        code.setFont(new Font("Segoe UI", Font.BOLD, 34));
        code.setForeground(Color.WHITE);
        code.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel name = new JLabel(p.getName());
        name.setFont(new Font("Segoe UI", Font.PLAIN, 17));
        name.setForeground(new Color(220, 233, 252));
        name.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel badge = new JLabel("  ◆  COLLEGE PROGRAM");
        badge.setFont(new Font("Segoe UI", Font.BOLD, 10));
        badge.setForeground(new Color(220, 238, 255));
        badge.setOpaque(true);
        badge.setBackground(new Color(37, 112, 235));
        badge.setBorder(new EmptyBorder(7, 10, 7, 10));

        hero.add(crumb);
        hero.add(Box.createVerticalStrut(13));
        hero.add(code);
        hero.add(Box.createVerticalStrut(3));
        hero.add(name);
        hero.add(Box.createVerticalStrut(14));
        badge.setAlignmentX(Component.LEFT_ALIGNMENT);
        hero.add(badge);
        return hero;
    }

    private void addSection(JPanel parent, String title, String body) {
        JPanel card = cardPanel();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.add(heading(title));
        JTextArea description = new JTextArea(body);
        description.setEditable(false);
        description.setLineWrap(true);
        description.setWrapStyleWord(true);
        description.setOpaque(false);
        description.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        description.setForeground(TEXT);
        description.setBorder(new EmptyBorder(8, 0, 0, 0));
        description.setAlignmentX(Component.LEFT_ALIGNMENT);
        description.setMargin(new Insets(0, 0, 0, 0));
        card.add(description);
        addCard(parent, card);
    }

    private void addInfoCards(JPanel parent, CollegeProgram p) {
        JPanel row = new JPanel(new GridLayout(1, 3, 12, 0));
        row.setOpaque(false);
        row.setAlignmentX(Component.LEFT_ALIGNMENT);
        row.add(infoCard("KEY INTERESTS", p.getInterests()));
        row.add(infoCard("CORE SKILLS", p.getSkills()));
        row.add(infoCard("FAVORITE SUBJECTS", p.getSubjects()));
        row.setMaximumSize(new Dimension(Integer.MAX_VALUE, 150));
        parent.add(row);
        parent.add(Box.createVerticalStrut(14));
    }

    private JPanel infoCard(String title, java.util.Set<String> values) {
        JPanel card = cardPanel();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.add(heading(title));
        List<String> sorted = new ArrayList<>(values);
        Collections.sort(sorted);
        String joined = String.join("  •  ", sorted);
        JTextArea text = new JTextArea(joined);
        text.setEditable(false);
        text.setLineWrap(true);
        text.setWrapStyleWord(true);
        text.setOpaque(false);
        text.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        text.setForeground(TEXT);
        text.setBorder(new EmptyBorder(8, 0, 0, 0));
        text.setAlignmentX(Component.LEFT_ALIGNMENT);
        text.setMargin(new Insets(0, 0, 0, 0));
        card.add(text);
        return card;
    }

    private void addBulletSection(JPanel parent, String title, List<String> items) {
        JPanel card = cardPanel();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.add(heading(title));
        for (String item : items) {
            JPanel line = new JPanel(new BorderLayout(10, 0));
            line.setOpaque(false);
            line.setAlignmentX(Component.LEFT_ALIGNMENT);
            JLabel dot = new JLabel("✓");
            dot.setFont(new Font("Segoe UI", Font.BOLD, 13));
            dot.setForeground(BLUE);
            JLabel text = new JLabel("<html><div style='width:560px'>" + escape(item) + "</div></html>");
            text.setFont(new Font("Segoe UI", Font.PLAIN, 12));
            text.setForeground(TEXT);
            text.setHorizontalAlignment(SwingConstants.LEFT);
            line.add(dot, BorderLayout.WEST);
            line.add(text, BorderLayout.CENTER);
            line.setBorder(new EmptyBorder(7, 0, 7, 0));
            card.add(line);
            card.add(new JSeparator());
        }
        addCard(parent, card);
    }

    private void addCareerSection(JPanel parent, String title, List<String> jobs) {
        JPanel card = cardPanel();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.add(heading(title));
        JPanel chips = new JPanel(new FlowLayout(FlowLayout.LEFT, 7, 8));
        chips.setOpaque(false);
        for (String job : jobs) {
            JLabel chip = new JLabel(job);
            chip.setFont(new Font("Segoe UI", Font.BOLD, 11));
            chip.setForeground(new Color(28, 83, 160));
            chip.setOpaque(true);
            chip.setBackground(new Color(232, 241, 255));
            chip.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(new Color(195, 217, 250)),
                    new EmptyBorder(8, 11, 8, 11)));
            chips.add(chip);
        }
        chips.setAlignmentX(Component.LEFT_ALIGNMENT);
        card.add(chips);
        addCard(parent, card);
    }

    private JPanel cardPanel() {
        JPanel panel = new JPanel();
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(LINE),
                new EmptyBorder(16, 18, 16, 18)));
        panel.setAlignmentX(Component.LEFT_ALIGNMENT);
        return panel;
    }

    private void addCard(JPanel parent, JPanel card) {
        card.setMaximumSize(new Dimension(Integer.MAX_VALUE, Integer.MAX_VALUE));
        parent.add(card);
        parent.add(Box.createVerticalStrut(14));
    }

    private JLabel heading(String value) {
        JLabel label = new JLabel(value);
        label.setFont(new Font("Segoe UI", Font.BOLD, 12));
        label.setForeground(BLUE);
        label.setBorder(new EmptyBorder(0, 0, 3, 0));
        label.setAlignmentX(Component.LEFT_ALIGNMENT);
        label.setHorizontalAlignment(SwingConstants.LEFT);
        return label;
    }

    private String escape(String value) {
        return value.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;");
    }
}
