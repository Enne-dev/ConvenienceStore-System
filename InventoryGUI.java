/* 
 * FrontEnd Code
 */
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;


public class InventoryGUI extends JFrame implements ActionListener{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	private Inventory inventory; //backend connection
	
	private JTextField tfName, tfPrice, tfSpecific;
	private JTextArea taOutput;
	private JButton btnAddDrink, btnAddFood, btnView, btnSearch, btnRemove;
	
	public InventoryGUI() {
		inventory = new Inventory();
		
		inventory.loadInventoryMySQL();
		
		setTitle("Convenience Store Stock Management");
		setSize(500, 600);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setLayout(new BorderLayout());
		
		addWindowListener(new WindowAdapter() {
			@Override
			public void windowClosing(WindowEvent e) {
				inventory.saveInventoryMySQL();
				System.out.println("Save the data and exit.");
			}
		});
		
		JPanel pInput = new JPanel(new GridLayout(4, 2));
		pInput.add(new JLabel(" Name:"));
        tfName = new JTextField();
        pInput.add(tfName);

        pInput.add(new JLabel(" Price:"));
        tfPrice = new JTextField();
        pInput.add(tfPrice);

        pInput.add(new JLabel(" Volume/Calorie:"));
        tfSpecific = new JTextField();
        pInput.add(tfSpecific);

        pInput.add(new JLabel(" Choose command:"));
        JPanel pBtn = new JPanel(new GridLayout(1, 2));
        btnAddDrink = new JButton("add Drink");
        btnAddFood = new JButton("add Food");
        pBtn.add(btnAddDrink);
        pBtn.add(btnAddFood);
        pInput.add(pBtn);
        
        add(pInput, BorderLayout.NORTH);
        
        taOutput = new JTextArea();
        taOutput.setEditable(false);
        add(new JScrollPane(taOutput), BorderLayout.CENTER);
        
        JPanel pBottom = new JPanel();
        btnView = new JButton("Search ALL");
        btnSearch = new JButton("Search");
        btnRemove = new JButton("Remove");
        
        pBottom.add(btnView);
        pBottom.add(btnSearch);
        pBottom.add(btnRemove);
        add(pBottom, BorderLayout.SOUTH);
        
        btnAddDrink.addActionListener(this);
        btnAddFood.addActionListener(this);
        btnView.addActionListener(this);
        btnSearch.addActionListener(this);
        btnRemove.addActionListener(this);
        
        setVisible(true);
	}
	
	@Override
	public void actionPerformed(ActionEvent e) {
		try {
			if (e.getSource() == btnAddDrink || e.getSource() == btnAddFood) {
                String name = tfName.getText();
                int price = Integer.parseInt(tfPrice.getText());
                int spec = Integer.parseInt(tfSpecific.getText());

                if (e.getSource() == btnAddDrink) {
                    inventory.addProduct(new Drink(name, price, spec));
                    JOptionPane.showMessageDialog(this, "Drink added completed!");
                } else {
                    inventory.addProduct(new Food(name, price, spec));
                    JOptionPane.showMessageDialog(this, "Food added completed!");
                }
                
                tfName.setText(""); tfPrice.setText(""); tfSpecific.setText("");
            } 
            else if (e.getSource() == btnView) {
                taOutput.setText(inventory.searchAll());
            }
            else if (e.getSource() == btnSearch) {
                String name = JOptionPane.showInputDialog("Enter product name to search:");
                if (name != null) {
                    Product p = inventory.findProduct(name);
                    if (p != null) taOutput.setText("Search Result:\n" + p.getInfo());
                    else taOutput.setText("Product not found.");
                }
            }
            else if (e.getSource() == btnRemove) {
                String name = JOptionPane.showInputDialog("Enter product name to delete:");
                if (name != null) {
                    if (inventory.removeProduct(name)) {
                        JOptionPane.showMessageDialog(this, "Successfully deleted!");
                        taOutput.setText(inventory.searchAll());
                    } else {
                        JOptionPane.showMessageDialog(this, "Deletion failed: Product not found.");
                    }
                }
            }
		} catch (NumberFormatException ex) {
			JOptionPane.showMessageDialog(this, "Prices and specifications musb be numbers.");
		}
	}
	public static void main(String[] args) {
		new InventoryGUI();
		// TODO Auto-generated method stub

	}

}
