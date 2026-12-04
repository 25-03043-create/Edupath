
package edupath;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.plaf.basic.BasicScrollBarUI;
import java.awt.*;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

public class EduPathFrame extends JFrame {

    private final Color NAVY = new Color(30, 48, 85);
    private final Color BLUE = new Color(55, 95, 175);
    private final Color TEXT = new Color(45, 55, 75);
    private final Color MUTED = new Color(115, 125, 145);

    private final JTextField nameField = new JTextField(22);

    private final JComboBox<String> strandBox = new JComboBox<>(new String[]{
        "STEM", "ABM", "HUMSS", "GAS",
        "TVL-ICT", "TVL-H.E.", "TVL"
    });

    private final Map<String, JCheckBox> interestChecks = new LinkedHashMap<>();
    private final Map<String, JCheckBox> skillChecks = new LinkedHashMap<>();
    private final Map<String, JCheckBox> subjectChecks = new LinkedHashMap<>();
    private final Map<String, JTextField> gradeFields = new LinkedHashMap<>();

    private final RecommendationEngine engine = new RecommendationEngine();
    private final ArrayList<CollegeProgram> savedPrograms = new ArrayList<>();

    // Temporary profiles: stored only in memory while EduPath is running.
    private final ArrayList<Student> savedProfiles = new ArrayList<>();
    // Keeps the exact saved object selected for editing until another profile is selected.
    private Student selectedProfileForEditing;
    // True only after the user explicitly chooses Edit Selected Profile.
    // A normal Save Profile must never reuse the last saved profile as its target.
    private boolean editingSelectedProfile = false;

    public EduPathFrame() {

        setTitle("EduPath | College Program Guide");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1000, 800);
        setMinimumSize(new Dimension(850, 700));
        setLocationRelativeTo(null);

        BackgroundPanel root = new BackgroundPanel();
        root.setLayout(new BorderLayout(0, 18));
        root.setBorder(new EmptyBorder(22, 28, 22, 28));

        root.add(createHeader(), BorderLayout.NORTH);

        JPanel form = new JPanel();
        form.setOpaque(false);
        form.setLayout(new BoxLayout(form, BoxLayout.Y_AXIS));

        addSection(form, createProfilePanel());

        addSection(form, createSelectionPanel(
            "02", "Your Interests",
            "Select the activities and fields that interest you.",
            new String[]{
                "Technology", "Computers", "Creating digital solutions",
                "Solving puzzles", "Business", "Working with numbers",
                "Organizing information", "Helping people", "Human behavior",
                "Research", "Teaching", "Communication", "Travel",
                "Public safety", "Investigation"
            },
            interestChecks
        ));

        addSection(form, createSelectionPanel(
            "03", "Your Skills",
            "Choose the abilities that describe your strengths.",
            new String[]{
                "Problem-solving", "Computer skills", "Attention to detail",
                "Logical thinking", "Mathematics", "Communication",
                "Organization", "Empathy", "Critical thinking", "Creativity"
            },
            skillChecks
        ));

        addSection(form, createSelectionPanel(
            "04", "Favorite Subjects",
            "Select the subjects you enjoy studying.",
            new String[]{
                "ICT", "Mathematics", "Science", "Business",
                "English", "Social Science", "Filipino"
            },
            subjectChecks
        ));

        addSection(form, createGradesPanel());

        // SCROLL PANE

        JScrollPane scroll = new JScrollPane(form);

        scroll.setBorder(null);
        scroll.setOpaque(false);
        scroll.getViewport().setOpaque(false);

        scroll.setHorizontalScrollBarPolicy(
            JScrollPane.HORIZONTAL_SCROLLBAR_NEVER
        );

        scroll.setVerticalScrollBarPolicy(
            JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED
        );

        // LIQUID GLASS SCROLLBAR

        JScrollBar verticalBar = scroll.getVerticalScrollBar();

        verticalBar.setUI(new GlassScrollBarUI());
        verticalBar.setPreferredSize(new Dimension(9, 0));
        verticalBar.setOpaque(false);
        verticalBar.setUnitIncrement(20);

