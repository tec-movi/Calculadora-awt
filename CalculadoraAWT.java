package view;
import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;


public class CalculadoraAWT extends Frame{

    private TextField num1Field, num2Field;
    private Label resultLabel;
    private Button sumarNumeros, restarNumeros, multiplicarNumero, dividirNumeros, limpiarNumeros;
    

    public CalculadoraAWT(){
        setTitle("Calculadora AWT");
        setSize(323,190);
        setBackground(Color.white);
        setLocationRelativeTo(null);
        setResizable(false);
        setLayout(null);
        resultLabel();
        configurarCampos();
        sumarNumeros();
        restarNumeros();
        multiplicarNumero();
        dividirNumeros();
        limpiarNumeros();
        
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                dispose();
            }     
        });
        
    
    }

    

    public void configurarCampos(){
        num1Field = new TextField();
        num1Field.setFont(new Font("Arial",Font.BOLD,10));
        num1Field.setBounds(40,40,95,23);
        num1Field.setBackground(Color.white);
        add(num1Field);

        num2Field = new TextField();
        num2Field.setFont(new Font("Arial",Font.BOLD,10));
        num2Field.setBounds(175,40,95,23);
        num2Field.setBackground(Color.white);

        add(num2Field);

    }

    public void sumarNumeros(){
        sumarNumeros = new Button("Sumar");
        sumarNumeros.setFont(new Font("Arial", Font.BOLD, 10));
        sumarNumeros.setBounds(30, 80, 60, 23);
        sumarNumeros.setBackground(Color.white);
        sumarNumeros.setForeground(Color.black);

        sumarNumeros.addActionListener(e -> {
            try {
                double num1 = Double.parseDouble(num1Field.getText());
                double num2 = Double.parseDouble(num2Field.getText());
                double resultado = num1 + num2;
                resultLabel.setText("Resultado: " + resultado);
            } 
            catch (NumberFormatException ex) {
                resultLabel.setText("Por favor, ingresa números válidos.");
            }
        });

        add(sumarNumeros);
    }
    public void restarNumeros(){
        restarNumeros = new Button("Restar");
        restarNumeros.setFont(new Font("Arial",Font.BOLD,10));
        restarNumeros.setBounds(100,80,60,23);
        restarNumeros.setBackground(Color.white);
        restarNumeros.setForeground(Color.black);
        restarNumeros.addActionListener(e -> {
            try {
                double num1 = Double.parseDouble(num1Field.getText());
                double num2 = Double.parseDouble(num2Field.getText());
                double resultado = num1 - num2;
                resultLabel.setText("Resultado: " + resultado);
            }
            catch (NumberFormatException ex) {
                resultLabel.setText("Por favor, ingresar números válidos");
            }

        });
        add(restarNumeros);
    }
    public void multiplicarNumero(){
        multiplicarNumero = new Button("Multiplicar");
        multiplicarNumero.setFont(new Font("Arial",Font.BOLD,10));
        multiplicarNumero.setBounds(170,80,60,23);
        multiplicarNumero.setBackground(Color.white);
        multiplicarNumero.setForeground(Color.black);
        multiplicarNumero.addActionListener(e ->{
            try {
                double num1 = Double.parseDouble(num1Field.getText());
                double num2 = Double.parseDouble(num2Field.getText());
                double resultado = num1 * num2;
                resultLabel.setText("Resultado: " + resultado);
            }
            catch (NumberFormatException ex) {
                resultLabel.setText("Por favor, ingresar números válidos");
            }
        });
        add(multiplicarNumero);
    }
    public void dividirNumeros(){
        dividirNumeros = new Button("Dividir");
        dividirNumeros.setFont(new Font("Arial",Font.BOLD,10));
        dividirNumeros.setBounds(240,80,60,23);
        dividirNumeros.setBackground(Color.white);
        dividirNumeros.setForeground(Color.black);
        dividirNumeros.addActionListener(e ->{
            try{
                double num1 = Double.parseDouble(num1Field.getText());
                double num2 = Double.parseDouble(num2Field.getText());
                if (num2 == 0) {
                    resultLabel.setText("Error: No es posible dividir entre cero.");
                }
                else {
                    double resultado = num1 / num2;
                    resultLabel.setText("Resultado: " + resultado);
                }
            }
            
            catch (NumberFormatException ex) {
                resultLabel.setText("Por favor, ingresar números válidos");
            }
        });
        add(dividirNumeros);

    }

    public void resultLabel(){
        resultLabel = new Label("Ingrese números para calcular...");
        resultLabel.setFont(new Font("Arial",Font.BOLD,11));
        resultLabel.setBounds(30,130,211,50);
        resultLabel.setForeground(Color.black);
        add(resultLabel);

    }

    public void limpiarNumeros(){
        limpiarNumeros = new Button("Borrar Todo");
        limpiarNumeros.setFont(new Font("Arial",Font.BOLD,10));
        limpiarNumeros.setBounds(30,111,65,23);
        limpiarNumeros.setBackground(Color.white);
        limpiarNumeros.setForeground(Color.red);
        limpiarNumeros.addActionListener(e ->{
            num1Field.setText("");
            num2Field.setText("");
            resultLabel.setText("Ingrese números para calcular...");
        });
        add(limpiarNumeros);
    }
    

    
   
        

        


}