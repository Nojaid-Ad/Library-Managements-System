package frame;

import java.sql.*;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;

import java.awt.Container;
import java.awt.Cursor;
import java.awt.Dimension;

import java.awt.Font;
import java.awt.event.ActionListener;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import javax.swing.*;
import javax.swing.border.Border;
import javax.swing.border.EmptyBorder;
import javax.swing.border.TitledBorder;
import javax.swing.event.ListSelectionEvent;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import java.time.LocalDate;

public final class BaseFrame extends JFrame {

    private DefaultTableModel model;
    private DefaultTableModel usersModel;

    private JTable booksTable;
    private JTable usersTable;
    private JPanel bodyPanel;
    private JPanel sideBarPanel;
    private final String[] languages = {"Arabic", "English", "French", "German", "Italian", "Spanish"};
    private final String[] bookingStatus = {"Booked", "Returned", "Overdue", "Lost"};
    private final String[] searchBy = {"Title", "Author", "ISBN", "ID", "Language"};
    private final String[] userSearchBy = {"User Name", "Phone Number", "Email", "ID"};
    private final String[] bookingSearchBy = {"Book Title", "User Name", "Phone Number", "ID", "ISBN"};
    private final String[] addBookingSearchBy = {"Book Title", "User Name", "Phone Number", "Book ID", "User ID", "ISBN"};
    private final String sideBarItems[] = {"Home Screen", "Settings Screen", "Show Books", "Add Books", "Update Books", "Delete Books", "Borrowed Books", "Borrow a Book", "Update User", "Delete User"};
    private final String sideBarIcons[] = {"home", "settings", "show", "add", "edit", "delete", "bookedbooks", "addbooked", "updateuser", "deleteuser"};
    private int pageNum = 0;

    private ImageIcon createImageIcon(String path) {
        return new ImageIcon(getClass().getResource("/images/" + path + ".png"));
    }
    private final String[] col = {"ID", "ISBN", "Book Title", "Author Name", "Book Category", "Language", "Pages", "Publish Date", "Is Availabel"};
    private final String[] usersCol = {"ID", "Name", "Phone Number", "Email", "Address"};
    private final String[] bookedBooksCol = {
        "ID",
        "User Name",
        "Phone Number",
        "Book Title",
        "ISBN",
        "Booked Date",
        "Due Date",
        "Returned Date",
        "Status"
    };

    private Font myFont(int style, int size) {
        return new Font("Segoe UI", style, size);
    }

