import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class CoffeeShop {

    public static void main(String[] args) {

        // FRAME
        JFrame frmFrame = new JFrame("OOP Coffee Shop");
        frmFrame.setSize(400, 600);
        frmFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frmFrame.setLayout(new GridLayout(0, 1));
        frmFrame.setLocationRelativeTo(null);

        // HEADER
        JPanel pnlHeader = new JPanel();
        pnlHeader.setLayout(new FlowLayout(FlowLayout.CENTER));
        JLabel lblHeader = new JLabel("Welcome to OOP Coffee Shop!");

        pnlHeader.add(lblHeader);
        frmFrame.add(pnlHeader);

        // DRINK SELECTION
        JPanel pnlDrink = new JPanel();
        JLabel lblDrink = new JLabel("Drink");
        pnlDrink.add(lblDrink);

        String[] strDrink = {" ", "Espresso", "Red Eye", "Black Eye", "Americano", "Macchiato", "Cappuccino", "Cafe Latte"};
        double[] dblDrink = {0 , 120, 115, 115, 117, 125, 126, 128};
        JComboBox<String> cboDrink = new JComboBox<>(strDrink);

        pnlDrink.add(cboDrink);
        frmFrame.add(pnlDrink);

        // BREWING STYLE
        JPanel pnlBrew = new JPanel();
        pnlBrew.setLayout(new GridLayout(0,1));
        pnlBrew.setBorder(BorderFactory.createTitledBorder("Brewing Style"));

        JRadioButton rdoDrip = new JRadioButton("Drip");
        JRadioButton rdoPour = new JRadioButton("Pour Over");
        JRadioButton rdoCold = new JRadioButton("Cold");
        JRadioButton rdoEspresso = new JRadioButton("Espresso");
        JRadioButton rdoRistretto = new JRadioButton("Ristretto");

        ButtonGroup grpBrew = new ButtonGroup();
        grpBrew.add(rdoDrip);
        grpBrew.add(rdoPour);
        grpBrew.add(rdoCold);
        grpBrew.add(rdoEspresso);
        grpBrew.add(rdoRistretto);

        rdoDrip.setHorizontalAlignment(JRadioButton.CENTER);
        rdoPour.setHorizontalAlignment(JRadioButton.CENTER);
        rdoCold.setHorizontalAlignment(JRadioButton.CENTER);
        rdoEspresso.setHorizontalAlignment(JRadioButton.CENTER);
        rdoRistretto.setHorizontalAlignment(JRadioButton.CENTER);

        pnlBrew.add(rdoDrip);
        pnlBrew.add(rdoPour);
        pnlBrew.add(rdoCold);
        pnlBrew.add(rdoEspresso);
        pnlBrew.add(rdoRistretto);

        frmFrame.add(pnlBrew);

        // ADD-ONS
        JPanel pnlAddon = new JPanel();
        pnlAddon.setLayout(new GridLayout(0,1));
        pnlAddon.setBorder(BorderFactory.createTitledBorder("Add-ons"));

        JCheckBox cboHot = new JCheckBox("Hot");
        JCheckBox cboBread = new JCheckBox("Bread");
        JCheckBox cboTbread = new JCheckBox("Toasted Bread");

        cboHot.setHorizontalAlignment(JCheckBox.CENTER);
        cboBread.setHorizontalAlignment(JCheckBox.CENTER);
        cboTbread.setHorizontalAlignment(JCheckBox.CENTER);

        pnlAddon.add(cboHot);
        pnlAddon.add(cboBread);
        pnlAddon.add(cboTbread);

        frmFrame.add(pnlAddon);

        // TOTAL VALUE
        JPanel pnlTotal = new JPanel();
        pnlTotal.setLayout(new GridLayout(3, 1));

        JLabel lblTotal = new JLabel("Total Price (PHP) : ");
        JTextField txtTotal = new JTextField(10);
        txtTotal.setEditable(false);

        JLabel lblMoney = new JLabel("Money Inserted : ");
        JTextField txtMoney = new JTextField(10);

        JLabel lblChange = new JLabel("Your Change: ");
        JTextField txtChange = new JTextField(10);
        txtChange.setEditable(false);

        pnlTotal.add(lblTotal);
        pnlTotal.add(txtTotal);

        pnlTotal.add(lblMoney);
        pnlTotal.add(txtMoney);

        pnlTotal.add(lblChange);
        pnlTotal.add(txtChange);

        frmFrame.add(pnlTotal);


        // BUTTONS
        JPanel pnlButton = new JPanel();
        pnlButton.setLayout(new GridLayout(0, 2));

        // Calculate
        JButton btnCalculate = new JButton("Calculate");
        btnCalculate.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                double total = 0.0;
                    // DRINK
                        int selectedIndex = cboDrink.getSelectedIndex();
                        if (selectedIndex >= 0) {
                            total += dblDrink[selectedIndex];
                        }
                    // BREWING STYLE
                        if (rdoDrip.isSelected()) total += 15;
                        else if (rdoPour.isSelected()) total += 17;
                        else if (rdoCold.isSelected()) total += 12;
                        else if (rdoEspresso.isSelected()) total += 10;
                        else if (rdoRistretto.isSelected()) total += 12;
                    // ADD-ONS
                        if (cboHot.isSelected()) total += 5;
                        if(cboBread.isSelected()) total += 15;
                        if(cboTbread.isSelected()) total += 23;
                    // GET MONEY INSERTED
                    try {
                        double money = Double.parseDouble(txtMoney.getText());
                        double change = money - total;

                        txtTotal.setText(String.format("%.2f", total));
                        txtChange.setText(String.format("%.2f", change));

                    } catch (NumberFormatException ex) {
                            JOptionPane.showMessageDialog(frmFrame, "Please Enter a valid amount!");
                    }



            }
        });


        // Clear
        JButton btnClear = new JButton("Clear");
        btnClear.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Drink
                cboDrink.setSelectedIndex(0);
                // Brewing Style
                grpBrew.clearSelection();
                // Add-ons
                cboHot.setSelected(false);
                cboBread.setSelected(false);
                cboTbread.setSelected(false);
                // Total
                txtTotal.setText("");
                txtMoney.setText("");
                txtChange.setText("");


            }
        });

        btnCalculate.setHorizontalAlignment(JButton.CENTER);
        btnClear.setHorizontalAlignment(JButton.CENTER);

        pnlButton.add(btnCalculate);
        pnlButton.add(btnClear);

        frmFrame.add(pnlButton);

        // SHOW
        frmFrame.setVisible(true);

    }

}