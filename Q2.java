import javax.swing.JOptionPane;

public class Q2 {
    public static void main(String[] args) {
        String num1 = JOptionPane.showInputDialog("Enter first number");
        String num2 = JOptionPane.showInputDialog("Enter second number");

        double a = Double.parseDouble(num1);
        double b = Double.parseDouble(num2);

        double result = a / b;

        JOptionPane.showMessageDialog(null, "Result: " + result);
    }
}