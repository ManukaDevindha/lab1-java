import javax.swing.JOptionPane;

public class Q3 {
    public static void main(String[] args) {
        String fname = JOptionPane.showInputDialog("First Name");
        String mname = JOptionPane.showInputDialog("Middle Name");
        String lname = JOptionPane.showInputDialog("Last Name");

        String output = fname + " " + mname + " " + lname;

        JOptionPane.showMessageDialog(null, output);
    }
}