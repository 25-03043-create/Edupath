package edupath;

import javax.swing.SwingUtilities;
import javax.swing.UIManager;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception ignored) {
                // Use Java's default look and feel if the system theme is unavailable.
            }
            java.awt.Font appFont = new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 13);
            String[] fontKeys = {
                "Label.font", "Button.font", "ToggleButton.font", "CheckBox.font",
                "RadioButton.font", "TextField.font", "PasswordField.font", "TextArea.font",
                "TextPane.font", "EditorPane.font", "ComboBox.font", "List.font",
                "Table.font", "TableHeader.font", "Menu.font", "MenuItem.font",
                "OptionPane.messageFont", "TabbedPane.font"
            };
            for (String key : fontKeys) {
                UIManager.put(key, appFont);
            }
            new EduPathFrame().setVisible(true);
        });
    }
}
