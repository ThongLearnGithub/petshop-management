package view.frame;

import controller.user.AuthController;
import model.user.Staff;
import util.ui.PasswordFieldUtil;

import javax.swing.*;
import java.awt.*;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.math.BigDecimal;

public class SignupFrame extends JFrame {
    private final AuthController authController = new AuthController();

    // ==== Modern Color Palette ====
    private final Color PRIMARY_COLOR = new Color(52, 152, 219);
    private final Color PRIMARY_DARK = new Color(41, 128, 185);
    private final Color SUCCESS_COLOR = new Color(39, 174, 96);
    private final Color BACKGROUND_START = new Color(236, 240, 241);
    private final Color BACKGROUND_END = new Color(189, 195, 199);
    private final Color CARD_BACKGROUND = Color.WHITE;
    private final Color TEXT_PRIMARY = new Color(44, 62, 80);
    private final Color TEXT_SECONDARY = new Color(127, 140, 141);
    private final Color BORDER_COLOR = new Color(200, 200, 200);

    public SignupFrame() {
        setupFrame();
        setupComponents();
        setVisible(true);
    }

    private void setupFrame() {
        setTitle("Pet Shop Management - Sign Up");
        setSize(600, 900);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
        setContentPane(createGradientPanel());
        setLayout(new BorderLayout());
    }

