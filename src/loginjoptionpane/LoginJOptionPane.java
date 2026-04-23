

import javax.swing.JOptionPane;

public class LoginJOptionPane {

    public static void main(String[] args) {

        String loginCorreto = "admin";

        String senhaCorreta = "1313";
        String login = JOptionPane.showInputDialog("Digite o login:");

        String senha = JOptionPane.showInputDialog("Digite a senha:");
        if (login == null || senha == null || login.trim().isEmpty() || senha.trim().isEmpty()) {

            JOptionPane.showMessageDialog(null, "Preencha todos os campos!");
            return;

        }
        login = login.trim();
        senha = senha.trim();
        if (login.equals(loginCorreto) && senha.equals(senhaCorreta)) {
            JOptionPane.showMessageDialog(null, "Login realizado com sucesso!");

        } else {
            JOptionPane.showMessageDialog(null, "Login ou senha inválidos.");

        } 

    }

}
 
