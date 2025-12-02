import javax.swing.*;
import javax.swing.border.Border;
import java.awt.*;

public class PizzaGUIFrame extends JFrame {
    JButton orderBtn;
    JButton clearBtn;
    JButton quitBtn;

    JCheckBox fFungus;
    JCheckBox cCaterpillars;
    JCheckBox aHoney;
    JCheckBox wCherry;
    JCheckBox lPepperoni;
    JCheckBox bOnions;

    JRadioButton thinJRBtn;
    JRadioButton regularJRBtn;
    JRadioButton deepdishJRBtn;

    JComboBox <String> sizeJCBox;

    JPanel buttonPnl;
    JPanel crustPnl;
    JPanel sizePnl;
    JPanel toppingsPnl;
    JPanel selectPnl;
    JPanel receiptPnl;

    JTextArea orderTA;

    double TAX = .07;

    public PizzaGUIFrame(){
        //Set Display
        setTitle("Pizza Order Form");
        setSize(800,600);
        setVisible(true);
        setLayout(new BorderLayout(10,10));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        //Set size selection
        sizePnl = new JPanel();
        sizePnl.setBorder(BorderFactory.createTitledBorder("Size"));
        String[] sizes = {"Small ($8.00)", "Medium ($12.00)", "Large ($16.00)", "Super ($20.00)"};
        sizeJCBox = new JComboBox<>(sizes);
        sizePnl.add(sizeJCBox);

        //Set crust selection
        crustPnl = new JPanel();
        crustPnl.setBorder(BorderFactory.createTitledBorder("Crust"));
        thinJRBtn = new JRadioButton("Thin");
        regularJRBtn = new JRadioButton("Regular");
        deepdishJRBtn = new JRadioButton("Deep Dish");
        crustPnl.add(thinJRBtn);
        crustPnl.add(regularJRBtn);
        crustPnl.add(deepdishJRBtn);

        //Set topping selection
        toppingsPnl = new JPanel(new GridLayout(3,2));
        toppingsPnl.setBorder(BorderFactory.createTitledBorder("Toppings ($1)"));
        fFungus = new JCheckBox("Fantasy Fungus");
        toppingsPnl.add(fFungus);
        cCaterpillars = new JCheckBox("Crunchy Caterpillars");
        toppingsPnl.add(cCaterpillars);
        aHoney = new JCheckBox("Apple Honey");
        toppingsPnl.add(aHoney);
        wCherry = new JCheckBox("White Cherries");
        toppingsPnl.add(wCherry);
        lPepperoni = new JCheckBox("Lizard Pepperoni");
        toppingsPnl.add(lPepperoni);
        bOnions = new JCheckBox("Black Onions");
        toppingsPnl.add(bOnions);

        //Set button selection
        buttonPnl = new JPanel();
        orderBtn = new JButton("Order");
        buttonPnl.add(orderBtn);
        orderBtn.addActionListener(e -> order());
        clearBtn = new JButton("Clear");
        buttonPnl.add(clearBtn);
        clearBtn.addActionListener(e -> clearOrder());
        quitBtn = new JButton("Quit");
        buttonPnl.add(quitBtn);
        quitBtn.addActionListener(e -> confirmExit());

        //Set receipt display
        receiptPnl = new JPanel(new BorderLayout());
        receiptPnl.setBorder(BorderFactory.createTitledBorder("Receipt"));
        orderTA = new JTextArea(20,40);
        orderTA.setEditable(false);
        JScrollPane scroll = new JScrollPane(orderTA);
        scroll.setPreferredSize(new Dimension(800,400));
        receiptPnl.add(scroll, BorderLayout.CENTER);

        //Add selection panel
        selectPnl = new JPanel(new GridLayout(3,1));
        selectPnl.add(sizePnl);
        selectPnl.add(crustPnl);
        selectPnl.add(toppingsPnl);

        add(selectPnl, BorderLayout.NORTH);
        add(receiptPnl, BorderLayout.CENTER);
        add(buttonPnl, BorderLayout.SOUTH);
    }

    private void order(){
        String crustSize = (String) sizeJCBox.getSelectedItem();
        double crustCost = 0;

        //Calculate crust size cost
        switch(crustSize){
            case "Small ($8.00)":
                crustCost = 8;
                break;
            case "Medium ($12.00)":
                crustCost = 12;
                break;
            case "Large ($16.00)":
                crustCost = 16;
                break;
            case "Super ($20.00)":
                crustCost = 20;
                break;
            default:
                break;
        }

        //Select crust style
        String crust = null;
        if(thinJRBtn.isSelected()){
            crust = "Thin";
        }else if(regularJRBtn.isSelected()){
            crust = "Regular";
        }else if(deepdishJRBtn.isSelected()){
            crust = "Deep Dish";
        }

        //Calculate topping cost
        String toppings = "";
        double toppingCost = 0;
        if(fFungus.isSelected()){
            toppings += "Fantasy Fungus ";
            toppingCost += 1;
        }
        if(cCaterpillars.isSelected()){
            toppings += "Crunchy Caterpillars ";
            toppingCost += 1;
        }
        if(aHoney.isSelected()){
            toppings += "Apple Honey ";
            toppingCost += 1;
        }
        if(wCherry.isSelected()){
            toppings += "White Cherries ";
            toppingCost += 1;
        }
        if(lPepperoni.isSelected()){
            toppings += "Lizard Pepperoni ";
            toppingCost += 1;
        }
        if(bOnions.isSelected()){
            toppings += "Black Onions ";
            toppingCost += 1;
        }

        //Get total
        double preTax = crustCost + toppingCost;
        double tax = preTax * TAX;
        double orderTotal = preTax + tax;

        //Print receipt
        orderTA.setText(
        "=======================================================================================" + "\n" +
        crustSize.substring(0, crustSize.length() - 8) + " " + crust + "\n" + "                          $" + String.format("%.2f", crustCost) + "\n" +
        toppings + "\n" + "                          $" +  String.format("%.2f", toppingCost) + "\n" + "\n" +
        "Sub-total:        $" + String.format("%.2f", preTax) + "\n" +
        "Tax:                  $" + String.format("%.2f", tax) + "\n" +
        "--------------------------------------------------------------------------------------------------------------------------------------------------------" + "\n" +
        "Total:               $" + String.format("%.2f", orderTotal) + "\n" +
        "======================================================================================="
        );
    }

    //Reset form
    private void clearOrder(){
        sizeJCBox.setSelectedIndex(0);
        thinJRBtn.setSelected(false);
        regularJRBtn.setSelected(false);
        deepdishJRBtn.setSelected(false);
        fFungus.setSelected(false);
        cCaterpillars.setSelected(false);
        aHoney.setSelected(false);
        wCherry.setSelected(false);
        lPepperoni.setSelected(false);
        bOnions.setSelected(false);
        orderTA.setText(null);
    }

    //Confirm exit
    private void confirmExit() {
        int confirm = JOptionPane.showConfirmDialog(this, "Would you like to Exit?", "Exit", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            System.exit(0);
        }
    }
}
