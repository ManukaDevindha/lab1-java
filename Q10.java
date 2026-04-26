import javax.swing.JOptionPane;

public class Q10 {
    public static void main(String[] args) {
        String word = JOptionPane.showInputDialog("Enter word");

        int middle = word.length() / 2;

        JOptionPane.showMessageDialog(null, "Middle: " + word.charAt(middle));
    }
}