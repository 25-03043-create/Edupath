package edupath;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.util.LinkedHashMap;
import java.util.Map;

public class EditProfileDialog extends JDialog {
    private static final Color NAVY = new Color(12, 31, 65);
    private static final Color BLUE = new Color(55, 112, 195);
    private final JTextField name = new JTextField(22);
    private final JComboBox<String> strand = new JComboBox<>(new String[]{
            "STEM", "ABM", "HUMSS", "GAS", "TVL-ICT", "TVL-H.E.", "TVL"});
    private final Map<String, JCheckBox> interests = new LinkedHashMap<>();
    private final Map<String, JCheckBox> skills = new LinkedHashMap<>();
    private final Map<String, JCheckBox> subjects = new LinkedHashMap<>();
    private final Map<String, JTextField> grades = new LinkedHashMap<>();

    public EditProfileDialog(Frame owner, JTextField currentName,
            JComboBox<String> currentStrand,
            Map<String, JCheckBox> currentInterests,
            Map<String, JCheckBox> currentSkills,
            Map<String, JCheckBox> currentSubjects,
            Map<String, JTextField> currentGrades) {
        super(owner, "EduPath | Edit Student Profile", true);
        setSize(790, 760);
        setMinimumSize(new Dimension(680, 620));
        setLocationRelativeTo(owner);

        name.setText(currentName.getText());
        strand.setSelectedItem(currentStrand.getSelectedItem());
        copyChecks(currentInterests, interests);
        copyChecks(currentSkills, skills);
        copyChecks(currentSubjects, subjects);
        currentGrades.forEach((key, value) -> grades.put(key, new JTextField(value.getText(), 5)));

        JPanel root = new JPanel(new BorderLayout());
        root.setBackground(new Color(241, 246, 253));
        JPanel header = new JPanel();
        header.setBackground(NAVY);
        header.setLayout(new BoxLayout(header, BoxLayout.Y_AXIS));
        header.setBorder(new EmptyBorder(21, 26, 20, 26));
        JLabel eyebrow = new JLabel("STUDENT ACCOUNT");
        eyebrow.setForeground(new Color(126, 193, 255));
        eyebrow.setFont(new Font("Segoe UI", Font.BOLD, 10));
        JLabel title = new JLabel("Edit Your Profile");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Segoe UI", Font.BOLD, 25));
        JLabel sub = new JLabel("Update your details and assessment preferences.");
        sub.setForeground(new Color(205, 220, 242));
        sub.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        header.add(eyebrow); header.add(Box.createVerticalStrut(7));
        header.add(title); header.add(Box.createVerticalStrut(4)); header.add(sub);
        root.add(header, BorderLayout.NORTH);

        JPanel form = new JPanel();
        form.setOpaque(false);
        form.setBorder(new EmptyBorder(18, 24, 18, 24));
        form.setLayout(new BoxLayout(form, BoxLayout.Y_AXIS));

        JPanel identity = section("PERSONAL INFORMATION");
        JPanel identityGrid = new JPanel(new GridLayout(2, 2, 12, 7));
        identityGrid.setOpaque(false);
        identityGrid.add(label("Full Name"));
        identityGrid.add(label("Senior High School Strand"));
        style(name); style(strand);
        identityGrid.add(name); identityGrid.add(strand);
        identity.add(identityGrid);
        form.add(identity); form.add(Box.createVerticalStrut(10));

        addCheckSection(form, "INTERESTS", interests);
        addCheckSection(form, "SKILLS", skills);
        addCheckSection(form, "FAVORITE SUBJECTS", subjects);

        JPanel gradeSection = section("ACADEMIC GRADES  •  0–100");
        JPanel gradeGrid = new JPanel(new GridLayout(0, 4, 10, 8));
        gradeGrid.setOpaque(false);
        for (Map.Entry<String, JTextField> entry : grades.entrySet()) {
            gradeGrid.add(label(entry.getKey()));
            style(entry.getValue());
            gradeGrid.add(entry.getValue());
        }
        gradeSection.add(gradeGrid);
        form.add(gradeSection);

        JScrollPane scroll = new JScrollPane(form);
        scroll.setBorder(null);
        scroll.getViewport().setBackground(new Color(241, 246, 253));
        scroll.getVerticalScrollBar().setUnitIncrement(16);
        root.add(scroll, BorderLayout.CENTER);

        JButton cancel = new JButton("Cancel");
        cancel.addActionListener(e -> dispose());
        JButton save = new JButton("Save Changes");
        save.setForeground(Color.WHITE);
        save.setBackground(BLUE);
        save.setFont(new Font("Segoe UI", Font.BOLD, 13));
        save.setFocusPainted(false);
        save.setBorder(new EmptyBorder(10, 18, 10, 18));
        save.addActionListener(e -> saveChanges(currentName, currentStrand,
                currentInterests, currentSkills, currentSubjects, currentGrades));
        JPanel actions = new JPanel(new FlowLayout(FlowLayout.RIGHT, 9, 9));
        actions.setBackground(Color.WHITE);
        actions.add(cancel); actions.add(save);
        root.add(actions, BorderLayout.SOUTH);
        setContentPane(root);
    }

