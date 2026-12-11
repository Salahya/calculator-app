import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        // تشغيل الواجهة الرسومية في خيط المعالجة الخاص بها لضمان الاستقرار
        SwingUtilities.invokeLater(() -> {
            CalculatorEngine engine = new CalculatorEngine();
            CalculatorUI ui = new CalculatorUI();
            new CalculatorController(engine, ui);
            ui.setVisible(true);
        });
    }
}
