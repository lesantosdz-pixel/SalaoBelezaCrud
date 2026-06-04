package conexao;

import javax.swing.*;
import java.awt.event.*;

public class TelaCliente extends JFrame {

    private JTextField txtNome;
    private JTextField txtCpf;
    private JTextField txtTelefone;
    private JButton btnSalvar;

    public TelaCliente() {
        initComponents();
    }

    private void initComponents() {

        setTitle("Cadastro de Cliente");
        setSize(400, 250);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null);

        JLabel lblNome = new JLabel("Nome:");
        lblNome.setBounds(20, 20, 80, 25);
        add(lblNome);

        txtNome = new JTextField();
        txtNome.setBounds(100, 20, 250, 25);
        add(txtNome);

        JLabel lblCpf = new JLabel("CPF:");
        lblCpf.setBounds(20, 60, 80, 25);
        add(lblCpf);

        txtCpf = new JTextField();
        txtCpf.setBounds(100, 60, 250, 25);
        add(txtCpf);

        JLabel lblTelefone = new JLabel("Telefone:");
        lblTelefone.setBounds(20, 100, 80, 25);
        add(lblTelefone);

        txtTelefone = new JTextField();
        txtTelefone.setBounds(100, 100, 250, 25);
        add(txtTelefone);

        btnSalvar = new JButton("Salvar");
        btnSalvar.setBounds(140, 150, 100, 30);
        add(btnSalvar);

        btnSalvar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent evt) {
                btnSalvarActionPerformed(evt);
            }
        });
    }

    private void btnSalvarActionPerformed(ActionEvent evt) {

        String nome = txtNome.getText();
        String cpf = txtCpf.getText();
        String telefone = txtTelefone.getText();

        Cliente novo = new Cliente(nome, cpf, telefone);

        ClienteDAO dao = new ClienteDAO();
        dao.salvar(novo);

        JOptionPane.showMessageDialog(this, "Salvo com sucesso!");

        txtNome.setText("");
        txtCpf.setText("");
        txtTelefone.setText("");
    }
}