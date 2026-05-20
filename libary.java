
import java.awt.EventQueue;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.HashSet;
class EmptyFieldException extends Exception {
public EmptyFieldException(String message) { super(message); }
}
class InvalidRollNumberException extends Exception {
public InvalidRollNumberException(String message) { super(message); }
}
class InvalidDateException extends Exception {
public InvalidDateException(String message) { super(message); }
}
class NullSelectionException extends Exception {
public NullSelectionException(String message) { super(message); }
}
class DuplicateIssueException extends Exception {
public DuplicateIssueException(String message) { super(message); }
}
public class libary extends JFrame implements ActionListener{
private JTextField txtName, txtRoll, txtIssueDate, txtReturnDate;
private JTextArea txtRemarks;
private JComboBox<String> comboCategory;
private JRadioButton rbNew, rbOld;
private ButtonGroup bgType;
private JButton btnIssue, btnReset, btnExit;
private HashSet<String> issuedRollNumbers = new HashSet<>();
public libary() {
setTitle("Library Book Issue System");
setSize(450, 600);
setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
setLocationRelativeTo(null);
setLayout(new BorderLayout(10, 10));
JPanel pnlHeader = new JPanel();
pnlHeader.setBackground(new Color(41, 128, 185));
JLabel lblHeader = new JLabel("Book Issue Portal");
lblHeader.setForeground(Color.WHITE);
lblHeader.setFont(new Font("Arial", Font.BOLD, 18));
pnlHeader.add(lblHeader);
add(pnlHeader, BorderLayout.NORTH);
JPanel pnlForm = new JPanel(new GridLayout(8, 2, 10, 15));
pnlForm.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
pnlForm.add(new JLabel("Student Name:"));
txtName = new JTextField();
pnlForm.add(txtName);
pnlForm.add(new JLabel("Roll Number (Numeric):"));
txtRoll = new JTextField();
pnlForm.add(txtRoll);
pnlForm.add(new JLabel("Book Category:"));
String[] categories = {"-- Select Category --", "Programming", "AI", "Databases", "Networking"};
comboCategory = new JComboBox<>(categories);
pnlForm.add(comboCategory);
pnlForm.add(new JLabel("Book Type:"));
JPanel pnlRadio = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
rbNew = new JRadioButton("New Edition");
rbOld = new JRadioButton("Old Edition");
bgType = new ButtonGroup();
bgType.add(rbNew);
bgType.add(rbOld);
pnlRadio.add(rbNew);
pnlRadio.add(rbOld);
pnlForm.add(pnlRadio);
pnlForm.add(new JLabel("Issue Date (YYYY-MM-DD):"));
txtIssueDate = new JTextField();
pnlForm.add(txtIssueDate);
pnlForm.add(new JLabel("Return Date (YYYY-MM-DD):"));
txtReturnDate = new JTextField();
pnlForm.add(txtReturnDate);
pnlForm.add(new JLabel("Remarks (Optional):"));
txtRemarks = new JTextArea(3, 20);
JScrollPane scrollRemarks = new JScrollPane(txtRemarks);
pnlForm.add(scrollRemarks);
add(pnlForm, BorderLayout.CENTER);
JPanel pnlButtons = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
btnIssue = new JButton("Issue Book");
btnReset = new JButton("Reset");
btnExit = new JButton("Exit");
btnIssue.addActionListener(this);
btnReset.addActionListener(this);
btnExit.addActionListener(this);
pnlButtons.add(btnIssue);
pnlButtons.add(btnReset);
pnlButtons.add(btnExit);
add(pnlButtons, BorderLayout.SOUTH);
}
@Override
public void actionPerformed(ActionEvent e) {
if (e.getSource() == btnIssue) {
processForm();
} else if (e.getSource() == btnReset) {
resetFields();
} else if (e.getSource() == btnExit) {
System.exit(0);
}
}
private void processForm() {
try {
if (txtName.getText().trim().isEmpty() || txtRoll.getText().trim().isEmpty() || 
txtIssueDate.getText().trim().isEmpty() || txtReturnDate.getText().trim().isEmpty()) {
throw new EmptyFieldException("All required fields must be filled out!");
}
int rollNum;
try {
rollNum = Integer.parseInt(txtRoll.getText().trim());
} catch (NumberFormatException nfe) {
throw new NumberFormatException("Roll Number must contain numeric values only!");
}
if (rollNum <= 0) {
throw new InvalidRollNumberException("Roll Number must be a positive integer!");
}
if (comboCategory.getSelectedIndex() == 0) {
throw new NullSelectionException("Please select a valid Book Category!");
}
if (!rbNew.isSelected() && !rbOld.isSelected()) {
throw new NullSelectionException("Please select a Book Type (New or Old Edition)!");
}
LocalDate issueDate;
LocalDate returnDate;
try {
issueDate = LocalDate.parse(txtIssueDate.getText().trim());
returnDate = LocalDate.parse(txtReturnDate.getText().trim());
} catch (DateTimeParseException dtpe) {
throw new InvalidDateException("Dates must be in YYYY-MM-DD format!");
}
if (returnDate.isBefore(issueDate)) {
throw new InvalidDateException("Return Date cannot be earlier than the Issue Date!");
}
String rollString = String.valueOf(rollNum);
if (issuedRollNumbers.contains(rollString)) {
throw new DuplicateIssueException("This student already has an active book assignment!");
}
issuedRollNumbers.add(rollString);
String successMsg = String.format("Book successfully issued to %s (Roll: %d)!", txtName.getText(), rollNum);
JOptionPane.showMessageDialog(this, successMsg, "Success", JOptionPane.INFORMATION_MESSAGE);
resetFields();
} catch (EmptyFieldException | InvalidRollNumberException | InvalidDateException | 
NullSelectionException | DuplicateIssueException ex) {
JOptionPane.showMessageDialog(this, ex.getMessage(), "Validation Error", JOptionPane.WARNING_MESSAGE);
} catch (NumberFormatException ex) {
JOptionPane.showMessageDialog(this, ex.getMessage(), "Data Format Error", JOptionPane.ERROR_MESSAGE);
} finally {
JOptionPane.showMessageDialog(this, "Operation Completed.", "System Status", JOptionPane.INFORMATION_MESSAGE);
}
}
private void resetFields() {
txtName.setText("");
txtRoll.setText("");
comboCategory.setSelectedIndex(0);
bgType.clearSelection();
txtIssueDate.setText("");
txtReturnDate.setText("");
txtRemarks.setText("");
}
public static void main(String[] args) {
SwingUtilities.invokeLater(() -> {
new libary().setVisible(true);
});
}
}