import javax.swing.JOptionPane;

public class Q9 {
    public static void main(String[] args) {
        String text = JOptionPane.showInputDialog("Enter text");

        int count = text.length();

        JOptionPane.showMessageDialog(null, "Characters: " + count);
    }
}