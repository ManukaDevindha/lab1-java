import javax.swing.JFrame;
import javax.swing.JOptionPane;

public class Q6 {
    public static void main(String[] args) {
        String w = JOptionPane.showInputDialog("Enter Width");
        String h = JOptionPane.showInputDialog("Enter Height");

        JFrame f = new JFrame("Width: " + w + " Height: " + h);
        f.setSize(Integer.parseInt(w), Integer.parseInt(h));
        f.setVisible(true);
    }
}