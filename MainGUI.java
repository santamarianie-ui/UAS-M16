import java.awt.BorderLayout;
import java.awt.GridLayout;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class MainGUI extends JFrame {

    JTextField txtNama = new JTextField();
    JTextField txtBounty = new JTextField();

    JButton btnTambah = new JButton("Tambahkan");

    DefaultTableModel model = new DefaultTableModel(
            new Object[] { "ID", "Nama", "Bounty" }, 0);

    JTable tabel = new JTable(model);

    TargetDAO dao = new TargetDAO();

    public MainGUI() {

        setTitle("Database Buronan");

        setSize(600, 400);

        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JPanel input = new JPanel(new GridLayout(3, 2));

        input.add(new JLabel("Nama"));
        input.add(txtNama);

        input.add(new JLabel("Bounty"));
        input.add(txtBounty);

        input.add(btnTambah);

        add(input, BorderLayout.NORTH);

        add(new JScrollPane(tabel), BorderLayout.CENTER);

        tampilData();

        btnTambah.addActionListener(e -> {

            try {

                String nama = txtNama.getText();

                int bounty = Integer.parseInt(txtBounty.getText());

                Target t = new Target(nama, bounty);

                dao.simpanTarget(t);

                model.setRowCount(0);

                tampilData();

                txtNama.setText("");
                txtBounty.setText("");

            } catch (NumberFormatException ex) {

                JOptionPane.showMessageDialog(
                        this,
                        "Bounty harus berupa angka!",
                        "Error",
                        JOptionPane.ERROR_MESSAGE);

            }

        });

    }

    private void tampilData() {

        for (Target t : dao.getAllTarget()) {

            model.addRow(new Object[] {
                    t.getId(),
                    t.getNamaTarget(),
                    t.getHargaBounty()
            });

        }

    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            new MainGUI().setVisible(true);

        });

    }

}