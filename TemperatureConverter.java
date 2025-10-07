import javax.swing.*;
import java.awt.event.*;

public class TemperatureConverter extends JFrame implements ActionListener {

    // UI bileşenleri
    private JTextField jt1, jt2;
    private JLabel lbl1, lbl2, resultLabel;
    private JButton convertToCelsiusButton, convertToFahrenheitButton;

    // Constructor
    public TemperatureConverter() {
        
        setTitle("Temperature Converter");
        setSize(720, 360);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        
        lbl1 = new JLabel("Enter Fahrenheit: ");
        lbl1.setBounds(50, 30, 150, 30);
        add(lbl1);

        jt1 = new JTextField();
        jt1.setBounds(150, 30, 150, 30);
        add(jt1);

        
        lbl2 = new JLabel("Enter Celsius: ");
        lbl2.setBounds(50, 70, 150, 30);
        add(lbl2);

        jt2 = new JTextField();
        jt2.setBounds(150, 70, 150, 30);
        add(jt2);
        
        
        resultLabel = new JLabel("Result: ");
        resultLabel.setBounds(50, 150, 300, 30);
        add(resultLabel);

        
        convertToCelsiusButton = new JButton("Fahrenheit to Celsius");
        convertToCelsiusButton.setBounds(50, 110, 200, 30);
        convertToCelsiusButton.addActionListener(this);
        add(convertToCelsiusButton);

       
        convertToFahrenheitButton = new JButton("Celsius to Fahrenheit");
        convertToFahrenheitButton.setBounds(50, 190, 200, 30);
        convertToFahrenheitButton.addActionListener(this);
        add(convertToFahrenheitButton);

        setVisible(true);
    }
    public void actionPerformed(ActionEvent e) {
        try {
            
            if (e.getSource() == convertToCelsiusButton) {
                double fahrenheit = Double.parseDouble(jt1.getText());
                double celsius = (fahrenheit - 32) * 5 / 9;
                resultLabel.setText("Result: " + fahrenheit + "°F = " + String.format("%.2f", celsius) + "°C");
            }
            
            else if (e.getSource() == convertToFahrenheitButton) {
                double celsius = Double.parseDouble(jt2.getText());
                double fahrenheit = (celsius * 9 / 5) + 32;
                resultLabel.setText("Result: " + celsius + "°C = " + String.format("%.2f", fahrenheit) + "°F");
            }
        } catch (NumberFormatException ex) {
            resultLabel.setText("Please enter valid numeric values.");
        }
    }

    
    public static void main(String[] args) {
        new TemperatureConverter();
    }
}
