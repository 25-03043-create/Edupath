package edupath;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import java.awt.*;
import java.util.ArrayList;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.function.Consumer;

/** Displays session-only profiles held by EduPathFrame's ArrayList. */
public class SavedProfilesDialog extends JDialog {
    private static final Color NAVY = new Color(30, 48, 85);
    private static final Color BLUE = new Color(55, 95, 175);
    private static final Color TEXT = new Color(45, 55, 75);

    private final JTextArea details = new JTextArea();
    private final DefaultListModel<Student> model = new DefaultListModel<>();
    private final JList<Student> profileList = new JList<>(model);
    private final JLabel searchStatus = new JLabel(" ");
    private final ArrayList<Student> savedProfiles;
    private final JTextField searchField = new JTextField();

    public SavedProfilesDialog(Frame owner, ArrayList<Student> savedProfiles,
                               Consumer<Student> onEditSelected) {
        super(owner, "EduPath | Saved Student Profiles", true);
        this.savedProfiles = savedProfiles;
        setSize(760, 560);
        setMinimumSize(new Dimension(650, 460));
        setLocationRelativeTo(owner);
        refreshList("");

        profileList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        profileList.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        profileList.setFixedCellHeight(38);
        profileList.setBorder(new EmptyBorder(7, 7, 7, 7));
        profileList.setSelectionBackground(new Color(220, 233, 252));
        profileList.setSelectionForeground(NAVY);
        profileList.setCellRenderer(new DefaultListCellRenderer() {
            @Override public Component getListCellRendererComponent(JList<?> list, Object value,
                    int index, boolean isSelected, boolean cellHasFocus) {
                JLabel label = (JLabel) super.getListCellRendererComponent(
                        list, value, index, isSelected, cellHasFocus);
                label.setText(((Student) value).getName());
                label.setBorder(new EmptyBorder(8, 10, 8, 10));
                return label;
            }
        });

        details.setEditable(false);
        details.setLineWrap(true);
        details.setWrapStyleWord(true);
        details.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        details.setForeground(TEXT);
        details.setBackground(new Color(249, 250, 253));
        details.setBorder(new EmptyBorder(15, 16, 15, 16));
        profileList.addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) showStudent(profileList.getSelectedValue());
        });

        JLabel heading = new JLabel("Saved Profiles");
        heading.setFont(new Font("Segoe UI", Font.BOLD, 21));
        heading.setForeground(NAVY);
        heading.setBorder(new EmptyBorder(17, 18, 12, 18));

        JLabel listHeading = new JLabel("STUDENTS");
        listHeading.setFont(new Font("Segoe UI", Font.BOLD, 11));
        listHeading.setForeground(BLUE);
        listHeading.setBorder(new EmptyBorder(10, 10, 7, 10));

        JPanel searchPanel = new JPanel(new BorderLayout(6, 5));
        searchPanel.setBackground(Color.WHITE);
        searchPanel.setBorder(new EmptyBorder(5, 10, 8, 10));
        JLabel searchLabel = new JLabel("Search by full name");
        searchLabel.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        searchLabel.setForeground(TEXT);
        searchField.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        searchField.setToolTipText("Type a student's full name");
        searchPanel.add(searchLabel, BorderLayout.NORTH);
        searchPanel.add(searchField, BorderLayout.CENTER);
        searchStatus.setFont(new Font("Segoe UI", Font.ITALIC, 11));
        searchStatus.setForeground(new Color(170, 65, 65));
        searchPanel.add(searchStatus, BorderLayout.SOUTH);
        searchField.getDocument().addDocumentListener(new DocumentListener() {
            public void insertUpdate(DocumentEvent e) { applySearch(); }
            public void removeUpdate(DocumentEvent e) { applySearch(); }
            public void changedUpdate(DocumentEvent e) { applySearch(); }
        });

        JPanel listPanel = new JPanel(new BorderLayout());
        listPanel.setBackground(Color.WHITE);
        listPanel.setBorder(BorderFactory.createLineBorder(new Color(220, 229, 241)));
        listPanel.add(listHeading, BorderLayout.NORTH);
        JPanel listBody = new JPanel(new BorderLayout());
        listBody.setBackground(Color.WHITE);
        listBody.add(searchPanel, BorderLayout.NORTH);
        listBody.add(new JScrollPane(profileList), BorderLayout.CENTER);
        listPanel.add(listBody, BorderLayout.CENTER);

        JPanel detailsPanel = new JPanel(new BorderLayout());
        detailsPanel.setBackground(Color.WHITE);
        detailsPanel.setBorder(BorderFactory.createLineBorder(new Color(220, 229, 241)));
        JLabel detailsHeading = new JLabel("STUDENT INFORMATION");
        detailsHeading.setFont(new Font("Segoe UI", Font.BOLD, 11));
        detailsHeading.setForeground(BLUE);
        detailsHeading.setBorder(new EmptyBorder(10, 14, 7, 10));
        detailsPanel.add(detailsHeading, BorderLayout.NORTH);
        detailsPanel.add(new JScrollPane(details), BorderLayout.CENTER);

        JSplitPane split = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, listPanel, detailsPanel);
        split.setResizeWeight(0.34);
        split.setDividerLocation(235);
        split.setBorder(new EmptyBorder(0, 18, 15, 18));

        JButton close = styledButton("Close");
        close.addActionListener(e -> dispose());
        JButton editSelected = styledButton("Edit Selected Profile");
        editSelected.addActionListener(e -> {
            Student selected = profileList.getSelectedValue();
            if (selected == null) {
                JOptionPane.showMessageDialog(this, "Please select a student profile first.",
                        "No Profile Selected", JOptionPane.INFORMATION_MESSAGE);
                return;
            }
            onEditSelected.accept(selected);
            dispose();
        });
        JButton deleteSelected = styledButton("Delete Profile");
        deleteSelected.setBackground(new Color(170, 65, 65));
        deleteSelected.addActionListener(e -> deleteSelectedProfile());

        JPanel bottom = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 10));
        bottom.setBackground(Color.WHITE);
        bottom.add(deleteSelected);
        bottom.add(editSelected);
        bottom.add(close);

        JPanel root = new JPanel(new BorderLayout());
        root.setBackground(new Color(241, 246, 253));
        root.add(heading, BorderLayout.NORTH);
        root.add(split, BorderLayout.CENTER);
        root.add(bottom, BorderLayout.SOUTH);
        setContentPane(root);
        if (!model.isEmpty()) {
            profileList.setSelectedIndex(0);
            showStudent(profileList.getSelectedValue());
        }
    }

    private JButton styledButton(String text) {
        JButton button = new JButton(text);
        button.setFont(new Font("Segoe UI", Font.BOLD, 12));
        button.setForeground(Color.WHITE);
        button.setBackground(BLUE);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setOpaque(true);
        button.setBorder(new EmptyBorder(9, 16, 9, 16));
        return button;
    }

    private void applySearch() { refreshList(searchField.getText().trim()); }

    private void refreshList(String query) {
        Student previous = profileList.getSelectedValue();
        model.clear();
        String normalizedQuery = query.toLowerCase(java.util.Locale.ROOT);
        for (Student student : savedProfiles) {
            if (student.getName().toLowerCase(java.util.Locale.ROOT).contains(normalizedQuery))
                model.addElement(student);
        }
        if (previous != null) {
            for (int i = 0; i < model.size(); i++) {
                if (model.get(i) == previous) { profileList.setSelectedIndex(i); break; }
            }
        }
        if (profileList.getSelectedValue() == null && !model.isEmpty()) profileList.setSelectedIndex(0);
        if (model.isEmpty()) {
            details.setText("");
            searchStatus.setText(savedProfiles.isEmpty() ? "No saved student profiles." : "No matching student found.");
        } else {
            searchStatus.setText(" ");
            if (profileList.getSelectedValue() == null) showStudent(null);
        }
    }

    private void deleteSelectedProfile() {
        Student selected = profileList.getSelectedValue();
        if (selected == null) {
            JOptionPane.showMessageDialog(this, "Please select a student profile to delete.",
                    "No Profile Selected", JOptionPane.INFORMATION_MESSAGE);
            return;
        }
        int choice = JOptionPane.showConfirmDialog(this,
                "Are you sure you want to delete the profile for " + selected.getName() + "?",
                "Confirm Delete Profile", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);
        if (choice != JOptionPane.YES_OPTION) return;
        for (int i = 0; i < savedProfiles.size(); i++) {
            if (savedProfiles.get(i) == selected) { savedProfiles.remove(i); break; }
        }
        refreshList(searchField.getText().trim());
        JOptionPane.showMessageDialog(this, "The selected profile has been deleted.",
                "Profile Deleted", JOptionPane.INFORMATION_MESSAGE);
    }

    private void showStudent(Student student) {
        if (student == null) { details.setText(""); return; }
        StringBuilder text = new StringBuilder();
        text.append("FULL NAME\n").append(student.getName()).append("\n\n");
        text.append("SHS STRAND\n").append(student.getStrand()).append("\n\n");
        appendSet(text, "INTERESTS", student.getInterests());
        appendSet(text, "SKILLS", student.getSkills());
        appendSet(text, "FAVORITE SUBJECTS", student.getFavoriteSubjects());
        text.append("ACADEMIC GRADES\n");
        for (Map.Entry<String, Double> entry : new TreeMap<String, Double>(student.getGrades()).entrySet())
            text.append("• ").append(entry.getKey()).append(": ").append(entry.getValue()).append("\n");
        details.setText(text.toString());
        details.setCaretPosition(0);
    }

    private void appendSet(StringBuilder text, String heading, Set<String> values) {
        text.append(heading).append("\n");
        for (String value : new java.util.TreeSet<String>(values)) text.append("• ").append(value).append("\n");
        text.append("\n");
    }
}
