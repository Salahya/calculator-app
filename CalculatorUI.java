import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;

public class CalculatorUI extends JFrame {
    private final JTextField display;
    private final List<JButton> buttons;

    public CalculatorUI() {
        setTitle("Calculator");
        setSize(340, 480);
        setMinimumSize(new Dimension(300, 420));
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel rootPanel = new JPanel(new BorderLayout(10, 10));
        rootPanel.setBorder(new EmptyBorder(15, 15, 15, 15));
        rootPanel.setBackground(new Color(30, 30, 34));

        // شاشة العرض
        display = new JTextField("0");
        display.setFont(new Font("Segoe UI", Font.BOLD, 34));
        display.setHorizontalAlignment(JTextField.RIGHT);
        display.setEditable(false);
        display.setBackground(new Color(42, 42, 48));
        display.setForeground(Color.WHITE);
        display.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(60, 60, 68), 1),
                new EmptyBorder(12, 14, 12, 14)
        ));
        rootPanel.add(display, BorderLayout.NORTH);

        // لوحة الأزرار (5 صفوف × 4 أعمدة = 20 زر مكتملة)
        JPanel buttonPanel = new JPanel(new GridLayout(5, 4, 8, 8));
        buttonPanel.setOpaque(false);

        String[] buttonLabels = {
            "C", "DEL", "", "/",
            "7", "8", "9", "*",
            "4", "5", "6", "-",
            "1", "2", "3", "+",
            "0", ".", "", "="
        };

        buttons = new ArrayList<>();
        for (String label : buttonLabels) {
            if (label.isEmpty()) {
                JLabel spacer = new JLabel();
                buttonPanel.add(spacer);
                continue;
            }
            JButton btn = createStyledButton(label);
            buttons.add(btn);
            buttonPanel.add(btn);
        }

        rootPanel.add(buttonPanel, BorderLayout.CENTER);
        setContentPane(rootPanel);
    }

    private JButton createStyledButton(String text) {
        JButton btn = new JButton(text);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 20));
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));

        if (text.equals("=")) {
            btn.setBackground(new Color(0, 122, 204));
            btn.setForeground(Color.WHITE);
        } else if (text.equals("C") || text.equals("DEL")) {
            btn.setBackground(new Color(180, 60, 60));
            btn.setForeground(Color.WHITE);
        } else if ("+-*/".contains(text)) {
            btn.setBackground(new Color(65, 65, 74));
            btn.setForeground(new Color(100, 185, 255));
        } else {
            btn.setBackground(new Color(50, 50, 58));
            btn.setForeground(Color.WHITE);
        }
        return btn;
    }

    public String getDisplayText() {
        return display.getText();
    }

    public void setDisplayText(String text) {
        display.setText(text);
    }

    public void addButtonListener(ActionListener listener) {
        for (JButton btn : buttons) {
            btn.addActionListener(listener);
        }
    }
}