    private void copyChecks(Map<String, JCheckBox> source, Map<String, JCheckBox> target) {
        source.forEach((key, value) -> target.put(key, new JCheckBox(key, value.isSelected())));
    }

    private void addCheckSection(JPanel form, String title, Map<String, JCheckBox> checks) {
        JPanel section = section(title + "  •  SELECT UP TO 5");
        JPanel grid = new JPanel(new GridLayout(0, 3, 8, 5));
        grid.setOpaque(false);
        checks.values().forEach(check -> {
            check.setOpaque(false);
            check.setFont(new Font("Segoe UI", Font.PLAIN, 12));
            grid.add(check);
        });
        section.add(grid);
        form.add(section);
        form.add(Box.createVerticalStrut(10));
    }

    private JPanel section(String title) {
        JPanel panel = new JPanel(new BorderLayout(0, 10));
        panel.setOpaque(true);
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(220, 229, 241)),
                new EmptyBorder(13, 15, 13, 15)));
        JLabel heading = label(title);
        heading.setForeground(BLUE);
        panel.add(heading, BorderLayout.NORTH);
        return panel;
    }

    private JLabel label(String value) {
        JLabel label = new JLabel(value);
        label.setFont(new Font("Segoe UI", Font.BOLD, 11));
        label.setForeground(new Color(43, 57, 82));
        return label;
    }

    private void style(JComponent field) {
        field.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        field.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(211, 222, 238)),
                new EmptyBorder(7, 9, 7, 9)));
    }

    private void saveChanges(JTextField currentName, JComboBox<String> currentStrand,
            Map<String, JCheckBox> currentInterests, Map<String, JCheckBox> currentSkills,
            Map<String, JCheckBox> currentSubjects, Map<String, JTextField> currentGrades) {
        if (name.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter your full name.",
                    "Missing Information", JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (!validChecks(interests) || !validChecks(skills) || !validChecks(subjects)) {
            JOptionPane.showMessageDialog(this, "Select at least one option in each section (maximum 5).",
                    "Check Your Selections", JOptionPane.WARNING_MESSAGE);
            return;
        }
        for (Map.Entry<String, JTextField> entry : grades.entrySet()) {
            try {
                double value = Double.parseDouble(entry.getValue().getText().trim());
                if (value < 0 || value > 100) throw new NumberFormatException();
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Enter a valid grade from 0 to 100 for " +
                        entry.getKey() + ".", "Invalid Grade", JOptionPane.WARNING_MESSAGE);
                entry.getValue().requestFocus();
                return;
            }
        }
        currentName.setText(name.getText().trim());
        currentStrand.setSelectedItem(strand.getSelectedItem());
        applyChecks(interests, currentInterests);
        applyChecks(skills, currentSkills);
        applyChecks(subjects, currentSubjects);
        grades.forEach((key, value) -> currentGrades.get(key).setText(value.getText().trim()));
        dispose();
    }

    private boolean validChecks(Map<String, JCheckBox> checks) {
        long count = checks.values().stream().filter(JCheckBox::isSelected).count();
        return count > 0 && count <= 5;
    }

    private void applyChecks(Map<String, JCheckBox> source, Map<String, JCheckBox> target) {
        source.forEach((key, value) -> target.get(key).setSelected(value.isSelected()));
    }
}
