import javax.swing.JFrame;
import java.time.LocalTime;

public class Q7 {
    public static void main(String[] args) {
        LocalTime t = LocalTime.now();

        JFrame f = new JFrame(t.toString());
        f.setSize(300, 200);
        f.setVisible(true);
    }
}