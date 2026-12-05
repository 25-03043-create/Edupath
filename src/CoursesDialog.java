package edupath;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import java.awt.*;
import java.util.List;
import java.util.Locale;

public class CoursesDialog extends JDialog {
    private static final Color NAVY = new Color(12, 31, 65);
    private static final Color BLUE = new Color(55, 112, 195);
    private static final Color TEXT = new Color(43, 57, 82);
    private final List<CollegeProgram> programs;
    private final JPanel results = new JPanel();

    public CoursesDialog(Frame owner, List<CollegeProgram> programs) {
        super(owner, "EduPath | Explore Courses", true);
        this.programs = programs;
        setSize(900, 690);
        setMinimumSize(new Dimension(720, 560));
        setLocationRelativeTo(owner);

        JPanel root = new JPanel(new BorderLayout(0, 0));
        root.setBackground(new Color(241, 246, 253));

        JPanel header = new JPanel();
        header.setLayout(new BoxLayout(header, BoxLayout.Y_AXIS));
        header.setBackground(NAVY);
        header.setBorder(new EmptyBorder(24, 28, 22, 28));
        JLabel eyebrow = new JLabel("EDUPATH  /  PROGRAM DIRECTORY");
        eyebrow.setForeground(new Color(126, 193, 255));
        eyebrow.setFont(new Font("Segoe UI", Font.BOLD, 10));
        eyebrow.setAlignmentX(Component.LEFT_ALIGNMENT);
        JLabel title = new JLabel("Explore College Programs");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Segoe UI", Font.BOLD, 27));
        title.setAlignmentX(Component.LEFT_ALIGNMENT);
        JLabel subtitle = new JLabel("Search, filter, and open a program to learn more.");
        subtitle.setForeground(new Color(203, 218, 241));
        subtitle.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        subtitle.setAlignmentX(Component.LEFT_ALIGNMENT);
        header.add(eyebrow);
        header.add(Box.createVerticalStrut(8));
        header.add(title);
        header.add(Box.createVerticalStrut(5));
        header.add(subtitle);
        root.add(header, BorderLayout.NORTH);

        JTextField search = new JTextField();
        search.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        search.setToolTipText("Search by course name, code, or description");
        search.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(211, 222, 238)),
                new EmptyBorder(11, 13, 11, 13)));

        JComboBox<String> filter = new JComboBox<>(new String[]{
                "All Programs", "Technology", "Business", "People & Education",
                "Hospitality", "Public Safety"});
        filter.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        filter.setBackground(Color.WHITE);

        JPanel controls = new JPanel(new BorderLayout(10, 0));
        controls.setOpaque(false);
        controls.add(search, BorderLayout.CENTER);
        controls.add(filter, BorderLayout.EAST);
        controls.setBorder(new EmptyBorder(18, 22, 12, 22));

        results.setOpaque(false);
        results.setLayout(new BoxLayout(results, BoxLayout.Y_AXIS));
        JScrollPane scroll = new JScrollPane(results);
        scroll.setBorder(null);
        scroll.setOpaque(false);
        scroll.getViewport().setOpaque(false);
        scroll.getVerticalScrollBar().setUnitIncrement(18);

        JPanel body = new JPanel(new BorderLayout());
        body.setOpaque(false);
        body.add(controls, BorderLayout.NORTH);
        body.add(scroll, BorderLayout.CENTER);
        root.add(body, BorderLayout.CENTER);

        JButton close = new JButton("Close");
        close.setForeground(Color.WHITE);
        close.setBackground(BLUE);
        close.setFont(new Font("Segoe UI", Font.BOLD, 13));
        close.setFocusPainted(false);
        close.setBorder(new EmptyBorder(10, 22, 10, 22));
        close.addActionListener(e -> dispose());
        JPanel footer = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        footer.setBackground(Color.WHITE);
        footer.setBorder(new EmptyBorder(8, 18, 8, 18));
        footer.add(close);
        root.add(footer, BorderLayout.SOUTH);

        Runnable refresh = () -> refreshResults(search.getText(), (String) filter.getSelectedItem());
        search.getDocument().addDocumentListener(new DocumentListener() {
            public void insertUpdate(DocumentEvent e) { refresh.run(); }
            public void removeUpdate(DocumentEvent e) { refresh.run(); }
            public void changedUpdate(DocumentEvent e) { refresh.run(); }
        });
        filter.addActionListener(e -> refresh.run());
        refresh.run();

        setContentPane(root);
    }

    private void refreshResults(String query, String category) {
        results.removeAll();
        String q = query == null ? "" : query.trim().toLowerCase(Locale.ROOT);
        int count = 0;
        for (CollegeProgram program : programs) {
            String searchable = (program.getCode() + " " + program.getName() + " " +
                    program.getDescription()).toLowerCase(Locale.ROOT);
            if (!searchable.contains(q) || !matchesCategory(program, category)) continue;
            results.add(createCourseCard(program));
            results.add(Box.createVerticalStrut(11));
            count++;
        }
        if (count == 0) {
            JLabel empty = new JLabel("No programs match your search. Try another keyword or filter.");
            empty.setForeground(new Color(105, 119, 143));
            empty.setBorder(new EmptyBorder(24, 8, 24, 8));
            empty.setFont(new Font("Segoe UI", Font.PLAIN, 13));
            empty.setHorizontalAlignment(SwingConstants.LEFT);
            empty.setAlignmentX(Component.LEFT_ALIGNMENT);
            results.add(empty);
        }
        results.revalidate();
        results.repaint();
    }

    private boolean matchesCategory(CollegeProgram p, String category) {
        if (category == null || category.equals("All Programs")) return true;
        switch (category) {
            case "Technology":
                return p.getCode().equals("BSIT") || p.getCode().equals("BSCS") || p.getCode().equals("BSIS");
            case "Business": return p.getCode().equals("BSA") || p.getCode().equals("BSIS");
            case "People & Education":
                return p.getCode().equals("BSPsych") || p.getCode().equals("BSEd");
            case "Hospitality": return p.getCode().equals("BSHM");
            case "Public Safety": return p.getCode().equals("BSCrim");
            default: return true;
        }
    }

    private JPanel createCourseCard(CollegeProgram p) {
        JPanel card = new JPanel(new BorderLayout(14, 8));
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(220, 229, 241)),
                new EmptyBorder(15, 17, 15, 17)));
        JPanel info = new JPanel();
        info.setOpaque(false);
        info.setLayout(new BoxLayout(info, BoxLayout.Y_AXIS));
        JLabel code = new JLabel(p.getCode() + "  •  COLLEGE PROGRAM");
        code.setFont(new Font("Segoe UI", Font.BOLD, 10));
        code.setForeground(BLUE);
        code.setAlignmentX(Component.LEFT_ALIGNMENT);
        JLabel name = new JLabel(p.getName());
        name.setFont(new Font("Segoe UI", Font.BOLD, 17));
        name.setForeground(NAVY);
        name.setAlignmentX(Component.LEFT_ALIGNMENT);
        JTextArea desc = new JTextArea(p.getDescription());
        desc.setEditable(false);
        desc.setLineWrap(true);
        desc.setWrapStyleWord(true);
        desc.setOpaque(false);
        desc.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        desc.setForeground(TEXT);
        desc.setAlignmentX(Component.LEFT_ALIGNMENT);
        desc.setMargin(new Insets(0, 0, 0, 0));
        info.add(code);
        info.add(Box.createVerticalStrut(5));
        info.add(name);
        info.add(Box.createVerticalStrut(5));
        info.add(desc);

        JButton details = new JButton("View Details  →");
        details.setForeground(Color.WHITE);
        details.setBackground(BLUE);
        details.setFont(new Font("Segoe UI", Font.BOLD, 12));
        details.setFocusPainted(false);
        details.setBorder(new EmptyBorder(10, 13, 10, 13));
        details.addActionListener(e -> new CourseDetailsDialog(this, p).setVisible(true));
        card.add(info, BorderLayout.CENTER);
        card.add(details, BorderLayout.EAST);
        card.setMaximumSize(new Dimension(Integer.MAX_VALUE, 145));
        card.setAlignmentX(Component.LEFT_ALIGNMENT);
        return card;
    }
}
