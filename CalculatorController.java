import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class CalculatorController implements ActionListener {
    private final CalculatorEngine engine;
    private final CalculatorUI ui;

    public CalculatorController(CalculatorEngine engine, CalculatorUI ui) {
        this.engine = engine;
        this.ui = ui;
        this.ui.addButtonListener(this);
        setupKeyboardSupport();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        handleCommand(e.getActionCommand());
    }

    private void handleCommand(String cmd) {
        String current = ui.getDisplayText();
        String updated;

        if (cmd.length() == 1 && Character.isDigit(cmd.charAt(0))) {
            updated = engine.inputDigit(current, cmd);
        } else if (cmd.equals(".")) {
            updated = engine.inputDecimal(current);
        } else if (cmd.equals("C")) {
            updated = engine.clear();
        } else if (cmd.equals("DEL")) {
            updated = engine.delete(current);
        } else if (cmd.equals("=")) {
            updated = engine.calculate(current);
        } else {
            updated = engine.setOperator(current, cmd);
        }

        ui.setDisplayText(updated);
    }

    private void setupKeyboardSupport() {
        ui.setFocusable(true);
        ui.addKeyListener(new KeyAdapter() {
            @Override
            public void keyTyped(KeyEvent e) {
                char ch = e.getKeyChar();
                if (Character.isDigit(ch) || ch == '.' || "+-*/".indexOf(ch) >= 0) {
                    handleCommand(String.valueOf(ch));
                } else if (ch == '\n' || ch == '=') {
                    handleCommand("=");
                } else if (ch == '\b') {
                    handleCommand("DEL");
                } else if (ch == 27) { // زر ESC
                    handleCommand("C");
                }
            }
        });
    }
}