        scroll.setVerticalScrollBar(verticalBar);

        root.add(scroll, BorderLayout.CENTER);
        root.add(createFooter(), BorderLayout.SOUTH);

        setContentPane(root);
    }

    // ==========================================
    // BACKGROUND IMAGE
    // ==========================================

    private class BackgroundPanel extends JPanel {

        private final Image backgroundImage;

        public BackgroundPanel() {

            ImageIcon icon = new ImageIcon(
                "edupath/edupath-background.jpg"
            );

            backgroundImage = icon.getImage();

            setOpaque(true);
            setBackground(NAVY);
        }

        @Override
        protected void paintComponent(Graphics g) {

            super.paintComponent(g);

            int imageWidth = backgroundImage.getWidth(this);
            int imageHeight = backgroundImage.getHeight(this);

            if (imageWidth <= 0 || imageHeight <= 0) {
                return;
            }

            Graphics2D g2 = (Graphics2D) g.create();

            g2.setRenderingHint(
                RenderingHints.KEY_INTERPOLATION,
                RenderingHints.VALUE_INTERPOLATION_BILINEAR
            );

            double scale = Math.max(
                (double) getWidth() / imageWidth,
                (double) getHeight() / imageHeight
            );

            int scaledWidth = (int) (imageWidth * scale);
            int scaledHeight = (int) (imageHeight * scale);

            int x = (getWidth() - scaledWidth) / 2;
            int y = (getHeight() - scaledHeight) / 2;

            g2.drawImage(
                backgroundImage,
                x, y,
                scaledWidth, scaledHeight,
                this
            );

            // Dark overlay

            g2.setColor(new Color(5, 18, 45, 35));

            g2.fillRect(
                0, 0,
                getWidth(),
                getHeight()
            );

            g2.dispose();
        }
    }

    // ==========================================
    // HEADER
    // ==========================================

    private JPanel createHeader() {

        JPanel panel = new JPanel(new BorderLayout());

        panel.setOpaque(false);
        panel.setBorder(new EmptyBorder(0, 0, 5, 0));

        JPanel texts = new JPanel();

        texts.setOpaque(false);

        texts.setLayout(
            new BoxLayout(texts, BoxLayout.Y_AXIS)
        );

        JLabel smallTitle = new JLabel(
            "COLLEGE PROGRAM DISCOVERY"
        );

        smallTitle.setFont(
            new Font("Segoe UI", Font.BOLD, 11)
        );

        smallTitle.setForeground(
            new Color(105, 190, 255)
        );

        JLabel title = new JLabel("EduPath");

        title.setFont(
            new Font("Segoe UI", Font.BOLD, 36)
        );

        title.setForeground(Color.WHITE);

        JLabel subtitle = new JLabel(
            "Find a college program that matches your interests and strengths."
        );

        subtitle.setFont(
            new Font("Segoe UI", Font.PLAIN, 14)
        );

        subtitle.setForeground(
            new Color(220, 230, 245)
        );

        texts.add(smallTitle);
        texts.add(Box.createVerticalStrut(5));
        texts.add(title);
        texts.add(Box.createVerticalStrut(3));
        texts.add(subtitle);

        JPanel quickActions = new JPanel();
        quickActions.setOpaque(false);
        quickActions.setLayout(new BoxLayout(quickActions, BoxLayout.Y_AXIS));

        JLabel version = new JLabel("STUDENT DASHBOARD");
        version.setFont(new Font("Segoe UI", Font.BOLD, 10));
        version.setForeground(new Color(215, 230, 250));
        version.setAlignmentX(Component.RIGHT_ALIGNMENT);

        JButton explore = new JButton("Explore Courses");
        styleHeaderButton(explore, new Color(55, 112, 195), Color.WHITE);
        explore.addActionListener(e ->
            new CoursesDialog(this, ProgramRepository.getPrograms()).setVisible(true)
        );

        JButton saved = new JButton("Saved Programs");
        styleHeaderButton(saved, new Color(235, 241, 250), NAVY);
        saved.addActionListener(e -> new SavedProgramsDialog(this, savedPrograms, ProgramRepository.getPrograms()).setVisible(true));

        quickActions.add(version);
        quickActions.add(Box.createVerticalStrut(8));
        quickActions.add(explore);
        quickActions.add(Box.createVerticalStrut(6));
        quickActions.add(saved);

        panel.add(texts, BorderLayout.CENTER);
        panel.add(quickActions, BorderLayout.EAST);

        return panel;
    }

    // ==========================================
    // STUDENT PROFILE
    // ==========================================

    private JPanel createProfilePanel() {

        JPanel panel = createCard(
            "01",
            "Student Profile",
            "Tell us a little about yourself."
        );

        JPanel fields = new JPanel(
            new GridLayout(2, 2, 15, 8)
        );

        fields.setOpaque(false);

        fields.add(createLabel("Full Name"));

        fields.add(
            createLabel("Senior High School Strand")
        );

        styleTextField(nameField);
        styleComboBox(strandBox);

        fields.add(nameField);
        fields.add(strandBox);

        panel.add(fields, BorderLayout.CENTER);

        return panel;
    }

    // ==========================================
    // INTERESTS, SKILLS AND SUBJECTS
    // ==========================================

    private JPanel createSelectionPanel(
        String number,
        String title,
        String description,
        String[] options,
        Map<String, JCheckBox> target
    ) {

        JPanel panel = createCard(
            number,
            title,
            description
        );

        JPanel choices = new JPanel(
            new GridLayout(0, 3, 10, 8)
        );

        choices.setOpaque(false);

        for (String option : options) {

            JCheckBox check = new JCheckBox(option);

            check.setFont(
                new Font("Segoe UI", Font.PLAIN, 12)
            );

            check.setForeground(TEXT);
            check.setOpaque(false);
            check.setFocusPainted(false);

            check.setCursor(
                new Cursor(Cursor.HAND_CURSOR)
            );

            target.put(option, check);

            check.addItemListener(e -> {
                if (check.isSelected()) {
                    long selectedCount = target.values().stream().filter(JCheckBox::isSelected).count();
                    if (selectedCount > 5) {
                        check.setSelected(false);
                        JOptionPane.showMessageDialog(this,
                            "You can select up to 5 options only in this section.",
                            "Selection Limit", JOptionPane.INFORMATION_MESSAGE);
                    }
                }
            });

            choices.add(check);
        }

        panel.add(choices, BorderLayout.CENTER);

        return panel;
    }

    // ==========================================
    // ACADEMIC GRADES
    // ==========================================

    private JPanel createGradesPanel() {

        JPanel panel = createCard(
            "05",
            "Academic Grades",
            "Enter your grades for each subject (0–100)."
        );

        JPanel fields = new JPanel(
            new GridLayout(0, 4, 12, 12)
        );

        fields.setOpaque(false);

        String[] subjects = {
            "Mathematics", "Science", "English", "ICT",
            "Business", "Social Science", "Filipino"
        };

        for (String subject : subjects) {

            JLabel label = createLabel(subject);

            JTextField grade = new JTextField("85", 5);

            styleTextField(grade);

            gradeFields.put(subject, grade);

            fields.add(label);
            fields.add(grade);
        }

        panel.add(fields, BorderLayout.CENTER);

        return panel;
    }

    // ==========================================
    // REUSABLE GLASS CARD DESIGN
    // ==========================================

    private JPanel createCard(
        String number,
        String title,
        String description
    ) {

        RoundedPanel panel = new RoundedPanel(
            new Color(255, 255, 255, 145),
            18
        );

        panel.setLayout(
            new BorderLayout(0, 15)
        );

        panel.setBorder(
            new EmptyBorder(18, 20, 18, 20)
        );

        JPanel heading = new JPanel();

        heading.setOpaque(false);

        heading.setLayout(
            new BoxLayout(heading, BoxLayout.Y_AXIS)
        );

        JPanel titleRow = new JPanel(
            new FlowLayout(FlowLayout.LEFT, 0, 0)
        );

        titleRow.setOpaque(false);

        JLabel numberLabel = new JLabel(number);

        numberLabel.setFont(
            new Font("Segoe UI", Font.BOLD, 11)
        );

        numberLabel.setForeground(BLUE);

        numberLabel.setBorder(
            new EmptyBorder(5, 9, 5, 9)
        );

        numberLabel.setOpaque(true);

        numberLabel.setBackground(
            new Color(231, 238, 252)
        );

        JLabel titleLabel = new JLabel(
            "  " + title
        );

        titleLabel.setFont(
            new Font("Segoe UI", Font.BOLD, 17)
        );

        titleLabel.setForeground(NAVY);

        titleRow.add(numberLabel);
        titleRow.add(titleLabel);

        JLabel descriptionLabel = new JLabel(
            description
        );

        descriptionLabel.setFont(
            new Font("Segoe UI", Font.PLAIN, 12)
        );

        descriptionLabel.setForeground(MUTED);

        descriptionLabel.setBorder(
            new EmptyBorder(5, 0, 0, 0)
        );

        heading.add(titleRow);
        heading.add(descriptionLabel);

        panel.add(heading, BorderLayout.NORTH);

        return panel;
    }

    // ==========================================
    // FOOTER
    // ==========================================

    private JPanel createFooter() {

        RoundedPanel panel = new RoundedPanel(
            new Color(255, 255, 255, 165),
            16
        );

        panel.setLayout(
            new BorderLayout(15, 8)
        );

        panel.setBorder(
            new EmptyBorder(12, 16, 12, 16)
        );

        JLabel note = new JLabel(
            "Your answers are used to provide college program guidance."
        );

        note.setFont(
            new Font("Segoe UI", Font.PLAIN, 11)
        );

        note.setForeground(MUTED);

        JButton recommendButton = new JButton(
            "Get My Top 3 Recommendations"
        );

        recommendButton.setFont(
            new Font("Segoe UI", Font.BOLD, 13)
        );

        recommendButton.setForeground(Color.WHITE);

        recommendButton.setBackground(BLUE);

        recommendButton.setFocusPainted(false);
        recommendButton.setBorderPainted(false);
        recommendButton.setOpaque(true);

        recommendButton.setCursor(
            new Cursor(Cursor.HAND_CURSOR)
        );

        recommendButton.setBorder(
            new EmptyBorder(12, 20, 12, 20)
        );

        recommendButton.addActionListener(
            e -> generateRecommendations()
        );

        JButton saveProfileButton = new JButton("Save Profile");
        saveProfileButton.setFont(new Font("Segoe UI", Font.BOLD, 13));
        saveProfileButton.setForeground(Color.WHITE);
        saveProfileButton.setBackground(new Color(55, 112, 195));
        saveProfileButton.setFocusPainted(false);
        saveProfileButton.setBorderPainted(false);
        saveProfileButton.setOpaque(true);
        saveProfileButton.setBorder(new EmptyBorder(12, 18, 12, 18));
        saveProfileButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        saveProfileButton.addActionListener(e -> saveCurrentProfile());

        JButton viewSavedProfilesButton = new JButton("View Saved Profiles");
        viewSavedProfilesButton.setFont(new Font("Segoe UI", Font.BOLD, 13));
        viewSavedProfilesButton.setForeground(NAVY);
        viewSavedProfilesButton.setBackground(new Color(235, 241, 250));
        viewSavedProfilesButton.setFocusPainted(false);
        viewSavedProfilesButton.setBorderPainted(false);
        viewSavedProfilesButton.setOpaque(true);
        viewSavedProfilesButton.setBorder(new EmptyBorder(12, 18, 12, 18));
        viewSavedProfilesButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        viewSavedProfilesButton.addActionListener(e -> viewSavedProfiles());

        JPanel actions = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        actions.setOpaque(false);
        actions.add(saveProfileButton);
        actions.add(viewSavedProfilesButton);
        actions.add(recommendButton);

        panel.add(note, BorderLayout.CENTER);
        panel.add(actions, BorderLayout.EAST);

        return panel;
    }

    private void saveCurrentProfile() {
        String name = nameField.getText().trim();

        if (name.isEmpty()) {
            showError("Please enter your full name.");
            nameField.requestFocus();
            return;
        }

        Set<String> interests = selectedValues(interestChecks);
        Set<String> skills = selectedValues(skillChecks);
        Set<String> subjects = selectedValues(subjectChecks);

        if (interests.isEmpty() || skills.isEmpty() || subjects.isEmpty()) {
            showError("Please select at least one interest, one skill, and one favorite subject.");
            return;
        }

        Map<String, Double> grades = new LinkedHashMap<>();
        try {
            for (Map.Entry<String, JTextField> entry : gradeFields.entrySet()) {
                double value = Double.parseDouble(entry.getValue().getText().trim());
                if (value < 0 || value > 100) {
                    throw new NumberFormatException();
                }
                grades.put(entry.getKey(), value);
            }
        } catch (NumberFormatException ex) {
            showError("Please enter a valid grade from 0 to 100 in every grade field.");
            return;
        }

        Student updatedStudent = new Student(
            name,
            (String) strandBox.getSelectedItem(),
            interests,
            skills,
            subjects,
            grades
        );

        // Only target the selected object when the user explicitly chose
        // "Edit Selected Profile". A previous ordinary save must not make the
        // next Save Profile overwrite that previous student.
        int targetIndex = editingSelectedProfile ? indexOfProfile(selectedProfileForEditing) : -1;

        if (targetIndex >= 0) {
            int sameNameIndex = findProfileByName(name);
            if (sameNameIndex >= 0 && sameNameIndex != targetIndex) {
                // The edited name now matches another saved profile: retain one entry.
                savedProfiles.set(sameNameIndex, updatedStudent);
                savedProfiles.remove(targetIndex);
            } else {
                savedProfiles.set(targetIndex, updatedStudent);
            }
        } else {
            // Normal saves are matched by name, otherwise appended to this shared list.
            upsertProfileByName(savedProfiles, updatedStudent);
        }

        selectedProfileForEditing = updatedStudent;
        editingSelectedProfile = false;

        JOptionPane.showMessageDialog(
            this,
            "Profile for " + updatedStudent.getName() + " has been saved temporarily.",
            "Profile Saved",
            JOptionPane.INFORMATION_MESSAGE
        );
    }

    // Shared save rule, also kept package-visible for focused regression testing.
    static void upsertProfileByName(ArrayList<Student> profiles, Student student) {
        String key = normalizeProfileName(student.getName());
        for (int i = 0; i < profiles.size(); i++) {
            if (normalizeProfileName(profiles.get(i).getName()).equals(key)) {
                profiles.set(i, student);
                return;
            }
        }
        profiles.add(student);
    }

    private static String normalizeProfileName(String name) {
        return name == null ? "" : name.trim()
            .replaceAll("\\s+", " ")
            .toLowerCase(java.util.Locale.ROOT);
    }

    private int findProfileByName(String name) {
        String normalizedName = normalizeName(name);
        for (int i = 0; i < savedProfiles.size(); i++) {
            if (normalizeName(savedProfiles.get(i).getName()).equals(normalizedName)) {
                return i;
            }
        }
        return -1;
    }

    private int indexOfProfile(Student profile) {
        if (profile == null) return -1;
        for (int i = 0; i < savedProfiles.size(); i++) {
            if (savedProfiles.get(i) == profile) return i;
        }
        return -1;
    }

    private String normalizeName(String name) {
        return normalizeProfileName(name);
    }

    private void loadSavedProfileIntoForm(Student student) {
        if (student == null) return;

        nameField.setText(student.getName());
        strandBox.setSelectedItem(student.getStrand());
        setSelectedValues(interestChecks, student.getInterests());
        setSelectedValues(skillChecks, student.getSkills());
        setSelectedValues(subjectChecks, student.getFavoriteSubjects());
        for (Map.Entry<String, JTextField> entry : gradeFields.entrySet()) {
            Double grade = student.getGrades().get(entry.getKey());
            entry.getValue().setText(grade == null ? "" : String.valueOf(grade));
        }
        selectedProfileForEditing = student;
        editingSelectedProfile = true;
    }

    private void setSelectedValues(Map<String, JCheckBox> checks, Set<String> selected) {
        for (Map.Entry<String, JCheckBox> entry : checks.entrySet()) {
            entry.getValue().setSelected(selected.contains(entry.getKey()));
        }
    }

    private void viewSavedProfiles() {
        if (savedProfiles.isEmpty()) {
            JOptionPane.showMessageDialog(
                this,
                "There are no saved profiles yet.",
                "No Saved Profiles",
                JOptionPane.INFORMATION_MESSAGE
            );
            return;
        }

        new SavedProfilesDialog(this, savedProfiles, this::loadSavedProfileIntoForm).setVisible(true);
    }

    private void styleHeaderButton(JButton button, Color background, Color foreground) {
        button.setFont(new Font("Segoe UI", Font.BOLD, 12));
        button.setForeground(foreground);
        button.setBackground(background);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setOpaque(true);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setBorder(new EmptyBorder(10, 15, 10, 15));
        button.setAlignmentX(Component.RIGHT_ALIGNMENT);
    }

    // ==========================================
    // STYLING HELPERS
    // ==========================================

    private JLabel createLabel(String text) {

        JLabel label = new JLabel(text);

        label.setFont(
            new Font("Segoe UI", Font.BOLD, 12)
        );

        label.setForeground(TEXT);

        return label;
    }

    private void styleTextField(JTextField field) {

        field.setFont(
            new Font("Segoe UI", Font.PLAIN, 13)
        );

        field.setForeground(TEXT);

        field.setBackground(
            new Color(249, 250, 253)
        );

        field.setBorder(
            BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(
                    new Color(220, 226, 237)
                ),
                new EmptyBorder(8, 10, 8, 10)
            )
        );
    }

    private void styleComboBox(
        JComboBox<String> box
    ) {

        box.setFont(
            new Font("Segoe UI", Font.PLAIN, 13)
        );

        box.setForeground(TEXT);

        box.setBackground(
            new Color(249, 250, 253)
        );

        box.setBorder(
            BorderFactory.createLineBorder(
                new Color(220, 226, 237)
            )
        );
    }

    private void addSection(
        JPanel form,
        JPanel section
    ) {

        section.setAlignmentX(
            Component.LEFT_ALIGNMENT
        );

        section.setMaximumSize(
            new Dimension(
                Integer.MAX_VALUE,
                section.getPreferredSize().height
            )
        );

        form.add(section);

        form.add(
            Box.createVerticalStrut(12)
        );
    }

    // ==========================================
    // RECOMMENDATION FUNCTIONALITY
    // ==========================================

    private void generateRecommendations() {

        String name = nameField.getText().trim();

        if (name.isEmpty()) {

            showError("Please enter your name.");

            return;
        }

        Set<String> interests =
            selectedValues(interestChecks);

        Set<String> skills =
            selectedValues(skillChecks);

        Set<String> subjects =
            selectedValues(subjectChecks);

        if (interests.isEmpty() ||
            skills.isEmpty() ||
            subjects.isEmpty()) {

            showError(
                "Please select at least one interest, one skill, " +
                "and one favorite subject."
            );

            return;
        }

        Map<String, Double> grades =
            new LinkedHashMap<>();

        try {

            for (Map.Entry<String, JTextField> entry :
                gradeFields.entrySet()) {

                double value = Double.parseDouble(
                    entry.getValue().getText().trim()
                );

                if (value < 0 || value > 100) {

                    throw new NumberFormatException();
                }

                grades.put(
                    entry.getKey(),
                    value
                );
            }

        } catch (NumberFormatException ex) {

            showError(
                "Please enter a valid grade from 0 to 100 " +
                "in every grade field."
            );

            return;
        }

        Student student = new Student(
            name,
            (String) strandBox.getSelectedItem(),
            interests,
            skills,
            subjects,
            grades
        );

        // The concrete OOP recommender delegates to the original, unchanged scoring engine.
        Recommendation recommendation = new CourseRecommender(student);
        new ResultsDialog(
            this,
            student,
            recommendation.generateRecommendations()
        ).setVisible(true);
    }

    private Set<String> selectedValues(
        Map<String, JCheckBox> checks
    ) {

        Set<String> selected =
            new LinkedHashSet<>();

        checks.forEach((value, check) -> {

            if (check.isSelected()) {
                selected.add(value);
            }

        });

        return selected;
    }

    private void showError(String message) {

        JOptionPane.showMessageDialog(
            this,
            message,
            "Check Your Answers",
            JOptionPane.WARNING_MESSAGE
        );
    }

    // ==========================================
    // LIQUID GLASS SCROLLBAR
    // ==========================================

    private static class GlassScrollBarUI
        extends BasicScrollBarUI {

        @Override
        protected void configureScrollBarColors() {

            thumbColor = new Color(
                210, 230, 255, 110
            );

            trackColor = new Color(
                255, 255, 255, 0
            );
        }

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
            button.setFocusable(false);
            button.setBorderPainted(false);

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

            Graphics2D g2 =
                (Graphics2D) g.create();

            g2.setRenderingHint(
                RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON
            );

            Color glassColor = isDragging
                ? new Color(190, 225, 255, 210)
                : new Color(220, 235, 255, 110);
            int width = 6;

            int x = bounds.x +
                (bounds.width - width) / 2;

            // Glass thumb

            g2.setColor(glassColor);

            g2.fillRoundRect(
                x,
                bounds.y + 2,
                width,
                Math.max(0, bounds.height - 4),
                10,
                10
            );

            // White reflection

            g2.setColor(
                new Color(255, 255, 255, 100)
            );

            g2.drawRoundRect(
                x,
                bounds.y + 2,
                width,
                Math.max(0, bounds.height - 4),
                10,
                10
            );

            g2.dispose();
        }
    }

    // ==========================================
    // CUSTOM LIQUID GLASS PANEL
    // ==========================================

    private static class RoundedPanel extends JPanel {

        private final Color backgroundColor;
        private final int radius;

        public RoundedPanel(
            Color color,
            int radius
        ) {

            this.backgroundColor = color;
            this.radius = radius;

            setOpaque(false);
        }

        @Override
        protected void paintComponent(Graphics g) {

            super.paintComponent(g);

            Graphics2D g2 =
                (Graphics2D) g.create();

            g2.setRenderingHint(
                RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON
            );

            // Main translucent glass surface

            g2.setColor(backgroundColor);

            g2.fillRoundRect(
                0, 0,
                getWidth() - 1,
                getHeight() - 1,
                radius,
                radius
            );

            // Soft glass gradient

            g2.setPaint(
                new GradientPaint(
                    0, 0,
                    new Color(255, 255, 255, 75),
                    0, getHeight(),
                    new Color(225, 238, 255, 18)
                )
            );

            g2.fillRoundRect(
                1, 1,
                getWidth() - 3,
                getHeight() - 3,
                radius - 1,
                radius - 1
            );

            // Outer glass reflection

            g2.setColor(
                new Color(255, 255, 255, 185)
            );

            g2.setStroke(
                new BasicStroke(1.15f)
            );

            g2.drawRoundRect(
                0, 0,
                getWidth() - 1,
                getHeight() - 1,
                radius,
                radius
            );

            // Inner glass highlight

            g2.setColor(
                new Color(255, 255, 255, 65)
            );

            g2.drawRoundRect(
                2, 2,
                getWidth() - 5,
                getHeight() - 5,
                Math.max(4, radius - 3),
                Math.max(4, radius - 3)
            );

            g2.dispose();
        }
    }
}
