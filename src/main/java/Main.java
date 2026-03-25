import javax.swing.JOptionPane;

public class Main {

    public static void main(String[] args) {
        int A, B;
        A = Integer.parseInt(JOptionPane.showInputDialog("Insira um número: "));
        B = Integer.parseInt(JOptionPane.showInputDialog("Insira um número: "));
        if (A > B) {
            JOptionPane.showMessageDialog(null, A + " é maior");
        } else {
            if (A == B) {
                JOptionPane.showMessageDialog(null, "Os numeros são iguais");
            } else {
            JOptionPane.showMessageDialog(null, B + " é maior");
            }
        }
    }
}
