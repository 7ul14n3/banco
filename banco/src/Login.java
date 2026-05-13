import javax.swing.*;

public class Login {

    public static void main(String[] args) {

        JFrame tela = new JFrame("Tela de Login");
        tela.setSize(350, 250);
        tela.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        tela.setLayout(null);

        JLabel titulo = new JLabel("LOGIN");
        titulo.setBounds(140, 20, 100, 30);
        tela.add(titulo);

        JLabel usuarioLabel = new JLabel("Usuário:");
        usuarioLabel.setBounds(30, 70, 80, 25);
        tela.add(usuarioLabel);

        JTextField usuario = new JTextField();
        usuario.setBounds(100, 70, 180, 25);
        tela.add(usuario);

        JLabel senhaLabel = new JLabel("Senha:");
        senhaLabel.setBounds(30, 110, 80, 25);
        tela.add(senhaLabel);

        JPasswordField senha = new JPasswordField();
        senha.setBounds(100, 110, 180, 25);
        tela.add(senha);

        JButton entrar = new JButton("Entrar");
        entrar.setBounds(110, 160, 100, 30);
        tela.add(entrar);

        entrar.addActionListener(e -> {

            String user = usuario.getText();
            String pass = new String(senha.getPassword());

            if(user.equals("admin") && pass.equals("123")) {
                JOptionPane.showMessageDialog(null, "Login realizado com sucesso!");
            } else {
                JOptionPane.showMessageDialog(null, "Usuário ou senha inválidos!");
            }
        });

        tela.setVisible(true);
    }
}
