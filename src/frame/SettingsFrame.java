package frame;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.event.ActionListener;

import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.io.File;
import javax.swing.*;

public class SettingsFrame extends JFrame {

    private ImageIcon createImageIcon(String path) {
        return new ImageIcon(BaseFrame.class.getResource("/images/" + path + ".png"));
    }

    private JButton createButton(String txt, ActionListener e, int width, int height, String icon) {
        JButton button = new JButton(txt);
        button.setMaximumSize(new Dimension(width, height));
        button.setFont(new Font("Segeo UI", Font.BOLD, 16));
        button.setHorizontalTextPosition(JButton.LEFT);
        button.setFocusable(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        if (icon != null && !icon.isEmpty()) {
            button.setIcon(createImageIcon(icon));
        }

        button.addActionListener(e);
        return button;
    }

    private JLabel createChangeThemeLabel() {
        JLabel changeThemeLabel = new JLabel(StaticValues.isDarkMode ? "Dark Mode" : "Light Mode");
        changeThemeLabel.setIcon(StaticValues.isDarkMode ? createImageIcon("D") : createImageIcon("L"));

        changeThemeLabel.setFont(new Font("Segeo UI", Font.BOLD, 16));
        changeThemeLabel.setForeground(Color.white);
        changeThemeLabel.setIconTextGap(6);

        return changeThemeLabel;
    }

    private void createPanel(JPanel container) {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(StaticValues.backgroundColor);
        panel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 60));

        panel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(StaticValues.isDarkMode ? Color.gray : Color.black),
                BorderFactory.createEmptyBorder(8, 20, 8, 20)
        ));
        JLabel l1 = createChangeThemeLabel();
        panel.add(l1, BorderLayout.WEST);
        JButton button = createButton("Change Theme", e -> {

            StaticValues.changeTheme(true);
            dispose();
            new SettingsFrame();

        }, 100, 55, "theme");
        panel.add(button, BorderLayout.EAST);
        container.add(panel);
    }

    private void createPanel2(JPanel container) {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(StaticValues.backgroundColor);
        panel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 60));

        panel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(StaticValues.isDarkMode ? Color.gray : Color.black),
                BorderFactory.createEmptyBorder(8, 20, 8, 20)
        ));
        JLabel l1 = new JLabel("Delete all data (Users and Books)");
        l1.setFont(new Font("Segeo UI", Font.BOLD, 16));
        l1.setForeground(Color.white);
        panel.add(l1, BorderLayout.WEST);
        JButton button = createButton("Delete", e -> {

            int confirm = JOptionPane.showConfirmDialog(
                    null,
                    "Are you sure you want to delete the database file? This action cannot be undone.\nThis will exit the application.",
                    "Confirm Deletion",
                    JOptionPane.YES_NO_OPTION
            );

            if (confirm == JOptionPane.YES_OPTION) {
                String dbFilePath = "library.db";

                File dbFile = new File(dbFilePath);

                try {
                    if (dbFile.exists() && dbFile.delete()) {
                        JOptionPane.showMessageDialog(null, "Database deleted successfully.");
                        System.exit(0);

                    } else {
                        JOptionPane.showMessageDialog(null, "Failed to delete database or file not found.");
                    }
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(null, "Error deleting file: " + ex.getMessage());
                }
            }

        }, 100, 55, "sqldelete");
        panel.add(button, BorderLayout.EAST);
        container.add(panel);
    }

    private void initUi() {
        JPanel contentPanel = new JPanel();

        contentPanel.setLayout(new BorderLayout(20, 20));
        contentPanel.setBorder(BorderFactory.createEmptyBorder(36, 16, 16, 16));
        JPanel bodyPanel = new JPanel();

        bodyPanel.setLayout(new BoxLayout(bodyPanel, BoxLayout.Y_AXIS));

        bodyPanel.add(Box.createVerticalStrut(32));

        contentPanel.add(bodyPanel);
        createPanel(bodyPanel);
        bodyPanel.add(Box.createVerticalStrut(16));
        createPanel2(bodyPanel);
        add(contentPanel);
    }

    public SettingsFrame() {
        setIconImage(createImageIcon("settings").getImage());
        setTitle("Settings Screen");
        setResizable(false);
        setSize(500, 350);
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
                new BaseFrame();
            }
        });
        setLocationRelativeTo(null);
        initUi();
        setVisible(true);
    }
}
