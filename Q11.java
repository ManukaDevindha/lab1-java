import javax.swing.JOptionPane;

public class Q11 {
    public static void main(String[] args) {
        String fname = JOptionPane.showInputDialog("First Name");
        String mname = JOptionPane.showInputDialog("Middle Name");
        String lname = JOptionPane.showInputDialog("Last Name");

        String output = lname + ", " + fname + " " + mname.charAt(0);

        JOptionPane.showMessageDialog(null, output);
    }
}