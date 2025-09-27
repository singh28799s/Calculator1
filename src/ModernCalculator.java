import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class ModernCalculator extends JFrame implements ActionListener {
    JTextField display;
    JButton[] nums = new JButton[10];
    JButton[] ops = new JButton[8];
    String[] labels = {"+","-","*","/",".","=","C","Del"};
    double num1, num2, result;
    char operator;

    public ModernCalculator() {
        setTitle("Modern Calculator");
        setSize(360, 500);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // Center on screen
        setLayout(null);
        getContentPane().setBackground(Color.BLACK);

        // Display
        display = new JTextField();
        display.setBounds(20, 20, 320, 60);
        display.setEditable(false);
        display.setFont(new Font("Consolas", Font.BOLD, 28));
        display.setBackground(Color.DARK_GRAY);
        display.setForeground(Color.WHITE);
        display.setHorizontalAlignment(SwingConstants.RIGHT);
        add(display);

        // Buttons
        for(int i=0;i<10;i++){
            nums[i] = new JButton(""+i);
            nums[i].setFont(new Font("Arial", Font.BOLD, 22));
            nums[i].setBackground(Color.LIGHT_GRAY);
            nums[i].setForeground(Color.BLACK);
            nums[i].setFocusPainted(false);
            nums[i].addActionListener(this);
        }

        for(int i=0;i<8;i++){
            ops[i] = new JButton(labels[i]);
            ops[i].setFont(new Font("Arial", Font.BOLD, 22));
            ops[i].setBackground(i<4 ? Color.ORANGE : Color.GRAY);
            ops[i].setForeground(Color.WHITE);
            ops[i].setFocusPainted(false);
            ops[i].addActionListener(this);
        }

        // Panel
        JPanel panel = new JPanel();
        panel.setBounds(20, 100, 320, 340);
        panel.setLayout(new GridLayout(5,4,10,10));
        panel.setBackground(Color.BLACK);

        // Add buttons to panel in order
        panel.add(nums[7]); panel.add(nums[8]); panel.add(nums[9]); panel.add(ops[2]); // * 
        panel.add(nums[4]); panel.add(nums[5]); panel.add(nums[6]); panel.add(ops[1]); // -
        panel.add(nums[1]); panel.add(nums[2]); panel.add(nums[3]); panel.add(ops[0]); // +
        panel.add(nums[0]); panel.add(ops[4]); panel.add(ops[5]); panel.add(ops[3]); // /
        panel.add(ops[6]); panel.add(ops[7]); panel.add(new JLabel()); panel.add(new JLabel()); // C, Del

        add(panel);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e){
        for(int i=0;i<10;i++){
            if(e.getSource()==nums[i]) display.setText(display.getText()+i);
        }
        if(e.getSource()==ops[4]) display.setText(display.getText()+"."); // .
        if(e.getSource()==ops[0]) { num1=Double.parseDouble(display.getText()); operator='+'; display.setText(""); }
        if(e.getSource()==ops[1]) { num1=Double.parseDouble(display.getText()); operator='-'; display.setText(""); }
        if(e.getSource()==ops[2]) { num1=Double.parseDouble(display.getText()); operator='*'; display.setText(""); }
        if(e.getSource()==ops[3]) { num1=Double.parseDouble(display.getText()); operator='/'; display.setText(""); }
        if(e.getSource()==ops[5]){ // =
            num2 = Double.parseDouble(display.getText());
            switch(operator){
                case '+': result=num1+num2; break;
                case '-': result=num1-num2; break;
                case '*': result=num1*num2; break;
                case '/': result=num1/num2; break;
            }
            display.setText(String.valueOf(result)); num1=result;
        }
        if(e.getSource()==ops[6]) display.setText(""); // C
        if(e.getSource()==ops[7]){ // Del
            String t = display.getText();
            if(t.length()>0) display.setText(t.substring(0,t.length()-1));
        }
    }

    public static void main(String[] args){
        new ModernCalculator();
    }
}
