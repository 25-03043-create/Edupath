package edupath;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableCellRenderer;
import java.awt.*;
import java.util.List;
import java.util.Map;
import java.util.LinkedHashMap;

/** Side-by-side comparison using only information held by CollegeProgram. */
public class CourseComparisonDialog extends JDialog {
    private static final Color NAVY = new Color(12, 31, 65);
    private static final Color BLUE = new Color(55, 112, 195);
    private final List<CollegeProgram> programs;
    private final Map<String, Double> compatibilityScores;
    private final JList<CollegeProgram> selector;
    private final DefaultTableModel comparisonModel = new DefaultTableModel(new Object[]{"Information"}, 0) {
        @Override public boolean isCellEditable(int row, int column) { return false; }
    };
    private final JTable comparison = new JTable(comparisonModel);

    public CourseComparisonDialog(Frame owner, List<CollegeProgram> programs) {
        this(owner, programs, new LinkedHashMap<>());
    }

    /** Opens comparison with the exact programs returned by Get My Top 3 Recommendations. */
    public CourseComparisonDialog(Frame owner, List<RecommendationResult> results, boolean recommendedPrograms) {
        this(owner, results.stream().map(RecommendationResult::getProgram).toList(),
                buildScoreMap(results));
        if (recommendedPrograms && !programs.isEmpty()) {
            selector.setSelectionInterval(0, programs.size() - 1);
            renderComparison();
        }
    }

    private CourseComparisonDialog(Frame owner, List<CollegeProgram> programs,
                                   Map<String, Double> compatibilityScores) {
        super(owner, "EduPath | Course Comparison", true);
        this.programs = programs;
        this.compatibilityScores = compatibilityScores;
        setSize(900, 650); setMinimumSize(new Dimension(720, 520)); setLocationRelativeTo(owner);
        JPanel root = new JPanel(new BorderLayout(10, 10)); root.setBackground(new Color(241, 246, 253));
        JLabel title = new JLabel("Compare College Programs"); title.setFont(new Font("Segoe UI", Font.BOLD, 23));
        title.setForeground(NAVY); title.setBorder(new EmptyBorder(18, 20, 0, 20)); root.add(title, BorderLayout.NORTH);
        selector = new JList<>(programs.toArray(new CollegeProgram[0]));
        selector.setSelectionMode(ListSelectionModel.MULTIPLE_INTERVAL_SELECTION);
        selector.setVisibleRowCount(7); selector.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        selector.setCellRenderer((l,v,i,s,f)->{ JLabel x=new JLabel(v.getCode()+" — "+v.getName()); x.setOpaque(true); x.setBorder(new EmptyBorder(7,8,7,8)); x.setBackground(s?new Color(220,234,255):Color.WHITE); return x; });
        comparison.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        comparison.setRowHeight(58);
        comparison.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
        comparison.setFillsViewportHeight(true);
        comparison.setDefaultRenderer(Object.class, new javax.swing.table.DefaultTableCellRenderer() {
            @Override public Component getTableCellRendererComponent(JTable table, Object value,
                    boolean selected, boolean focus, int row, int column) {
                JTextArea area = new JTextArea(value == null ? "" : value.toString());
                area.setLineWrap(true); area.setWrapStyleWord(true); area.setOpaque(true);
                area.setFont(new Font("Segoe UI", Font.PLAIN, 12));
                area.setBorder(new EmptyBorder(7, 8, 7, 8));
                area.setBackground(selected ? new Color(220,234,255) : Color.WHITE);
                return area;
            }
        });
        JSplitPane split = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, new JScrollPane(selector), new JScrollPane(comparison));
        split.setResizeWeight(.34); split.setBorder(new EmptyBorder(0,20,0,20)); root.add(split, BorderLayout.CENTER);
        JButton compare = new JButton("Compare Selected"); compare.setBackground(BLUE); compare.setForeground(Color.WHITE); compare.setFocusPainted(false);
        compare.addActionListener(e -> renderComparison());
        JButton close = new JButton("Close"); close.addActionListener(e -> dispose());
        JPanel footer = new JPanel(new FlowLayout(FlowLayout.RIGHT,10,10)); footer.setBackground(Color.WHITE); footer.add(compare); footer.add(close); root.add(footer,BorderLayout.SOUTH);
        setContentPane(root);
    }
    private void renderComparison() {
        List<CollegeProgram> selected = selector.getSelectedValuesList();
        if (selected.size() < 2) {
            JOptionPane.showMessageDialog(this, "Select at least two programs to compare.",
                    "Select Programs", JOptionPane.INFORMATION_MESSAGE);
            return;
        }
        String[] columns = new String[selected.size() + 1];
        columns[0] = "Comparison Area";
        for (int i = 0; i < selected.size(); i++)
            columns[i + 1] = selected.get(i).getCode() + " — " + selected.get(i).getName();
        comparisonModel.setDataVector(new Object[0][0], columns);
        addRow(selected, "Description", CollegeProgram::getDescription);
        if (!compatibilityScores.isEmpty()) {
            addRow(selected, "Compatibility Score", p -> {
                Double score = compatibilityScores.get(p.getCode());
                return score == null ? "Not available" : String.format("%.1f%%", score);
            });
        }
        addRow(selected, "Related Subjects", p -> p.getSubjects().toString());
        addRow(selected, "Core Learnings / Curriculum Information", p -> String.join("\n• ", p.getCoreLearnings()));
        addRow(selected, "Skills", p -> p.getSkills().toString());
        addRow(selected, "Related SHS Strands", p -> p.getRelatedStrands().toString());
        addRow(selected, "Possible Career Opportunities", p -> String.join("\n• ", p.getPossibleJobs()));
        comparison.getColumnModel().getColumn(0).setPreferredWidth(155);
        for (int i = 1; i < columns.length; i++) comparison.getColumnModel().getColumn(i).setPreferredWidth(260);
    }

    private static Map<String, Double> buildScoreMap(List<RecommendationResult> results) {
        Map<String, Double> scores = new LinkedHashMap<>();
        for (RecommendationResult result : results) {
            scores.put(result.getProgram().getCode(), result.getTotalScore());
        }
        return scores;
    }

    private void addRow(List<CollegeProgram> selected, String heading,
                        java.util.function.Function<CollegeProgram, String> value) {
        Object[] row = new Object[selected.size() + 1];
        row[0] = heading;
        for (int i = 0; i < selected.size(); i++) row[i + 1] = value.apply(selected.get(i));
        comparisonModel.addRow(row);
    }
}