    private JPanel createGradientPanel() {
        return new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
                GradientPaint gradient = new GradientPaint(0, 0, BACKGROUND_START, 0, getHeight(), BACKGROUND_END);
                g2d.setPaint(gradient);
                g2d.fillRect(0, 0, getWidth(), getHeight());
            }
        };
    }

    private void setupComponents() {
        JPanel container = new JPanel(new BorderLayout());
        container.setOpaque(false);
        container.setBorder(BorderFactory.createEmptyBorder(40, 40, 40, 40));

        container.add(createHeaderPanel(), BorderLayout.NORTH);
        container.add(createSignupCard(), BorderLayout.CENTER);
        container.add(createFooterPanel(), BorderLayout.SOUTH);

        JScrollPane scrollPane = new JScrollPane(container);
        scrollPane.setBorder(null);
        scrollPane.setOpaque(false);
        scrollPane.getViewport().setOpaque(false);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_NEVER);
        add(scrollPane, BorderLayout.CENTER);
    }

    private JPanel createHeaderPanel() {
        JPanel header = new JPanel();
        header.setOpaque(false);
        header.setLayout(new BoxLayout(header, BoxLayout.Y_AXIS));

        JLabel logo = new JLabel("🐾");
        logo.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 48));
        logo.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel title = new JLabel("Create Your Account");
        title.setFont(new Font("Segoe UI", Font.BOLD, 28));
        title.setForeground(TEXT_PRIMARY);
        title.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel subtitle = new JLabel("Join Pet Shop Management System");
        subtitle.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        subtitle.setForeground(TEXT_SECONDARY);
        subtitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        header.add(logo);
        header.add(Box.createVerticalStrut(10));
        header.add(title);
        header.add(Box.createVerticalStrut(5));
        header.add(subtitle);

        return header;
    }

    private JPanel createSignupCard() {
        JPanel card = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setColor(new Color(0, 0, 0, 15));
                g2d.fillRoundRect(0, 0, getWidth(), getHeight(), 20, 20);
            }
        };
        card.setOpaque(false);
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBorder(BorderFactory.createEmptyBorder(30, 40, 30, 40));
        card.setBackground(CARD_BACKGROUND);

        JLabel formTitle = new JLabel("Sign Up");
        formTitle.setFont(new Font("Segoe UI", Font.BOLD, 22));
        formTitle.setForeground(TEXT_PRIMARY);
        formTitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        JPanel namePanel = createFieldPanel("👤", "Full Name");
        JTextField nameField = (JTextField) namePanel.getComponent(1);

        JPanel emailPanel = createFieldPanel("✉️", "Email");
        JTextField emailField = (JTextField) emailPanel.getComponent(1);

        JPanel phonePanel = createFieldPanel("📱", "Phone Number");
        JTextField phoneField = (JTextField) phonePanel.getComponent(1);

        JPanel usernamePanel = createFieldPanel("🆔", "Username");
        JTextField usernameField = (JTextField) usernamePanel.getComponent(1);

        JPanel passwordOuter = createPasswordFieldPanel("🔒", "Password");
        JPasswordField passwordField = getPasswordFieldFromPanel(passwordOuter);

        JPanel confirmOuter = createPasswordFieldPanel("🔐", "Confirm Password");
        JPasswordField confirmPasswordField = getPasswordFieldFromPanel(confirmOuter);

        JButton createButton = createModernButton("CREATE ACCOUNT", SUCCESS_COLOR, Color.WHITE);
        createButton.addActionListener(e -> handleSignup(nameField, emailField, phoneField,
                usernameField, passwordField, confirmPasswordField));

        JButton backButton = createModernButton("← Back to Sign In", PRIMARY_COLOR, Color.WHITE);
        backButton.addActionListener(e -> {
            new LoginFrame();
            dispose();
        });

        card.add(formTitle);
        card.add(Box.createVerticalStrut(25));
        card.add(namePanel);
        card.add(Box.createVerticalStrut(12));
        card.add(emailPanel);
        card.add(Box.createVerticalStrut(12));
        card.add(phonePanel);
        card.add(Box.createVerticalStrut(12));
        card.add(usernamePanel);
        card.add(Box.createVerticalStrut(12));
        card.add(passwordOuter);
        card.add(Box.createVerticalStrut(12));
        card.add(confirmOuter);
        card.add(Box.createVerticalStrut(20));
        card.add(createButton);
        card.add(Box.createVerticalStrut(10));
        card.add(backButton);

        return card;
    }

    private JPanel createFieldPanel(String icon, String placeholder) {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setOpaque(false);
        panel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 50));

        JLabel iconLabel = new JLabel(icon, SwingConstants.CENTER);
        iconLabel.setPreferredSize(new Dimension(50, 50));
        JTextField field = createModernTextField(placeholder);

        panel.add(iconLabel, BorderLayout.WEST);
        panel.add(field, BorderLayout.CENTER);
        return panel;
    }

    private JPanel createPasswordFieldPanel(String icon, String placeholder) {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setOpaque(false);
        panel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 50));

        JLabel iconLabel = new JLabel(icon, SwingConstants.CENTER);
        iconLabel.setPreferredSize(new Dimension(50, 50));

        JPasswordField passwordField = new JPasswordField();
        JPanel passwordPanel = PasswordFieldUtil.createPasswordFieldWithToggle(passwordField, placeholder);
        styleModernField(passwordPanel);

        panel.add(iconLabel, BorderLayout.WEST);
        panel.add(passwordPanel, BorderLayout.CENTER);
        return panel;
    }

    private JPasswordField getPasswordFieldFromPanel(JPanel passwordOuterPanel) {
        JPanel passwordPanel = (JPanel) passwordOuterPanel.getComponent(1);
        for (Component comp : passwordPanel.getComponents()) {
            if (comp instanceof JPasswordField) return (JPasswordField) comp;
        }
        return null;
    }

    private JTextField createModernTextField(String placeholder) {
        JTextField field = new JTextField(placeholder);
        styleModernField(field);
        field.setForeground(TEXT_SECONDARY);

        field.addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) {
                if (field.getText().equals(placeholder)) {
                    field.setText("");
                    field.setForeground(TEXT_PRIMARY);
                }
                highlightField(field, true);
            }

            @Override
            public void focusLost(FocusEvent e) {
                if (field.getText().isEmpty()) {
                    field.setText(placeholder);
                    field.setForeground(TEXT_SECONDARY);
                }
                highlightField(field, false);
            }
        });

        return field;
    }

    private void styleModernField(JComponent field) {
        field.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        field.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDER_COLOR, 1),
                BorderFactory.createEmptyBorder(12, 15, 12, 15)
        ));
    }

    private void highlightField(JComponent field, boolean focus) {
        field.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(focus ? PRIMARY_COLOR : BORDER_COLOR, focus ? 2 : 1),
                BorderFactory.createEmptyBorder(12, 15, 12, 15)
        ));
    }

    private JButton createModernButton(String text, Color bgColor, Color textColor) {
        JButton button = new JButton(text);
        button.setFont(new Font("Segoe UI", Font.BOLD, 14));
        button.setForeground(textColor);
        button.setBackground(bgColor);
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setAlignmentX(Component.CENTER_ALIGNMENT);
        button.setMaximumSize(new Dimension(Integer.MAX_VALUE, 45));

        button.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                button.setBackground(bgColor.darker());
            }

            @Override
            public void mouseExited(MouseEvent e) {
                button.setBackground(bgColor);
            }
        });
        return button;
    }

    private JPanel createFooterPanel() {
        JPanel footer = new JPanel();
        footer.setOpaque(false);
        JLabel label = new JLabel("© 2024 Pet Shop Management");
        label.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        label.setForeground(TEXT_SECONDARY);
        footer.add(label);
        return footer;
    }

    private void handleSignup(JTextField nameField, JTextField emailField, JTextField phoneField,
                              JTextField usernameField, JPasswordField passwordField, JPasswordField confirmPasswordField) {
        try {
            String name = nameField.getText().trim();
            String email = emailField.getText().trim();
            String phone = phoneField.getText().trim();
            String username = usernameField.getText().trim();
            String password = new String(passwordField.getPassword()).trim();
            String confirmPassword = new String(confirmPasswordField.getPassword()).trim();

            if (name.equals("Full Name") || name.isEmpty()) {
                showErrorMessage("Please enter your full name"); return;
            }
            if (email.equals("Email") || email.isEmpty()) {
                showErrorMessage("Please enter your email"); return;
            }
            if (phone.equals("Phone Number") || phone.isEmpty()) {
                showErrorMessage("Please enter your phone number"); return;
            }
            if (username.equals("Username") || username.isEmpty()) {
                showErrorMessage("Please enter a username"); return;
            }
            if (password.isEmpty()) {
                showErrorMessage("Please enter a password"); return;
            }
            if (!password.equals(confirmPassword)) {
                showErrorMessage("Passwords do not match!"); return;
            }
            if (password.length() < 6) {
                showErrorMessage("Password must be at least 6 characters"); return;
            }

            Staff staff = new Staff(name, email, phone, username, new BigDecimal(0));
            boolean success = authController.signup(staff, password);
            if (success) {
                showSuccessMessage("Account created successfully!");
                dispose();
                new LoginFrame();
            } else {
                showErrorMessage("Signup failed. Email or username may already exist.");
            }
        } catch (Exception ex) {
            showErrorMessage("Error: " + ex.getMessage());
        }
    }

    private void showErrorMessage(String message) {
        JOptionPane.showMessageDialog(this, message, "Signup Error", JOptionPane.ERROR_MESSAGE);
    }

    private void showSuccessMessage(String message) {
        JOptionPane.showMessageDialog(this, message, "Success", JOptionPane.INFORMATION_MESSAGE);
    }
}
