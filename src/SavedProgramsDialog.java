package edupath;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

/** Manages preferred programs independently from saved student profiles. */
public class SavedProgramsDialog extends JDialog {
    private static final Color NAVY = new Color(12, 31, 65);
    private static final Color BLUE = new Color(55, 112, 195);
    private final ArrayList<CollegeProgram> saved;
    private final DefaultListModel<CollegeProgram> model = new DefaultListModel<>();
    private final JList<CollegeProgram> list = new JList<>(model);
    private final JTextArea details = new JTextArea();

    public SavedProgramsDialog(Frame owner, ArrayList<CollegeProgram> saved, List<CollegeProgram> catalog) {
        super(owner, "EduPath | Saved Programs", true);
        this.saved = saved;
        setSize(790, 560);
        setMinimumSize(new Dimension(650, 460));
        setLocationRelativeTo(owner);
        JPanel root = new JPanel(new BorderLayout(12, 12));
        root.setBackground(new Color(241, 246, 253));
        JLabel title = new JLabel("Saved Programs");
        title.setFont(new Font("Segoe UI", Font.BOLD, 23));
        title.setForeground(NAVY);
        title.setBorder(new EmptyBorder(18, 20, 4, 20));
        root.add(title, BorderLayout.NORTH);
        list.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        list.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        list.setCellRenderer((l, value, index, selected, focus) -> {
            JLabel label = new JLabel(value.getCode() + "  —  " + value.getName());
            label.setOpaque(true); label.setBorder(new EmptyBorder(9, 10, 9, 10));
            label.setBackground(selected ? new Color(220, 234, 255) : Color.WHITE);
            return label;
        });
        details.setEditable(false); details.setLineWrap(true); details.setWrapStyleWord(true);
        details.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        list.addListSelectionListener(e -> {
            CollegeProgram p = list.getSelectedValue();
            details.setText(p == null ? "" : p.getDescription() + "\n\nRelated subjects: " + p.getSubjects()
                    + "\n\nSkills: " + p.getSkills() + "\n\nCareer opportunities: " + p.getPossibleJobs());
        });
        JSplitPane split = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT,
                new JScrollPane(list), new JScrollPane(details));
        split.setResizeWeight(.42); split.setBorder(new EmptyBorder(0, 20, 0, 20));
        root.add(split, BorderLayout.CENTER);
        JButton add = button("Save from Catalog");
        add.addActionListener(e -> {
            JComboBox<CollegeProgram> choices = new JComboBox<>(catalog.toArray(new CollegeProgram[0]));
            choices.setRenderer((l, v, i, s, f) -> new JLabel(v == null ? "" : v.getCode() + " — " + v.getName()));
            if (JOptionPane.showConfirmDialog(this, choices, "Choose a Program", JOptionPane.OK_CANCEL_OPTION) == JOptionPane.OK_OPTION) {
                CollegeProgram p = (CollegeProgram) choices.getSelectedItem();
                if (p != null && saved.stream().noneMatch(x -> x.getCode().equalsIgnoreCase(p.getCode()))) {
                    saved.add(p); refresh();
                } else if (p != null) JOptionPane.showMessageDialog(this, "This program is already saved.");
            }
        });
        JButton remove = button("Remove Selected");
        remove.setBackground(new Color(170, 65, 65));
        remove.addActionListener(e -> {
            CollegeProgram p = list.getSelectedValue();
            if (p == null) { JOptionPane.showMessageDialog(this, "Select a saved program first."); return; }
            saved.removeIf(x -> x.getCode().equalsIgnoreCase(p.getCode())); refresh();
        });
        JButton close = button("Close"); close.addActionListener(e -> dispose());
        JPanel footer = new JPanel(new FlowLayout(FlowLayout.RIGHT, 9, 10));
        footer.setBackground(Color.WHITE); footer.add(add); footer.add(remove); footer.add(close);
        root.add(footer, BorderLayout.SOUTH);
        setContentPane(root); refresh();
    }
    private JButton button(String text) {
        JButton b = new JButton(text); b.setFont(new Font("Segoe UI", Font.BOLD, 12));
        b.setForeground(Color.WHITE); b.setBackground(BLUE); b.setFocusPainted(false);
        b.setBorder(new EmptyBorder(9, 14, 9, 14)); return b;
    }
    private void refresh() {
        model.clear(); for (CollegeProgram p : saved) model.addElement(p);
        if (!model.isEmpty()) list.setSelectedIndex(0); else details.setText("No saved programs yet.");
    }
}
