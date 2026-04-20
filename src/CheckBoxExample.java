import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.border.*;

public class CheckBoxExample extends JFrame implements ActionListener {
    JLabel l, totalLabel, paymentLabel, changeLabel;
    JCheckBox cb1, cb2, cb3;
    JComboBox<String> qty1, qty2, qty3;
    JTextField totalField, paymentField;
    JButton b;

    CheckBoxExample() {
        setTitle("Food Ordering System");
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        // ── Main panel with GridBagLayout ──────────────────────────
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(16, 20, 16, 20));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 6, 6, 6);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // ── Title (row 0, spans all 3 columns) ────────────────────
        l = new JLabel("Food Ordering System", SwingConstants.CENTER);
        l.setFont(new Font("SansSerif", Font.BOLD, 16));
        gbc.gridx = 0; gbc.gridy = 0;
        gbc.gridwidth = 3; gbc.weightx = 1.0;
        panel.add(l, gbc);

        // Reset gridwidth for item rows
        gbc.gridwidth = 1;

        // ── Column headers (row 1) ─────────────────────────────────
        gbc.gridy = 1;
        gbc.gridx = 0; panel.add(new JLabel("Item"), gbc);
        gbc.gridx = 1; gbc.anchor = GridBagConstraints.CENTER;
        panel.add(new JLabel("Qty", SwingConstants.CENTER), gbc);
        gbc.gridx = 2; panel.add(new JLabel("Subtotal", SwingConstants.CENTER), gbc);

        // ── Pizza (row 2) ──────────────────────────────────────────
        cb1 = new JCheckBox("Pizza @ 100");
        qty1 = new JComboBox<>(generateQuantityOptions());
        JLabel sub1 = new JLabel("0", SwingConstants.CENTER);

        gbc.gridy = 2; gbc.gridx = 0; panel.add(cb1, gbc);
        gbc.gridx = 1; panel.add(qty1, gbc);
        gbc.gridx = 2; panel.add(sub1, gbc);

        // ── Burger (row 3) ─────────────────────────────────────────
        cb2 = new JCheckBox("Burger @ 30");
        qty2 = new JComboBox<>(generateQuantityOptions());
        JLabel sub2 = new JLabel("0", SwingConstants.CENTER);

        gbc.gridy = 3; gbc.gridx = 0; panel.add(cb2, gbc);
        gbc.gridx = 1; panel.add(qty2, gbc);
        gbc.gridx = 2; panel.add(sub2, gbc);

        // ── Tea (row 4) ────────────────────────────────────────────
        cb3 = new JCheckBox("Tea @ 10");
        qty3 = new JComboBox<>(generateQuantityOptions());
        JLabel sub3 = new JLabel("0", SwingConstants.CENTER);

        gbc.gridy = 4; gbc.gridx = 0; panel.add(cb3, gbc);
        gbc.gridx = 1; panel.add(qty3, gbc);
        gbc.gridx = 2; panel.add(sub3, gbc);

        // ── Separator (row 5) ──────────────────────────────────────
        gbc.gridy = 5; gbc.gridx = 0; gbc.gridwidth = 3;
        panel.add(new JSeparator(), gbc);
        gbc.gridwidth = 1;

        // ── Total (row 6) ──────────────────────────────────────────
        totalLabel = new JLabel("Total Amount:");
        totalField = new JTextField();
        totalField.setEditable(false);

        gbc.gridy = 6; gbc.gridx = 0; panel.add(totalLabel, gbc);
        gbc.gridx = 1; gbc.gridwidth = 2; panel.add(totalField, gbc);
        gbc.gridwidth = 1;

        // ── Payment (row 7) ────────────────────────────────────────
        paymentLabel = new JLabel("Payment:");
        paymentField = new JTextField();

        gbc.gridy = 7; gbc.gridx = 0; panel.add(paymentLabel, gbc);
        gbc.gridx = 1; gbc.gridwidth = 2; panel.add(paymentField, gbc);
        gbc.gridwidth = 1;

        // ── Change label (row 8, spans all) ───────────────────────
        changeLabel = new JLabel(" ");
        changeLabel.setFont(new Font("SansSerif", Font.BOLD, 13));
        gbc.gridy = 8; gbc.gridx = 0; gbc.gridwidth = 3;
        panel.add(changeLabel, gbc);
        gbc.gridwidth = 1;

        // ── Order button (row 9, centered) ────────────────────────
        b = new JButton("Order");
        b.addActionListener(this);
        gbc.gridy = 9; gbc.gridx = 0; gbc.gridwidth = 3;
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.CENTER;
        panel.add(b, gbc);

        // ── Live update listeners ──────────────────────────────────
        ItemListener itemL = e -> {
            updateTotal();
            sub1.setText(cb1.isSelected()
                    ? String.valueOf(100 * getQty(qty1)) : "0");
            sub2.setText(cb2.isSelected()
                    ? String.valueOf(30  * getQty(qty2)) : "0");
            sub3.setText(cb3.isSelected()
                    ? String.valueOf(10  * getQty(qty3)) : "0");
        };
        ActionListener qtyL = e -> {
            updateTotal();
            sub1.setText(cb1.isSelected()
                    ? String.valueOf(100 * getQty(qty1)) : "0");
            sub2.setText(cb2.isSelected()
                    ? String.valueOf(30  * getQty(qty2)) : "0");
            sub3.setText(cb3.isSelected()
                    ? String.valueOf(10  * getQty(qty3)) : "0");
        };

        cb1.addItemListener(itemL); cb2.addItemListener(itemL); cb3.addItemListener(itemL);
        qty1.addActionListener(qtyL); qty2.addActionListener(qtyL); qty3.addActionListener(qtyL);

        // ── Frame setup ───────────────────────────────────────────
        add(panel);
        pack();
        setMinimumSize(getSize());
        setLocationRelativeTo(null);
        setVisible(true);
        updateTotal();
    }

    private int getQty(JComboBox<String> box) {
        return Integer.parseInt((String) box.getSelectedItem());
    }

    private String[] generateQuantityOptions() {
        String[] options = new String[10];
        for (int i = 0; i < 10; i++) options[i] = String.valueOf(i + 1);
        return options;
    }

    private void updateTotal() {
        float amount = 0;
        if (cb1.isSelected()) amount += 100 * getQty(qty1);
        if (cb2.isSelected()) amount +=  30 * getQty(qty2);
        if (cb3.isSelected()) amount +=  10 * getQty(qty3);
        totalField.setText(String.valueOf(amount));
    }

    public void actionPerformed(ActionEvent e) {
        float amount = Float.parseFloat(totalField.getText());
        StringBuilder msg = new StringBuilder();

        if (cb1.isSelected()) {
            int q = getQty(qty1);
            msg.append("Pizza x").append(q).append(" = ").append(100 * q).append("\n");
        }
        if (cb2.isSelected()) {
            int q = getQty(qty2);
            msg.append("Burger x").append(q).append(" = ").append(30 * q).append("\n");
        }
        if (cb3.isSelected()) {
            int q = getQty(qty3);
            msg.append("Tea x").append(q).append(" = ").append(10 * q).append("\n");
        }

        msg.append("-----------------\nTotal: ").append(amount).append("\n");

        try {
            float payment = Float.parseFloat(paymentField.getText());
            if (payment < amount) {
                changeLabel.setForeground(Color.RED);
                changeLabel.setText("REJECT: Insufficient payment.");
            } else {
                changeLabel.setForeground(new Color(0, 130, 0));
                changeLabel.setText("CHANGE: " + (payment - amount));
            }
        } catch (NumberFormatException ex) {
            changeLabel.setForeground(Color.RED);
            changeLabel.setText("Invalid payment amount.");
        }

        JOptionPane.showMessageDialog(this, msg.toString());
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(CheckBoxExample::new);
    }
}