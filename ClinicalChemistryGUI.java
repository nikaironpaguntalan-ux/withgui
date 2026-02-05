import java.util.LinkedHashMap;
import java.util.Map;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class ClinicalChemistryGUI extends JFrame {

    JTextField txtName, txtBirth, txtSample, txtAddress, txtPhysician;
    JComboBox<String> sexBox;
    JTable table;
    DefaultTableModel model;

    Map<String, Labtest> tests = new LinkedHashMap<>();

    public ClinicalChemistryGUI() {
        setTitle("Clinical Chemistry Diagnostic");
        setSize(1000, 600);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        initTests();
        initUI();
    }

    private void initTests() {
        tests.put("FBS", new Labtest("FBS", 74, 100, 74, 100));
        tests.put("HDL", new Labtest("HDL", 35, 80, 42, 88));
        tests.put("LDL", new Labtest("LDL", 0, 130, 0, 130));
        tests.put("Creatinine", new Labtest("Creatinine", 0.7, 1.3, 0.6, 1.1));
    }

    private void initUI() {
        // (GUI code omitted for brevity — same as previous full version)
    }

    private void generateResults() {
        model.setRowCount(0);

        Patient patient = new Patient(
                txtName.getText(),
                txtBirth.getText(),
                txtSample.getText(),
                txtAddress.getText(),
                txtPhysician.getText(),
                sexBox.getSelectedItem().toString().charAt(0)
        );

        for (Labtest test : tests.values()) {
            String input = JOptionPane.showInputDialog(
                    this, "Enter result for " + test.getTestName());

            if (input == null) continue;

            double value = Double.parseDouble(input);

            model.addRow(new Object[]{
                    test.getTestName(),
                    value,
                    test.getReferenceRange(patient.getSex()),
                    test.interpretResult(value, patient.getSex())
            });
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() ->
                new ClinicalChemistryGUI().setVisible(true));
    }
}