    private JTextField createTextField(JPanel panel, String hint, String icon) {
        Border normalBorder = BorderFactory.createLineBorder(StaticValues.borderColor, 1);
        Border focusBorder = BorderFactory.createLineBorder(StaticValues.borderColor, 2);

        JPanel content = new JPanel(new BorderLayout());
        content.setBackground(Color.white);
        content.setMaximumSize(new Dimension(305, 40));
        content.setBorder(normalBorder);
        panel.add(content);

        JLabel iconLabel = new JLabel(createImageIcon(icon));
        iconLabel.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));
        content.add(iconLabel, BorderLayout.WEST);
        iconLabel.setBackground(StaticValues.iconBackgrounColor);
        iconLabel.setOpaque(true);

        JTextField textField = new JTextField(hint);
        content.setAlignmentX(JPanel.LEFT_ALIGNMENT);
        content.setAlignmentY(JPanel.CENTER_ALIGNMENT);
        textField.setForeground(StaticValues.hintColor);
        textField.setFont(myFont(Font.PLAIN, 18));
        textField.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));
        textField.setMaximumSize(new Dimension(300, 35));
        content.add(textField, BorderLayout.CENTER);

        textField.addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) {
                content.setBorder(focusBorder);
                if (textField.getText().equals(hint)) {
                    textField.setText("");
                    textField.setForeground(StaticValues.typingColor);
                }
            }

            @Override
            public void focusLost(FocusEvent e) {
                content.setBorder(normalBorder);
                if (textField.getText().isEmpty()) {
                    textField.setText(hint);
                    textField.setForeground(StaticValues.hintColor);
                }
            }
        });

        return textField;
    }

    private TitledBorder myBorder(String txt) {
        TitledBorder border = new TitledBorder(txt);
        border.setTitleFont(myFont(Font.BOLD, 16));
        border.setTitleJustification(TitledBorder.CENTER);
        return border;
    }

    private JLabel createCardLabel(JPanel panel, String txt, String value, String icon) {
        JLabel label = new JLabel(value);

        label.setMaximumSize(new Dimension(300, 200));
        label.setPreferredSize(new Dimension(300, 200));
        label.setOpaque(true);
        label.setBackground(StaticValues.cardColor);
        label.setFont(myFont(Font.BOLD, 34));
        label.setForeground(StaticValues.foregroundColor);
        label.setBorder(myBorder(txt));
        label.setHorizontalAlignment(JLabel.CENTER);
        label.setIcon(createImageIcon(icon));
        label.setIconTextGap(16);
        panel.add(label);
        return label;
    }

    private JLabel createLabel(JPanel panel, String txt, Color foreground, String path) {
        JLabel label = new JLabel(txt);
        label.setBackground(StaticValues.backgroundColor);

        label.setForeground(foreground);
        if (!path.isEmpty() && path != null) {
            label.setIcon(createImageIcon(path));
        }
        label.setBorder(new EmptyBorder(16, 20, 16, 0));
        label.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {

                label.setBackground(StaticValues.hover);

                switch (txt) {

                    case "Home Screen":
                        label.setCursor(new Cursor(Cursor.HAND_CURSOR));

                        break;
                    case "Settings Screen":
                        label.setCursor(new Cursor(Cursor.HAND_CURSOR));

                    case "Show Books":
                        label.setCursor(new Cursor(Cursor.HAND_CURSOR));

                        break;
                    case "Add Books":
                        label.setCursor(new Cursor(Cursor.HAND_CURSOR));

                        break;
                    case "Update Books":
                        label.setCursor(new Cursor(Cursor.HAND_CURSOR));

                        break;
                    case "Delete Books":
                        label.setCursor(new Cursor(Cursor.HAND_CURSOR));

                        break;

                    case "Borrowed Books":
                        label.setCursor(new Cursor(Cursor.HAND_CURSOR));

                        break;
                    case "Borrow a Book":
                        label.setCursor(new Cursor(Cursor.HAND_CURSOR));

                        break;
                    case "Update User":
                        label.setCursor(new Cursor(Cursor.HAND_CURSOR));

                        break;
                    case "Delete User":
                        label.setCursor(new Cursor(Cursor.HAND_CURSOR));

                        break;
                }
            }

            @Override
            public void mouseExited(MouseEvent e) {
                label.setBackground(StaticValues.backgroundColor);
            }

            @Override
            public void mousePressed(MouseEvent e) {
                if (txt != "Logout") {
                    label.setBackground(StaticValues.pressed);
                } else {
                    label.setBackground(new Color(255, 100, 100));
                }
                switch (txt) {

                    case "Home Screen":

                        if (pageNum != 0) {
                            homePage();
                            pageNum = 0;
                        }
                        break;
                    case "Settings Screen":

                        dispose();
                        new SettingsFrame();
                        break;
                    case "Show Books":

                        if (pageNum != 1) {
                            showBooks();
                            pageNum = 1;
                        }
                        break;
                    case "Add Books":

                        if (pageNum != 2) {
                            addBook();
                            pageNum = 2;
                        }

                        break;
                    case "Update Books":

                        if (pageNum != 3) {
                            updateBook();
                            pageNum = 3;
                        }
                        break;
                    case "Delete Books":

                        if (pageNum != 4) {
                            deleteBook();
                            pageNum = 4;
                        }
                        break;

                    case "Borrowed Books":

                        if (pageNum != 5) {
                            showBookedBooks();
                            DBConnection.updateOverdueStatus();
                            pageNum = 5;
                        }
                        break;
                    case "Borrow a Book":
                        if (pageNum != 6) {
                            bookingBook();

                            pageNum = 6;
                        }
                        break;
                    case "Update User":
                        if (pageNum != 7) {
                            updateUser();

                            pageNum = 7;
                        }
                        break;
                    case "Delete User":
                        if (pageNum != 8) {
                            deleteUser();

                            pageNum = 8;
                        }
                        break;

                }
            }

            @Override
            public void mouseReleased(MouseEvent e) {
                label.setBackground(StaticValues.hover);
            }

        });
        label.setIconTextGap(12);
        panel.add(label);
        return label;
    }

    private JPanel createPanel(Container container, int width, int height, Color background, String postion) {
        JPanel panel = new JPanel();
        panel.setBackground(background);
        panel.setPreferredSize(new Dimension(width, height));

        if (postion.isEmpty() || postion == null) {
            container.add(panel);
        } else {
            container.add(panel, postion);
        }
        return panel;
    }

    private JButton createButton(JPanel panel, String txt, ActionListener e, int width, int height, String icon) {
        JButton button = new JButton(txt);
        button.setMaximumSize(new Dimension(width, height));
        button.setFont(myFont(Font.BOLD, 16));
        button.setHorizontalTextPosition(JButton.LEFT);
        button.setFocusable(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        if (icon != null && !icon.isEmpty()) {
            button.setIcon(createImageIcon(icon));
        }
        panel.add(button);
        button.addActionListener(e);
        return button;
    }

    private void sideBar() {

        sideBarPanel = createPanel(this, 240, Integer.MIN_VALUE, StaticValues.backgroundColor, BorderLayout.WEST);
        sideBarPanel.setLayout(new BoxLayout(sideBarPanel, BoxLayout.Y_AXIS));

        JLabel titleLabel = createLabel(sideBarPanel, "Library Managment", Color.white, "Books");
        titleLabel.setFont(myFont(Font.BOLD, 22));
        titleLabel.setVerticalTextPosition(JLabel.BOTTOM);
        titleLabel.setHorizontalTextPosition(JLabel.CENTER);
        sideBarPanel.add(Box.createVerticalStrut(16));
        JLabel[] items = new JLabel[sideBarItems.length];
        JPanel scrollPanel = new JPanel();
        scrollPanel.setBackground(StaticValues.backgroundColor);
        scrollPanel.setLayout(new BoxLayout(scrollPanel, BoxLayout.Y_AXIS));
        JScrollPane scroll = new JScrollPane(scrollPanel);
        scroll.setBorder(BorderFactory.createEmptyBorder());
        sideBarPanel.add(scroll);
        for (int x = 0; x < items.length; x++) {
            if (x == 2) {

                createLabel(scrollPanel, "Features", new Color(0xFFD3D3D3), "");

            } else if (x == 6) {
                createLabel(scrollPanel, " Borrowing", new Color(0xFFD3D3D3), "");

            } else if (x == 8) {
                createLabel(scrollPanel, " Manage Users", new Color(0xFFD3D3D3), "");

            }
            items[x] = createLabel(scrollPanel, sideBarItems[x], Color.white, sideBarIcons[x]);
            items[x].setFont(myFont(Font.PLAIN, 18));
            items[x].setOpaque(true);
            items[x].setMaximumSize(new Dimension(Integer.MAX_VALUE, 60));
        }
        scrollPanel.add(Box.createVerticalGlue());
        JLabel logout = createLabel(scrollPanel, "Logout", Color.red, "logout");
        logout.setFont(myFont(Font.PLAIN, 18));
        logout.setOpaque(true);
        logout.setMaximumSize(new Dimension(Integer.MAX_VALUE, 60));

    }

    private JTable createTable(DefaultTableModel model, String[] columns) {

        for (String x : columns) {
            model.addColumn(x);
        }
        JTable table = new JTable(model);
        table.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value,
                    boolean isSelected, boolean hasFocus,
                    int row, int column) {
                Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);

                setHorizontalAlignment(SwingConstants.CENTER);

                if (!isSelected) {
                    if (row % 2 != 0) {
                        c.setBackground(StaticValues.tableRowColor);
                    } else {
                        c.setBackground(StaticValues.tableRow2Color);
                    }
                } else {
                    c.setBackground(table.getSelectionBackground());
                }
                setBorder(BorderFactory.createMatteBorder(1, 1, 1, 1, table.getGridColor()));
                return c;
            }
        });

        JTableHeader header = table.getTableHeader();

        table.setGridColor(StaticValues.borderColor);
        table.setFont(myFont(Font.PLAIN, 13));
        table.setRowHeight(30);
        table.setSelectionBackground(StaticValues.hover);
        table.setSelectionForeground(Color.white);

        header.setFont(myFont(Font.BOLD, 13));
        header.setForeground(Color.white);
        header.setBackground(StaticValues.backgroundColor);
        header.setPreferredSize(new Dimension(100, 35));

        return table;
    }

    private int id = -1;
    private int userID = -1;

    private void homePage() {
        if (bodyPanel != null) {
            bodyPanel.removeAll();
            bodyPanel.revalidate();
            bodyPanel.repaint();
        }
        JPanel contentPanelTop = createPanel(bodyPanel, Integer.MAX_VALUE, 250, StaticValues.secondBackgroundColor, BorderLayout.NORTH);
        contentPanelTop.setLayout(new BoxLayout(contentPanelTop, BoxLayout.Y_AXIS));
        JPanel titlePanel = createPanel(contentPanelTop, Integer.MAX_VALUE, 100, StaticValues.backgroundColor, "");

        titlePanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 75));
        titlePanel.setLayout(new BoxLayout(titlePanel, BoxLayout.Y_AXIS));

        JLabel title = createLabel(titlePanel, "Home Screen ", Color.white, "home");

        title.setFont(myFont(Font.BOLD, 30));
        title.setAlignmentX(JLabel.CENTER_ALIGNMENT);
        titlePanel.add(Box.createVerticalGlue());
        contentPanelTop.add(Box.createVerticalStrut(32));
        //-------------------------------------------------------------------------------------------
        JPanel card = createPanel(contentPanelTop, 0, 0, StaticValues.secondBackgroundColor, "");
        card.setLayout(new BoxLayout(card, BoxLayout.X_AXIS));
        card.setMaximumSize(new Dimension(Integer.MAX_VALUE, 150));

        card.add(Box.createHorizontalGlue());
        createCardLabel(card, "Number of Books", "" + DBConnection.getBooksCount(), "booknumber");
        card.add(Box.createHorizontalGlue());
        card.add(Box.createHorizontalGlue());
        createCardLabel(card, "Number of Borrowed Books", "" + DBConnection.getBookedBooksCount(), "booked");
        card.add(Box.createHorizontalGlue());
        card.add(Box.createHorizontalGlue());
        createCardLabel(card, "Number of Borrowers", "" + DBConnection.getUsersCount(), "users");
        card.add(Box.createHorizontalGlue());

        //-------------------------------------------------------------------------------------------
        contentPanelTop.add(Box.createVerticalStrut(32));
        JPanel tablePanel = createPanel(bodyPanel, 0, 0, StaticValues.secondBackgroundColor, BorderLayout.CENTER);
        tablePanel.setLayout(new BoxLayout(tablePanel, BoxLayout.X_AXIS));

        model = new DefaultTableModel() {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        booksTable = createTable(model, col);

        JScrollPane scroll = new JScrollPane(booksTable);
        tablePanel.add(scroll);
        DBConnection.readBooksData(model);

        tablePanel.add(Box.createHorizontalStrut(20));

        usersModel = new DefaultTableModel() {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        usersTable = createTable(usersModel, usersCol);
        JScrollPane s = new JScrollPane(usersTable);
        s.setBorder(BorderFactory.createLineBorder(StaticValues.backgroundColor));
        scroll.setBorder(BorderFactory.createLineBorder(StaticValues.backgroundColor));

        DBConnection.readUsersData(usersModel);
        tablePanel.add(s);

    }

    private void showBooks() {
        if (bodyPanel != null) {
            bodyPanel.removeAll();
            bodyPanel.revalidate();
            bodyPanel.repaint();
        }
        JPanel contentPanelTop = createPanel(bodyPanel, Integer.MAX_VALUE, 200, StaticValues.secondBackgroundColor, BorderLayout.NORTH);
        contentPanelTop.setLayout(new BoxLayout(contentPanelTop, BoxLayout.Y_AXIS));
        JPanel titlePanel = createPanel(contentPanelTop, Integer.MAX_VALUE, 100, StaticValues.backgroundColor, "");

        titlePanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 75));
        titlePanel.setLayout(new BoxLayout(titlePanel, BoxLayout.Y_AXIS));

        JLabel title = createLabel(titlePanel, "Show Books ", Color.white, "show");

        title.setFont(myFont(Font.BOLD, 30));
        title.setAlignmentX(JLabel.CENTER_ALIGNMENT);
        titlePanel.add(Box.createVerticalGlue());
        contentPanelTop.add(Box.createVerticalStrut(32));
        //________________________________________________
        JPanel searchBar = new JPanel();
        searchBar.setLayout(new BoxLayout(searchBar, BoxLayout.X_AXIS));
        searchBar.setBackground(StaticValues.secondBackgroundColor);
        searchBar.setMaximumSize(new Dimension(Integer.MAX_VALUE, 60));
        JLabel l1 = new JLabel("Search By: ");
        l1.setForeground(StaticValues.foregroundColor);
        searchBar.add(l1);
        l1.setFont(myFont(Font.PLAIN, 18));

        JComboBox comboBox = new JComboBox(searchBy);
        comboBox.setMaximumSize(new Dimension(110, 40));
        comboBox.setFont(myFont(Font.PLAIN, 16));
        comboBox.setCursor(new Cursor(Cursor.HAND_CURSOR));
        searchBar.add(comboBox);
        searchBar.add(Box.createHorizontalStrut(16));
        JTextField textField = createTextField(searchBar, "Search Book...", "search");
        searchBar.add(Box.createHorizontalStrut(16));
        createButton(searchBar, "Search", e -> {
            DBConnection.searchBooksData(comboBox, textField.getText(), model);
        }, 90, 40, "");
        textField.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {

                if (e.getKeyCode() == KeyEvent.VK_ENTER) {

                    DBConnection.searchBooksData(comboBox, textField.getText(), model);
                }
            }

        });
        contentPanelTop.add(searchBar);

        //---------------------------------------------------------
        JPanel tablePanel = createPanel(bodyPanel, 0, 0, StaticValues.secondBackgroundColor, BorderLayout.CENTER);
        tablePanel.setLayout(new BoxLayout(tablePanel, BoxLayout.Y_AXIS));

        model = new DefaultTableModel() {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        booksTable = createTable(model, col);

        JScrollPane scroll = new JScrollPane(booksTable);
        scroll.setBorder(BorderFactory.createLineBorder(StaticValues.backgroundColor));

        tablePanel.add(scroll);
        DBConnection.readBooksData(model);

    }

    private void addBook() {
        if (bodyPanel != null) {
            bodyPanel.removeAll();
            bodyPanel.revalidate();
            bodyPanel.repaint();
        }
        JPanel contentPanelTop = createPanel(bodyPanel, Integer.MAX_VALUE, 400, StaticValues.secondBackgroundColor, BorderLayout.NORTH);
        contentPanelTop.setLayout(new BoxLayout(contentPanelTop, BoxLayout.Y_AXIS));
        JPanel titlePanel = createPanel(contentPanelTop, Integer.MAX_VALUE, 100, StaticValues.backgroundColor, "");

        titlePanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 75));
        titlePanel.setLayout(new BoxLayout(titlePanel, BoxLayout.Y_AXIS));

        JLabel title = createLabel(titlePanel, "Add New Book", Color.white, "add");

        title.setFont(myFont(Font.BOLD, 30));
        title.setAlignmentX(JLabel.CENTER_ALIGNMENT);
        titlePanel.add(Box.createVerticalGlue());
        contentPanelTop.add(Box.createVerticalStrut(64));
        //---------------------------------------
        JPanel panel1 = new JPanel();
        panel1.setLayout(new BoxLayout(panel1, BoxLayout.X_AXIS));
        panel1.setBackground(StaticValues.secondBackgroundColor);

        panel1.setMaximumSize(new Dimension(Integer.MAX_VALUE, 45));
        contentPanelTop.add(panel1);

        JTextField titleField = createTextField(panel1, "Book Title", "title");
        panel1.add(Box.createHorizontalStrut(32));
        JTextField authorField = createTextField(panel1, "Author Name", "author");
        panel1.add(Box.createHorizontalStrut(32));
        JLabel labelLanguage = createLabel(panel1, "Select book language:  ", StaticValues.foregroundColor, "language");
        labelLanguage.setFont(myFont(Font.PLAIN, 18));

        JComboBox langBox = new JComboBox(languages);

        langBox.setMaximumSize(new Dimension(100, 40));
        langBox.setFont(myFont(Font.PLAIN, 16));
        langBox.setToolTipText("Select the language of the book");
        langBox.setCursor(new Cursor(Cursor.HAND_CURSOR));
        panel1.add(langBox);

        contentPanelTop.add(Box.createVerticalStrut(32));
        //-------------------------------
        JPanel panel2 = new JPanel();
        panel2.setLayout(new BoxLayout(panel2, BoxLayout.X_AXIS));
        panel2.setBackground(StaticValues.secondBackgroundColor);
        panel2.setMaximumSize(new Dimension(Integer.MAX_VALUE, 45));
        contentPanelTop.add(panel2);

        JTextField bookNumberField = createTextField(panel2, "Book Number(ISBN)", "isbn");
        panel2.add(Box.createHorizontalStrut(32));
        JTextField categoryField = createTextField(panel2, "Book Category", "type");
        panel2.add(Box.createHorizontalStrut(32));
        createLabel(panel2, "", StaticValues.foregroundColor, "isBooked");

        JCheckBox isBooked = new JCheckBox("  Availabel: ");
        isBooked.setHorizontalTextPosition(JCheckBox.LEFT);
        isBooked.setFont(myFont(Font.PLAIN, 18));
        isBooked.setFocusable(false);
        isBooked.setCursor(new Cursor(Cursor.HAND_CURSOR));
        isBooked.setToolTipText("This book is Booked or not");
        isBooked.setSelected(true);
        isBooked.setIcon(createImageIcon("uncheck"));
        isBooked.setSelectedIcon(createImageIcon("check"));

        panel2.add(isBooked);

        contentPanelTop.add(Box.createVerticalStrut(32));
        //--------------------------------------

        JPanel panel3 = new JPanel();
        panel3.setLayout(new BoxLayout(panel3, BoxLayout.X_AXIS));

        panel3.setMaximumSize(new Dimension(Integer.MAX_VALUE, 45));
        contentPanelTop.add(panel3);
        panel3.setBackground(StaticValues.secondBackgroundColor);
        JTextField pagesNumberField = createTextField(panel3, "Number of pages", "page");
        panel3.add(Box.createHorizontalStrut(32));
        JTextField dateField = createTextField(panel3, "Publish Date YY-MM-DD", "publishDate");
        panel3.add(Box.createHorizontalStrut(56));

        JButton addButton = createButton(panel3, "Add Book", e -> {
            if (!pagesNumberField.getText().equals("Number of pages")) {
                int pageNumber = 0;
                Date publishDate = new Date(System.currentTimeMillis());
                try {
                    pageNumber = Integer.parseInt(pagesNumberField.getText());
                    publishDate = Date.valueOf(dateField.getText());
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(null, "Please enter a valid number for the page count.");
                } catch (IllegalArgumentException ex) {
                    JOptionPane.showMessageDialog(null, "Invalid date format. Please use yyyy-MM-dd.");
                }
                if (pageNumber >= 0) {
                    DBConnection.addBook(titleField.getText(), authorField.getText(), categoryField.getText(), bookNumberField.getText(), langBox.getSelectedItem().toString(), pageNumber, Date.valueOf(dateField.getText()), isBooked.isSelected(), model);
                } else {
                    JOptionPane.showMessageDialog(null, "The 'Number of Pages' field cannot be negative.");

                }
            } else {
                JOptionPane.showMessageDialog(null, "The 'Number of Pages' field cannot be empty.");
            }

        },
                200, 40, "addnew");
        addButton.setToolTipText(
                "Add new book from the data you entered");

        //-----------------------------------
        JPanel tablePanel = createPanel(bodyPanel, 0, 0, StaticValues.secondBackgroundColor, BorderLayout.CENTER);

        tablePanel.setLayout(
                new BoxLayout(tablePanel, BoxLayout.Y_AXIS));

        model = new DefaultTableModel() {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        booksTable = createTable(model, col);

        JScrollPane scroll = new JScrollPane(booksTable);
        scroll.setBorder(BorderFactory.createLineBorder(StaticValues.backgroundColor));

        tablePanel.add(scroll);

    }

    private void updateBook() {

        if (bodyPanel != null) {
            bodyPanel.removeAll();
            bodyPanel.revalidate();
            bodyPanel.repaint();
        }
        JPanel contentPanelTop = createPanel(bodyPanel, Integer.MAX_VALUE, 440, StaticValues.secondBackgroundColor, BorderLayout.NORTH);
        contentPanelTop.setLayout(new BoxLayout(contentPanelTop, BoxLayout.Y_AXIS));
        JPanel titlePanel = createPanel(contentPanelTop, Integer.MAX_VALUE, 100, StaticValues.backgroundColor, "");

        titlePanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 75));
        titlePanel.setLayout(new BoxLayout(titlePanel, BoxLayout.Y_AXIS));

        JLabel title = createLabel(titlePanel, "Update Book", Color.white, "edit");

        title.setFont(myFont(Font.BOLD, 30));
        title.setAlignmentX(JLabel.CENTER_ALIGNMENT);
        titlePanel.add(Box.createVerticalGlue());
        contentPanelTop.add(Box.createVerticalStrut(16));
        //---------------------------------------

        JPanel searchBar = new JPanel();
        searchBar.setLayout(new BoxLayout(searchBar, BoxLayout.X_AXIS));
        searchBar.setBackground(StaticValues.secondBackgroundColor);
        searchBar.setMaximumSize(new Dimension(Integer.MAX_VALUE, 60));
        JLabel l1 = new JLabel("Search By: ");
        l1.setForeground(StaticValues.foregroundColor);
        searchBar.add(l1);
        l1.setFont(myFont(Font.PLAIN, 18));

        JComboBox comboBox = new JComboBox(searchBy);
        comboBox.setMaximumSize(new Dimension(110, 40));
        comboBox.setFont(myFont(Font.PLAIN, 16));
        comboBox.setCursor(new Cursor(Cursor.HAND_CURSOR));
        searchBar.add(comboBox);
        searchBar.add(Box.createHorizontalStrut(16));
        JTextField textField = createTextField(searchBar, "Search Book...", "search");
        searchBar.add(Box.createHorizontalStrut(16));
        createButton(searchBar, "Search", e -> {
            DBConnection.searchBooksData(comboBox, textField.getText(), model);
        }, 90, 40, "");
        textField.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {

                if (e.getKeyCode() == KeyEvent.VK_ENTER) {

                    DBConnection.searchBooksData(comboBox, textField.getText(), model);
                }
            }

        });
        contentPanelTop.add(searchBar);

        contentPanelTop.add(Box.createVerticalStrut(32));
        //----------------------------------------
        JPanel panel1 = new JPanel();
        panel1.setLayout(new BoxLayout(panel1, BoxLayout.X_AXIS));
        panel1.setBackground(StaticValues.secondBackgroundColor);
        panel1.setMaximumSize(new Dimension(Integer.MAX_VALUE, 45));
        contentPanelTop.add(panel1);

        JTextField titleField = createTextField(panel1, "Book Title", "title");
        panel1.add(Box.createHorizontalStrut(32));
        JTextField authorField = createTextField(panel1, "Author Name", "author");
        panel1.add(Box.createHorizontalStrut(32));
        JLabel labelLanguage = createLabel(panel1, "Select book language:  ", StaticValues.foregroundColor, "language");
        labelLanguage.setFont(myFont(Font.PLAIN, 18));

        JComboBox langBox = new JComboBox(languages);

        langBox.setMaximumSize(new Dimension(100, 40));
        langBox.setFont(myFont(Font.PLAIN, 16));
        langBox.setToolTipText("Select the language of the book");
        langBox.setCursor(new Cursor(Cursor.HAND_CURSOR));
        panel1.add(langBox);

        contentPanelTop.add(Box.createVerticalStrut(32));
        //-------------------------------
        JPanel panel2 = new JPanel();
        panel2.setLayout(new BoxLayout(panel2, BoxLayout.X_AXIS));

        panel2.setMaximumSize(new Dimension(Integer.MAX_VALUE, 45));
        contentPanelTop.add(panel2);
        panel2.setBackground(StaticValues.secondBackgroundColor);

        JTextField bookNumberField = createTextField(panel2, "Book Number(ISBN)", "isbn");
        panel2.add(Box.createHorizontalStrut(32));
        JTextField categoryField = createTextField(panel2, "Book Category", "type");
        panel2.add(Box.createHorizontalStrut(32));
        createLabel(panel2, "", StaticValues.foregroundColor, "isBooked");

        JCheckBox isBooked = new JCheckBox("  Availabel: ");
        isBooked.setHorizontalTextPosition(JCheckBox.LEFT);
        isBooked.setFont(myFont(Font.PLAIN, 18));
        isBooked.setFocusable(false);
        isBooked.setCursor(new Cursor(Cursor.HAND_CURSOR));
        isBooked.setToolTipText("This book is Booked or not");
        isBooked.setSelected(true);
        isBooked.setIcon(createImageIcon("uncheck"));
        isBooked.setSelectedIcon(createImageIcon("check"));

        panel2.add(isBooked);

        contentPanelTop.add(Box.createVerticalStrut(32));
        //--------------------------------------

        JPanel panel3 = new JPanel();
        panel3.setLayout(new BoxLayout(panel3, BoxLayout.X_AXIS));

        panel3.setMaximumSize(new Dimension(Integer.MAX_VALUE, 45));
        contentPanelTop.add(panel3);
        panel3.setBackground(StaticValues.secondBackgroundColor);
        JTextField pagesNumberField = createTextField(panel3, "Number of pages", "page");
        panel3.add(Box.createHorizontalStrut(32));
        JTextField dateField = createTextField(panel3, "Publish Date YY-MM-DD", "publishDate");
        panel3.add(Box.createHorizontalStrut(56));

        JButton addButton = createButton(panel3, "Update Book", e -> {
            if (!pagesNumberField.getText().equals("Number of pages")) {
                int pageNumber = 0;
                Date publishDate = new Date(System.currentTimeMillis());
                try {
                    pageNumber = Integer.parseInt(pagesNumberField.getText());
                    publishDate = Date.valueOf(dateField.getText());
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(null, "Please enter a valid number for the page count.");
                } catch (IllegalArgumentException ex) {
                    JOptionPane.showMessageDialog(null, "Invalid date format. Please use yyyy-MM-dd.");
                }
                if (pageNumber >= 0) {
                    DBConnection.updateBook(this.id, titleField.getText(), authorField.getText(), categoryField.getText(), bookNumberField.getText(), langBox.getSelectedItem().toString(), pageNumber, Date.valueOf(dateField.getText()), isBooked.isSelected());
                } else {
                    JOptionPane.showMessageDialog(null, "The 'Number of Pages' field cannot be negative.");
                }
                model.setRowCount(0);
                DBConnection.readBooksData(model);
            } else {
                JOptionPane.showMessageDialog(null, "The 'Number of Pages' field cannot be empty.");
            }

        },
                200, 40, "update");
        addButton.setToolTipText(
                "Update book by information in fields");

        //-----------------------------------
        JPanel tablePanel = createPanel(bodyPanel, 0, 0, StaticValues.secondBackgroundColor, BorderLayout.CENTER);

        tablePanel.setLayout(
                new BoxLayout(tablePanel, BoxLayout.Y_AXIS));

        model = new DefaultTableModel() {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        booksTable = createTable(model, col);

        JScrollPane scroll = new JScrollPane(booksTable);
        booksTable.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                int selectedRow = booksTable.getSelectedRow();
                if (selectedRow != -1) {
                    int modelRow = booksTable.convertRowIndexToModel(selectedRow);

                    Object idObj = model.getValueAt(modelRow, 0);
                    int id;
                    if (idObj instanceof Integer) {
                        id = (Integer) idObj;
                    } else {
                        JOptionPane.showMessageDialog(null, "Something went wrong with id.");
                        return;
                    }

                    String bookTitle = model.getValueAt(modelRow, 2).toString();
                    String author = model.getValueAt(modelRow, 3).toString();
                    String category = model.getValueAt(modelRow, 4).toString();
                    String isbn = model.getValueAt(modelRow, 1) != null ? model.getValueAt(modelRow, 1).toString() : "";
                    String lang = model.getValueAt(modelRow, 5) != null ? model.getValueAt(modelRow, 5).toString() : "";

                    int pages;
                    Object pagesObj = model.getValueAt(modelRow, 6);
                    if (pagesObj instanceof Integer) {
                        pages = (Integer) pagesObj;
                    } else {
                        pages = 0;
                    }

                    String publishDate = model.getValueAt(modelRow, 7) != null ? model.getValueAt(modelRow, 7).toString() : "";

                    String getIsBooked = model.getValueAt(modelRow, 8).toString();

                    titleField.setText(bookTitle);
                    authorField.setText(author);
                    categoryField.setText(category);
                    bookNumberField.setText(isbn);
                    langBox.setSelectedItem(lang);
                    pagesNumberField.setText(String.valueOf(pages));
                    dateField.setText(publishDate);
                    isBooked.setSelected(getIsBooked.equals("No") ? false : true);

                    titleField.setForeground(StaticValues.foregroundColor);
                    authorField.setForeground(StaticValues.foregroundColor);
                    categoryField.setForeground(StaticValues.foregroundColor);
                    bookNumberField.setForeground(StaticValues.foregroundColor);
                    pagesNumberField.setForeground(StaticValues.foregroundColor);
                    dateField.setForeground(StaticValues.foregroundColor);
                    this.id = id;
                }
            }
        });
        booksTable.getTableHeader().setReorderingAllowed(false);
        DBConnection.readBooksData(model);
        tablePanel.add(scroll);
        scroll.setBorder(BorderFactory.createLineBorder(StaticValues.backgroundColor));

    }

    private void deleteBook() {
        if (bodyPanel != null) {
            bodyPanel.removeAll();
            bodyPanel.revalidate();
            bodyPanel.repaint();
        }
        JPanel contentPanelTop = createPanel(bodyPanel, Integer.MAX_VALUE, 440, StaticValues.secondBackgroundColor, BorderLayout.NORTH);
        contentPanelTop.setLayout(new BoxLayout(contentPanelTop, BoxLayout.Y_AXIS));
        JPanel titlePanel = createPanel(contentPanelTop, Integer.MAX_VALUE, 100, StaticValues.backgroundColor, "");

        titlePanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 75));
        titlePanel.setLayout(new BoxLayout(titlePanel, BoxLayout.Y_AXIS));

        JLabel title = createLabel(titlePanel, "Delete Book", Color.white, "delete");

        title.setFont(myFont(Font.BOLD, 30));
        title.setAlignmentX(JLabel.CENTER_ALIGNMENT);
        titlePanel.add(Box.createVerticalGlue());
        contentPanelTop.add(Box.createVerticalStrut(16));
        //---------------------------------------

        JPanel searchBar = new JPanel();
        searchBar.setLayout(new BoxLayout(searchBar, BoxLayout.X_AXIS));
        searchBar.setBackground(StaticValues.secondBackgroundColor);
        searchBar.setMaximumSize(new Dimension(Integer.MAX_VALUE, 60));
        JLabel l1 = new JLabel("Search By: ");
        l1.setForeground(StaticValues.foregroundColor);
        searchBar.add(l1);
        l1.setFont(myFont(Font.PLAIN, 18));

        JComboBox comboBox = new JComboBox(searchBy);
        comboBox.setMaximumSize(new Dimension(110, 40));
        comboBox.setFont(myFont(Font.PLAIN, 16));
        comboBox.setCursor(new Cursor(Cursor.HAND_CURSOR));
        searchBar.add(comboBox);
        searchBar.add(Box.createHorizontalStrut(16));
        JTextField textField = createTextField(searchBar, "Search Book...", "search");
        searchBar.add(Box.createHorizontalStrut(16));
        createButton(searchBar, "Search", e -> {
            DBConnection.searchBooksData(comboBox, textField.getText(), model);
        }, 90, 40, "");
        textField.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {

                if (e.getKeyCode() == KeyEvent.VK_ENTER) {

                    DBConnection.searchBooksData(comboBox, textField.getText(), model);
                }
            }

        });
        contentPanelTop.add(searchBar);

        contentPanelTop.add(Box.createVerticalStrut(32));
        //----------------------------------------
        JPanel panel1 = new JPanel();
        panel1.setLayout(new BoxLayout(panel1, BoxLayout.X_AXIS));
        panel1.setBackground(StaticValues.secondBackgroundColor);
        panel1.setMaximumSize(new Dimension(Integer.MAX_VALUE, 45));
        contentPanelTop.add(panel1);

        JTextField titleField = createTextField(panel1, "Book Title", "title");

        panel1.add(Box.createHorizontalStrut(32));
        JTextField authorField = createTextField(panel1, "Author Name", "author");

        panel1.add(Box.createHorizontalStrut(32));
        JLabel labelLanguage = createLabel(panel1, "Select book language:  ", StaticValues.foregroundColor, "language");
        labelLanguage.setFont(myFont(Font.PLAIN, 18));

        JComboBox langBox = new JComboBox(languages);

        langBox.setMaximumSize(new Dimension(100, 40));
        langBox.setFont(myFont(Font.PLAIN, 16));
        langBox.setToolTipText("Select the language of the book");
        langBox.setCursor(new Cursor(Cursor.HAND_CURSOR));
        panel1.add(langBox);

        contentPanelTop.add(Box.createVerticalStrut(32));
        //-------------------------------
        JPanel panel2 = new JPanel();
        panel2.setLayout(new BoxLayout(panel2, BoxLayout.X_AXIS));

        panel2.setMaximumSize(new Dimension(Integer.MAX_VALUE, 45));
        contentPanelTop.add(panel2);
        panel2.setBackground(StaticValues.secondBackgroundColor);

        JTextField bookNumberField = createTextField(panel2, "Book Number(ISBN)", "isbn");
        panel2.add(Box.createHorizontalStrut(32));
        JTextField categoryField = createTextField(panel2, "Book Category", "type");
        panel2.add(Box.createHorizontalStrut(32));
        createLabel(panel2, "", StaticValues.foregroundColor, "isBooked");

        JCheckBox isBooked = new JCheckBox("  Availabel: ");
        isBooked.setHorizontalTextPosition(JCheckBox.LEFT);
        isBooked.setFont(myFont(Font.PLAIN, 18));
        isBooked.setFocusable(false);
        isBooked.setCursor(new Cursor(Cursor.HAND_CURSOR));
        isBooked.setToolTipText("This book is Booked or not");
        isBooked.setSelected(true);
        isBooked.setIcon(createImageIcon("uncheck"));
        isBooked.setSelectedIcon(createImageIcon("check"));

        panel2.add(isBooked);

        contentPanelTop.add(Box.createVerticalStrut(32));
        //--------------------------------------

        JPanel panel3 = new JPanel();
        panel3.setLayout(new BoxLayout(panel3, BoxLayout.X_AXIS));

        panel3.setMaximumSize(new Dimension(Integer.MAX_VALUE, 45));
        contentPanelTop.add(panel3);
        panel3.setBackground(StaticValues.secondBackgroundColor);
        JTextField pagesNumberField = createTextField(panel3, "Number of pages", "page");
        panel3.add(Box.createHorizontalStrut(32));
        JTextField dateField = createTextField(panel3, "Publish Date YY-MM-DD", "publishDate");
        panel3.add(Box.createHorizontalStrut(56));

        JButton addButton = createButton(panel3, "Delete Book", e -> {
            if (this.id != -1) {
                int isConfirmed = JOptionPane.showConfirmDialog(null, "Are you sure you want to delete this book \"" + titleField.getText() + "\"?", "Confirm Delete", JOptionPane.YES_NO_OPTION);
                if (isConfirmed == JOptionPane.YES_OPTION) {
                    DBConnection.deleteBook(this.id);
                    this.id = -1;
                    model.setRowCount(0);

                    DBConnection.readBooksData(model);
                }
            } else {
                JOptionPane.showMessageDialog(null, "Please select a book to delete first.");
            }

        },
                200, 40, "sqldelete");
        addButton.setToolTipText(
                "Delete a book by selecting a row");

        //-----------------------------------
        JPanel tablePanel = createPanel(bodyPanel, 0, 0, StaticValues.secondBackgroundColor, BorderLayout.CENTER);

        tablePanel.setLayout(
                new BoxLayout(tablePanel, BoxLayout.Y_AXIS));

        model = new DefaultTableModel() {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        booksTable = createTable(model, col);

        JScrollPane scroll = new JScrollPane(booksTable);
        booksTable.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                int selectedRow = booksTable.getSelectedRow();
                if (selectedRow != -1) {
                    int modelRow = booksTable.convertRowIndexToModel(selectedRow);

                    Object idObj = model.getValueAt(modelRow, 0);
                    int id;
                    if (idObj instanceof Integer) {
                        id = (Integer) idObj;
                    } else {
                        JOptionPane.showMessageDialog(null, "Something went wrong with id.");
                        return;
                    }

                    String bookTitle = model.getValueAt(modelRow, 2).toString();
                    String author = model.getValueAt(modelRow, 3).toString();
                    String category = model.getValueAt(modelRow, 4).toString();
                    String isbn = model.getValueAt(modelRow, 1) != null ? model.getValueAt(modelRow, 1).toString() : "";
                    String lang = model.getValueAt(modelRow, 5) != null ? model.getValueAt(modelRow, 5).toString() : "";

                    int pages;
                    Object pagesObj = model.getValueAt(modelRow, 6);
                    if (pagesObj instanceof Integer) {
                        pages = (Integer) pagesObj;
                    } else {
                        pages = 0;
                    }

                    String publishDate = model.getValueAt(modelRow, 7) != null ? model.getValueAt(modelRow, 7).toString() : "";

                    String getIsBooked = model.getValueAt(modelRow, 8).toString();

                    titleField.setText(bookTitle);
                    authorField.setText(author);
                    categoryField.setText(category);
                    bookNumberField.setText(isbn);
                    langBox.setSelectedItem(lang);
                    pagesNumberField.setText(String.valueOf(pages));
                    dateField.setText(publishDate);
                    isBooked.setSelected(getIsBooked.equals("No") ? true : false);

                    titleField.setForeground(StaticValues.foregroundColor);
                    authorField.setForeground(StaticValues.foregroundColor);
                    categoryField.setForeground(StaticValues.foregroundColor);
                    bookNumberField.setForeground(StaticValues.foregroundColor);
                    pagesNumberField.setForeground(StaticValues.foregroundColor);
                    dateField.setForeground(StaticValues.foregroundColor);
                    this.id = id;
                }
            }
        });
        booksTable.getTableHeader().setReorderingAllowed(false);
        DBConnection.readBooksData(model);
        tablePanel.add(scroll);
        scroll.setBorder(BorderFactory.createLineBorder(StaticValues.backgroundColor));

        langBox.setEnabled(false);

        titleField.setEnabled(false);
        authorField.setEnabled(false);
        bookNumberField.setEnabled(false);
        categoryField.setEnabled(false);
        pagesNumberField.setEnabled(false);
        dateField.setEnabled(false);
        isBooked.setEnabled(false);

    }

    //------------------------------
    private void showBookedBooks() {
        if (bodyPanel != null) {
            bodyPanel.removeAll();
            bodyPanel.revalidate();
            bodyPanel.repaint();
        }
        JPanel contentPanelTop = createPanel(bodyPanel, Integer.MAX_VALUE, 200, StaticValues.secondBackgroundColor, BorderLayout.NORTH);
        contentPanelTop.setLayout(new BoxLayout(contentPanelTop, BoxLayout.Y_AXIS));
        JPanel titlePanel = createPanel(contentPanelTop, Integer.MAX_VALUE, 100, StaticValues.backgroundColor, "");

        titlePanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 75));
        titlePanel.setLayout(new BoxLayout(titlePanel, BoxLayout.Y_AXIS));

        JLabel title = createLabel(titlePanel, "Borrowed Books ", Color.white, "bookedbooks");

        title.setFont(myFont(Font.BOLD, 30));
        title.setAlignmentX(JLabel.CENTER_ALIGNMENT);
        titlePanel.add(Box.createVerticalGlue());
        contentPanelTop.add(Box.createVerticalStrut(32));
        //________________________________________________
        JPanel searchBar = new JPanel();
        searchBar.setLayout(new BoxLayout(searchBar, BoxLayout.X_AXIS));
        searchBar.setBackground(StaticValues.secondBackgroundColor);
        searchBar.setMaximumSize(new Dimension(Integer.MAX_VALUE, 60));
        JLabel l1 = new JLabel("Search By: ");
        l1.setForeground(StaticValues.foregroundColor);
        searchBar.add(l1);
        l1.setFont(myFont(Font.PLAIN, 18));

        JComboBox comboBox = new JComboBox(bookingSearchBy);
        comboBox.setMaximumSize(new Dimension(110, 40));
        comboBox.setFont(myFont(Font.PLAIN, 16));
        comboBox.setCursor(new Cursor(Cursor.HAND_CURSOR));
        searchBar.add(comboBox);
        searchBar.add(Box.createHorizontalStrut(16));
        JTextField textField = createTextField(searchBar, "Search Borrowed Book...", "search");
        searchBar.add(Box.createHorizontalStrut(16));
        createButton(searchBar, "Search", e -> {
            DBConnection.searchBookedBooks(comboBox, textField.getText(), model);
        }, 90, 40, "");
        textField.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {

                if (e.getKeyCode() == KeyEvent.VK_ENTER) {

                    DBConnection.searchBookedBooks(comboBox, textField.getText(), model);
                }
            }

        });
        contentPanelTop.add(searchBar);

        //---------------------------------------------------------
        JPanel tablePanel = createPanel(bodyPanel, 0, 0, StaticValues.secondBackgroundColor, BorderLayout.CENTER);
        tablePanel.setLayout(new BoxLayout(tablePanel, BoxLayout.Y_AXIS));

        model = new DefaultTableModel() {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        booksTable = createTable(model, bookedBooksCol);

        JScrollPane scroll = new JScrollPane(booksTable);
        scroll.setBorder(BorderFactory.createLineBorder(StaticValues.backgroundColor));

        tablePanel.add(scroll);
        DBConnection.readBookedBooks(model);

    }

    private void bookingBook() {
        if (bodyPanel != null) {
            bodyPanel.removeAll();
            bodyPanel.revalidate();
            bodyPanel.repaint();
        }
        JPanel contentPanelTop = createPanel(bodyPanel, Integer.MAX_VALUE, 485, StaticValues.secondBackgroundColor, BorderLayout.NORTH);
        contentPanelTop.setLayout(new BoxLayout(contentPanelTop, BoxLayout.Y_AXIS));
        JPanel titlePanel = createPanel(contentPanelTop, Integer.MAX_VALUE, 80, StaticValues.backgroundColor, "");

        titlePanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 75));
        titlePanel.setLayout(new BoxLayout(titlePanel, BoxLayout.Y_AXIS));

        JLabel title = createLabel(titlePanel, "Borrow a Book ", Color.white, "addbooked");

        title.setFont(myFont(Font.BOLD, 30));
        title.setAlignmentX(JLabel.CENTER_ALIGNMENT);
        titlePanel.add(Box.createVerticalGlue());
        contentPanelTop.add(Box.createVerticalStrut(16));
        //---------------------------------------

        JPanel searchBar = new JPanel();
        searchBar.setLayout(new BoxLayout(searchBar, BoxLayout.X_AXIS));
        searchBar.setBackground(StaticValues.secondBackgroundColor);
        searchBar.setMaximumSize(new Dimension(Integer.MAX_VALUE, 60));
        JLabel l1 = new JLabel("Search By: ");
        l1.setForeground(StaticValues.foregroundColor);
        searchBar.add(l1);
        l1.setFont(myFont(Font.PLAIN, 18));

        JComboBox comboBox = new JComboBox(addBookingSearchBy);
        comboBox.setMaximumSize(new Dimension(115, 40));
        comboBox.setFont(myFont(Font.PLAIN, 16));
        comboBox.setCursor(new Cursor(Cursor.HAND_CURSOR));
        searchBar.add(comboBox);
        searchBar.add(Box.createHorizontalStrut(16));
        JTextField textField = createTextField(searchBar, "Search Book or User...", "search");
        searchBar.add(Box.createHorizontalStrut(16));
        createButton(searchBar, "Search", e -> {
            DBConnection.searchInBorrwedBooks(comboBox, textField.getText(), model, usersModel);
        }, 90, 40, "");
        textField.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {

                if (e.getKeyCode() == KeyEvent.VK_ENTER) {

                    DBConnection.searchInBorrwedBooks(comboBox, textField.getText(), model, usersModel);
                }
            }

        });
        contentPanelTop.add(searchBar);

        contentPanelTop.add(Box.createVerticalStrut(32));
        //----------------------------------------
        JPanel panel1 = new JPanel();
        panel1.setLayout(new BoxLayout(panel1, BoxLayout.X_AXIS));
        panel1.setBackground(StaticValues.secondBackgroundColor);
        panel1.setMaximumSize(new Dimension(Integer.MAX_VALUE, 45));
        contentPanelTop.add(panel1);

        JTextField userNameField = createTextField(panel1, "User Name", "username");
        panel1.add(Box.createHorizontalStrut(32));
        JTextField phoneNumberField = createTextField(panel1, "Phone Number", "phone");
        panel1.add(Box.createHorizontalStrut(32));

        JTextField emailField = createTextField(panel1, "Email", "Email");

        contentPanelTop.add(Box.createVerticalStrut(32));
        //-------------------------------
        JPanel panel2 = new JPanel();
        panel2.setLayout(new BoxLayout(panel2, BoxLayout.X_AXIS));

        panel2.setMaximumSize(new Dimension(Integer.MAX_VALUE, 45));
        contentPanelTop.add(panel2);
        panel2.setBackground(StaticValues.secondBackgroundColor);
        JTextField addressField = createTextField(panel2, "Address", "address");
        panel2.add(Box.createHorizontalStrut(32));
        JTextField bookNumberField = createTextField(panel2, "Book Number(ISBN)", "isbn");
        panel2.add(Box.createHorizontalStrut(32));
        JTextField titleField = createTextField(panel2, "Book Title", "title");

        contentPanelTop.add(Box.createVerticalStrut(32));
        //--------------------------------------

        JPanel panel3 = new JPanel();
        panel3.setLayout(new BoxLayout(panel3, BoxLayout.X_AXIS));

        panel3.setMaximumSize(new Dimension(Integer.MAX_VALUE, 45));
        contentPanelTop.add(panel3);
        panel3.setBackground(StaticValues.secondBackgroundColor);

        JTextField dateField = createTextField(panel3, "Due Date (YYYY-MM-DD)", "publishDate");
        dateField.setToolTipText("The date by which the book should be returned");
        panel3.add(Box.createHorizontalStrut(32));
        JLabel label = new JLabel("Book Status:   ");
        label.setIcon(createImageIcon("status"));
        label.setFont(myFont(Font.PLAIN, 18));
        panel3.add(label);

        JComboBox status = new JComboBox(bookingStatus);
        status.setFont(myFont(Font.PLAIN, 18));
        status.setMaximumSize(new Dimension(160, 40));
        panel3.add(status);
        contentPanelTop.add(Box.createVerticalStrut(32));
        //------------------------------------
        JPanel panel4 = new JPanel();
        panel4.setLayout(new BoxLayout(panel4, BoxLayout.X_AXIS));

        panel4.setMaximumSize(new Dimension(Integer.MAX_VALUE, 45));
        contentPanelTop.add(panel4);
        panel4.setBackground(StaticValues.secondBackgroundColor);
        JButton addBooking = createButton(panel4, "Borrowed a Book", e -> {

            if (userID != -1 && id != -1) {
                if (!status.getSelectedItem().toString().equals("Returned")) {
                    if (!dateField.getText().isEmpty() && !dateField.getText().equals("Due Date (YYYY-MM-DD)")) {
                        try {
                            Date dueDate = Date.valueOf(dateField.getText());
                            boolean isBefore = dueDate.toLocalDate().isBefore(LocalDate.now());
                            if (isBefore) {
                                JOptionPane.showMessageDialog(null, "Invalid due date. The return date must be today or in the future\n" + "Today date: " + LocalDate.now());
                            } else {
                                DBConnection.addBorrowedBook(userID, id, dueDate.toString(), status.getSelectedItem().toString());
                                model.setRowCount(0);
                                DBConnection.readBooksData(model);
                            }

                        } catch (IllegalArgumentException ex) {
                            JOptionPane.showMessageDialog(null, "Invalid date format. Please use yyyy-MM-dd.");

                        }
                    } else {
                        JOptionPane.showMessageDialog(null, "Enter Due Date");

                    }
                } else {
                    DBConnection.addBorrowedBook(userID, id, "--------", status.getSelectedItem().toString());
                    model.setRowCount(0);
                    DBConnection.readBooksData(model);
                }
            } else {
                JOptionPane.showMessageDialog(null, "Select a book and user from tables!");
            }

        },
                200, 40, "borrow");
        addBooking.setToolTipText(
                "Borrowed a Book by selecting a book and user or adding user");
        panel4.add(Box.createHorizontalStrut(32));

        JButton addUser = createButton(panel4, "Add New User", e -> {
            if (userID == -1) {
                if (!phoneNumberField.getText().trim().matches("^\\+?\\d{8,14}$")) {
                    JOptionPane.showMessageDialog(null, "Invalid phone number. Must be 8 to 14 digits", "This phone number is wrong", JOptionPane.WARNING_MESSAGE);

                } else if (!emailField.getText().trim().matches("^[\\w.-]+@[\\w.-]+\\.[A-Za-z]{2,6}$")) {
                    JOptionPane.showMessageDialog(null, "Invalid email address. Please enter a valid email like: user@example.com", "This email is wrong", JOptionPane.WARNING_MESSAGE);

                } else {
                    DBConnection.adduser(userNameField.getText(), phoneNumberField.getText(), emailField.getText(), addressField.getText());
                    usersModel.setRowCount(0);
                    DBConnection.readUsersData(usersModel);
                }
            } else {
                JOptionPane.showMessageDialog(null, "You're trying to add a new user while another user is selected.\nPlease deselect the table row before creating a new user.", "Adding user field", JOptionPane.WARNING_MESSAGE);
            }
        },
                200, 40, "adduser");
        addUser.setToolTipText(
                "Add a new user from fields information");
        panel4.add(Box.createHorizontalStrut(32));
        JButton deSelectRows = createButton(panel4, "Clear Selection", e -> {
            usersTable.clearSelection();
            userID = -1;
            booksTable.clearSelection();
            id = -1;

        },
                200, 40, "clear");
        deSelectRows.setToolTipText(
                "Remove all selected tables row");
        //-----------------------------------
        JPanel tablePanel = createPanel(bodyPanel, 0, 0, StaticValues.secondBackgroundColor, BorderLayout.CENTER);

        tablePanel.setLayout(
                new BoxLayout(tablePanel, BoxLayout.X_AXIS));

        model = new DefaultTableModel() {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        booksTable = createTable(model, col);

        JScrollPane scroll = new JScrollPane(booksTable);
        scroll.setBorder(BorderFactory.createLineBorder(StaticValues.backgroundColor));
        booksTable.getSelectionModel().addListSelectionListener((ListSelectionEvent e) -> {
            if (!e.getValueIsAdjusting()) {
                int selectedRow = booksTable.getSelectedRow();
                if (selectedRow != -1) {
                    int modelRow = booksTable.convertRowIndexToModel(selectedRow);

                    Object idObj = model.getValueAt(modelRow, 0);
                    int id;
                    if (idObj instanceof Integer) {
                        id = (Integer) idObj;
                    } else {
                        JOptionPane.showMessageDialog(null, "Something went wrong with id.");
                        return;
                    }

                    String bookTitle = model.getValueAt(modelRow, 2).toString();

                    String isbn = model.getValueAt(modelRow, 1) != null ? model.getValueAt(modelRow, 1).toString() : "";

                    titleField.setText(bookTitle);
                    bookNumberField.setText(isbn);

                    titleField.setForeground(StaticValues.foregroundColor);
                    bookNumberField.setForeground(StaticValues.foregroundColor);

                    this.id = id;
                }
            }
        });
        booksTable.getTableHeader().setReorderingAllowed(false);
        DBConnection.readBooksData(model);
        tablePanel.add(scroll);
        tablePanel.add(Box.createHorizontalStrut(32));
        usersModel = new DefaultTableModel() {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        usersTable = createTable(usersModel, usersCol);

        JScrollPane userScroll = new JScrollPane(usersTable);
        userScroll.setBorder(BorderFactory.createLineBorder(StaticValues.backgroundColor));
        usersTable.getSelectionModel().addListSelectionListener((ListSelectionEvent e) -> {
            if (!e.getValueIsAdjusting()) {
                int selectedRow = usersTable.getSelectedRow();
                if (selectedRow != -1) {
                    int modelRow = usersTable.convertRowIndexToModel(selectedRow);

                    Object idObj = usersModel.getValueAt(modelRow, 0);
                    int userID;
                    if (idObj instanceof Integer) {
                        userID = (Integer) idObj;
                    } else {
                        JOptionPane.showMessageDialog(null, "Something went wrong with id.");
                        return;
                    }

                    String userName = usersModel.getValueAt(modelRow, 1).toString();

                    String phoneNumber = usersModel.getValueAt(modelRow, 2) != null ? usersModel.getValueAt(modelRow, 2).toString() : "";
                    String email = usersModel.getValueAt(modelRow, 3).toString();
                    String address = usersModel.getValueAt(modelRow, 4).toString();
                    userNameField.setText(userName);
                    phoneNumberField.setText(phoneNumber);
                    emailField.setText(email);
                    addressField.setText(address);

                    userNameField.setForeground(StaticValues.foregroundColor);
                    emailField.setForeground(StaticValues.foregroundColor);
                    phoneNumberField.setForeground(StaticValues.foregroundColor);
                    addressField.setForeground(StaticValues.foregroundColor);

                    this.userID = userID;
                }
            }
        });
        usersTable.getTableHeader().setReorderingAllowed(false);
        DBConnection.readUsersData(usersModel);
        tablePanel.add(userScroll);

    }
    //----------------------------

    private void updateUser() {
        if (bodyPanel != null) {
            bodyPanel.removeAll();
            bodyPanel.revalidate();
            bodyPanel.repaint();
        }
        JPanel contentPanelTop = createPanel(bodyPanel, Integer.MAX_VALUE, 350, StaticValues.secondBackgroundColor, BorderLayout.NORTH);
        contentPanelTop.setLayout(new BoxLayout(contentPanelTop, BoxLayout.Y_AXIS));
        JPanel titlePanel = createPanel(contentPanelTop, Integer.MAX_VALUE, 80, StaticValues.backgroundColor, "");

        titlePanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 75));
        titlePanel.setLayout(new BoxLayout(titlePanel, BoxLayout.Y_AXIS));

        JLabel title = createLabel(titlePanel, "Update User ", Color.white, "updateuser");

        title.setFont(myFont(Font.BOLD, 30));
        title.setAlignmentX(JLabel.CENTER_ALIGNMENT);
        titlePanel.add(Box.createVerticalGlue());
        contentPanelTop.add(Box.createVerticalStrut(16));
        //---------------------------------------

        JPanel searchBar = new JPanel();
        searchBar.setLayout(new BoxLayout(searchBar, BoxLayout.X_AXIS));
        searchBar.setBackground(StaticValues.secondBackgroundColor);
        searchBar.setMaximumSize(new Dimension(Integer.MAX_VALUE, 60));
        JLabel l1 = new JLabel("Search By: ");
        l1.setForeground(StaticValues.foregroundColor);
        searchBar.add(l1);
        l1.setFont(myFont(Font.PLAIN, 18));

        JComboBox comboBox = new JComboBox(userSearchBy);
        comboBox.setMaximumSize(new Dimension(140, 40));
        comboBox.setFont(myFont(Font.PLAIN, 16));
        comboBox.setCursor(new Cursor(Cursor.HAND_CURSOR));
        searchBar.add(comboBox);
        searchBar.add(Box.createHorizontalStrut(16));
        JTextField textField = createTextField(searchBar, "Search User...", "search");
        searchBar.add(Box.createHorizontalStrut(16));
        createButton(searchBar, "Search", e -> {
            DBConnection.searchUser(comboBox, textField.getText(), usersModel);
        }, 90, 40, "");
        textField.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {

                if (e.getKeyCode() == KeyEvent.VK_ENTER) {

                    DBConnection.searchUser(comboBox, textField.getText(), usersModel);
                }
            }

        });
        contentPanelTop.add(searchBar);

        contentPanelTop.add(Box.createVerticalStrut(32));
        //----------------------------------------
        JPanel panel1 = new JPanel();
        panel1.setLayout(new BoxLayout(panel1, BoxLayout.X_AXIS));
        panel1.setBackground(StaticValues.secondBackgroundColor);
        panel1.setMaximumSize(new Dimension(Integer.MAX_VALUE, 45));
        contentPanelTop.add(panel1);

        JTextField userNameField = createTextField(panel1, "User Name", "username");
        panel1.add(Box.createHorizontalStrut(32));
        JTextField phoneNumberField = createTextField(panel1, "Phone Number", "phone");
        panel1.add(Box.createHorizontalStrut(32));

        JTextField emailField = createTextField(panel1, "Email", "Email");

        contentPanelTop.add(Box.createVerticalStrut(32));
        //-------------------------------
        JPanel panel2 = new JPanel();
        panel2.setLayout(new BoxLayout(panel2, BoxLayout.X_AXIS));

        panel2.setMaximumSize(new Dimension(Integer.MAX_VALUE, 45));
        contentPanelTop.add(panel2);
        panel2.setBackground(StaticValues.secondBackgroundColor);
        JTextField addressField = createTextField(panel2, "Address", "address");
        panel2.add(Box.createHorizontalStrut(32));

        //------------------------------------
        JButton addUser = createButton(panel2, "Update User Information ", e -> {
            if (userID != -1) {
                if (!phoneNumberField.getText().trim().matches("^\\+?\\d{8,14}$")) {
                    JOptionPane.showMessageDialog(null, "Invalid phone number. Must be 8 to 14 digits", "This phone number is wrong", JOptionPane.WARNING_MESSAGE);

                } else if (!emailField.getText().trim().matches("^[\\w.-]+@[\\w.-]+\\.[A-Za-z]{2,6}$")) {
                    JOptionPane.showMessageDialog(null, "Invalid email address. Please enter a valid email like: user@example.com", "This email is wrong", JOptionPane.WARNING_MESSAGE);

                } else {
                    DBConnection.updateUser(userNameField.getText(), phoneNumberField.getText(), emailField.getText(), addressField.getText(), userID);
                    usersModel.setRowCount(0);
                    DBConnection.readUsersData(usersModel);
                }
            } else {
                JOptionPane.showMessageDialog(
                        null,
                        "You must select a user from the table to get their ID before updating.",
                        "No User Selected",
                        JOptionPane.WARNING_MESSAGE
                );
            }

        },
                306, 40, "infoupdate");
        addUser.setToolTipText(
                "Update user information by from fields information");

        //-----------------------------------
        JPanel tablePanel = createPanel(bodyPanel, 0, 0, StaticValues.secondBackgroundColor, BorderLayout.CENTER);
        tablePanel.setLayout(new BoxLayout(tablePanel, BoxLayout.Y_AXIS));
        usersModel = new DefaultTableModel() {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        usersTable = createTable(usersModel, usersCol);

        JScrollPane userScroll = new JScrollPane(usersTable);
        userScroll.setBorder(BorderFactory.createLineBorder(StaticValues.backgroundColor));
        usersTable.getSelectionModel().addListSelectionListener((ListSelectionEvent e) -> {
            if (!e.getValueIsAdjusting()) {
                int selectedRow = usersTable.getSelectedRow();
                if (selectedRow != -1) {
                    int modelRow = usersTable.convertRowIndexToModel(selectedRow);

                    Object idObj = usersModel.getValueAt(modelRow, 0);
                    int userID;
                    if (idObj instanceof Integer) {
                        userID = (Integer) idObj;
                    } else {
                        JOptionPane.showMessageDialog(null, "Something went wrong with id.");
                        return;
                    }

                    String userName = usersModel.getValueAt(modelRow, 1).toString();

                    String phoneNumber = usersModel.getValueAt(modelRow, 2) != null ? usersModel.getValueAt(modelRow, 2).toString() : "";
                    String email = usersModel.getValueAt(modelRow, 3).toString();
                    String address = usersModel.getValueAt(modelRow, 4).toString();
                    userNameField.setText(userName);
                    phoneNumberField.setText(phoneNumber);
                    emailField.setText(email);
                    addressField.setText(address);

                    userNameField.setForeground(StaticValues.foregroundColor);
                    emailField.setForeground(StaticValues.foregroundColor);
                    phoneNumberField.setForeground(StaticValues.foregroundColor);
                    addressField.setForeground(StaticValues.foregroundColor);

                    this.userID = userID;
                }
            }
        });
        usersTable.getTableHeader().setReorderingAllowed(false);
        DBConnection.readUsersData(usersModel);
        tablePanel.add(userScroll);

    }

    private void deleteUser() {
        if (bodyPanel != null) {
            bodyPanel.removeAll();
            bodyPanel.revalidate();
            bodyPanel.repaint();
        }
        JPanel contentPanelTop = createPanel(bodyPanel, Integer.MAX_VALUE, 350, StaticValues.secondBackgroundColor, BorderLayout.NORTH);
        contentPanelTop.setLayout(new BoxLayout(contentPanelTop, BoxLayout.Y_AXIS));
        JPanel titlePanel = createPanel(contentPanelTop, Integer.MAX_VALUE, 80, StaticValues.backgroundColor, "");

        titlePanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 75));
        titlePanel.setLayout(new BoxLayout(titlePanel, BoxLayout.Y_AXIS));

        JLabel title = createLabel(titlePanel, "Delete User ", Color.white, "deleteuser");

        title.setFont(myFont(Font.BOLD, 30));
        title.setAlignmentX(JLabel.CENTER_ALIGNMENT);
        titlePanel.add(Box.createVerticalGlue());
        contentPanelTop.add(Box.createVerticalStrut(16));
        //---------------------------------------

        JPanel searchBar = new JPanel();
        searchBar.setLayout(new BoxLayout(searchBar, BoxLayout.X_AXIS));
        searchBar.setBackground(StaticValues.secondBackgroundColor);
        searchBar.setMaximumSize(new Dimension(Integer.MAX_VALUE, 60));
        JLabel l1 = new JLabel("Search By: ");
        l1.setForeground(StaticValues.foregroundColor);
        searchBar.add(l1);
        l1.setFont(myFont(Font.PLAIN, 18));

        JComboBox comboBox = new JComboBox(userSearchBy);
        comboBox.setMaximumSize(new Dimension(140, 40));
        comboBox.setFont(myFont(Font.PLAIN, 16));
        comboBox.setCursor(new Cursor(Cursor.HAND_CURSOR));
        searchBar.add(comboBox);
        searchBar.add(Box.createHorizontalStrut(16));
        JTextField textField = createTextField(searchBar, "Search User...", "search");
        searchBar.add(Box.createHorizontalStrut(16));
        createButton(searchBar, "Search", e -> {
            DBConnection.searchUser(comboBox, textField.getText(), usersModel);
        }, 90, 40, "");
        textField.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {

                if (e.getKeyCode() == KeyEvent.VK_ENTER) {

                    DBConnection.searchUser(comboBox, textField.getText(), usersModel);
                }
            }

        });
        contentPanelTop.add(searchBar);

        contentPanelTop.add(Box.createVerticalStrut(32));
        //----------------------------------------
        JPanel panel1 = new JPanel();
        panel1.setLayout(new BoxLayout(panel1, BoxLayout.X_AXIS));
        panel1.setBackground(StaticValues.secondBackgroundColor);
        panel1.setMaximumSize(new Dimension(Integer.MAX_VALUE, 45));
        contentPanelTop.add(panel1);

        JTextField userNameField = createTextField(panel1, "User Name", "username");
        userNameField.setEnabled(false);
        panel1.add(Box.createHorizontalStrut(32));
        JTextField phoneNumberField = createTextField(panel1, "Phone Number", "phone");
        phoneNumberField.setEnabled(false);
        panel1.add(Box.createHorizontalStrut(32));

        JTextField emailField = createTextField(panel1, "Email", "Email");
        emailField.setEnabled(false);
        contentPanelTop.add(Box.createVerticalStrut(32));
        //-------------------------------
        JPanel panel2 = new JPanel();
        panel2.setLayout(new BoxLayout(panel2, BoxLayout.X_AXIS));

        panel2.setMaximumSize(new Dimension(Integer.MAX_VALUE, 45));
        contentPanelTop.add(panel2);
        panel2.setBackground(StaticValues.secondBackgroundColor);
        JTextField addressField = createTextField(panel2, "Address", "address");
        addressField.setEnabled(false);
        panel2.add(Box.createHorizontalStrut(32));

        //------------------------------------
        JButton delete = createButton(panel2, "Delete User ", e -> {
            if (userID != -1) {

                DBConnection.deleteUser(userID);
                usersModel.setRowCount(0);
                DBConnection.readUsersData(usersModel);

            } else {
                JOptionPane.showMessageDialog(
                        null,
                        "You must select a user from the table to delete.",
                        "No User Selected",
                        JOptionPane.WARNING_MESSAGE
                );
            }

        },
                280, 40, "sqldelete");
        delete.setToolTipText("This will remove the user and all their booked records");

        //-----------------------------------
        JPanel tablePanel = createPanel(bodyPanel, 0, 0, StaticValues.secondBackgroundColor, BorderLayout.CENTER);
        tablePanel.setLayout(new BoxLayout(tablePanel, BoxLayout.Y_AXIS));
        usersModel = new DefaultTableModel() {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        usersTable = createTable(usersModel, usersCol);

        JScrollPane userScroll = new JScrollPane(usersTable);
        userScroll.setBorder(BorderFactory.createLineBorder(StaticValues.backgroundColor));
        usersTable.getSelectionModel().addListSelectionListener((ListSelectionEvent e) -> {
            if (!e.getValueIsAdjusting()) {
                int selectedRow = usersTable.getSelectedRow();
                if (selectedRow != -1) {
                    int modelRow = usersTable.convertRowIndexToModel(selectedRow);

                    Object idObj = usersModel.getValueAt(modelRow, 0);
                    int userID;
                    if (idObj instanceof Integer) {
                        userID = (Integer) idObj;
                    } else {
                        JOptionPane.showMessageDialog(null, "Something went wrong with id.");
                        return;
                    }

                    String userName = usersModel.getValueAt(modelRow, 1).toString();

                    String phoneNumber = usersModel.getValueAt(modelRow, 2) != null ? usersModel.getValueAt(modelRow, 2).toString() : "";
                    String email = usersModel.getValueAt(modelRow, 3).toString();
                    String address = usersModel.getValueAt(modelRow, 4).toString();
                    userNameField.setText(userName);
                    phoneNumberField.setText(phoneNumber);
                    emailField.setText(email);
                    addressField.setText(address);

                    userNameField.setForeground(StaticValues.foregroundColor);
                    emailField.setForeground(StaticValues.foregroundColor);
                    phoneNumberField.setForeground(StaticValues.foregroundColor);
                    addressField.setForeground(StaticValues.foregroundColor);

                    this.userID = userID;
                }
            }
        });
        usersTable.getTableHeader().setReorderingAllowed(false);
        DBConnection.readUsersData(usersModel);
        tablePanel.add(userScroll);
    }

    public void initUi() {
        StaticValues.changeTheme(false);
        setIconImage(createImageIcon("logoicon").getImage());
        bodyPanel = createPanel(this, Integer.MAX_VALUE, Integer.MAX_VALUE, StaticValues.secondBackgroundColor, BorderLayout.CENTER);
        bodyPanel.setLayout(new BorderLayout());
        bodyPanel.setBorder(BorderFactory.createEmptyBorder(0, 20, 10, 20));
        homePage();
        sideBar();

    }

    public BaseFrame() {
        //
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setTitle("Library Managment System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1250, 800);
        setLocationRelativeTo(null);
        initUi();
        setVisible(true);
    }
}
