package Vista;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

public class vistaCalculadora extends JFrame {
    private JTextField display = new JTextField();
    private JButton[] numButtons = new JButton[10];
    private JButton btnSuma, btnResta, btnMulti, btnDiv, btnResult, btnClear, btnAC;

    //Constructor de la clase
    public vistaCalculadora() {
        setTitle("Calculadora");
        setSize(400, 550);
        //Para que el usuario no pueda maximizar la ventana y mantenga el tamaño definido con setSize
        setResizable(false);

        //Para que todos los procesos se cierren cuando salgamos del programa
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        //Centra la ventana en la pantalla
        setLocationRelativeTo(null);

        // Pantalla

        //Impedimos que el usuario escriba en el campo de texto donde se muestran los números y resultados
        display.setEditable(false);
        display.setFont(new Font("Digital-7", Font.BOLD, 48));
        display.setForeground(Color.GREEN);
        display.setBackground(Color.BLACK);

        //Los números aparecen desde el lado derecho del textField
        display.setHorizontalAlignment(JTextField.RIGHT);

        //Bordes para el display en todas las direcciones
        display.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Panel de botones
        //Se crea una disposición con filas y columnas (bidimensional) con padding de 10px
        JPanel panel = new JPanel(new GridLayout(5, 4, 10, 10));
        panel.setBackground(new Color(0x2C2C2C));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Crear botones (10 botones)
        for(int i=0;i<=9;i++) {
            numButtons[i] = crearBoton(String.valueOf(i), new Color(0xD9D9D9), Color.BLACK);
        }

        btnSuma = crearBoton("+", new Color(0xFF9500), Color.WHITE);
        btnResta = crearBoton("-", new Color(0xFF9500), Color.WHITE);
        btnMulti = crearBoton("*", new Color(0xFF9500), Color.WHITE);
        btnDiv = crearBoton("/", new Color(0xFF9500), Color.WHITE);
        btnResult = crearBoton("=", new Color(0x34C759), Color.WHITE);
        btnClear = crearBoton("AC", new Color(0x783752), Color.WHITE);
        btnAC = crearBoton("C", new Color(0x783752), Color.WHITE);

        // Añadir botones al panel
        panel.add(numButtons[1]); panel.add(numButtons[2]); panel.add(numButtons[3]); panel.add(btnSuma);
        panel.add(numButtons[4]); panel.add(numButtons[5]); panel.add(numButtons[6]); panel.add(btnResta);
        panel.add(numButtons[7]); panel.add(numButtons[8]); panel.add(numButtons[9]); panel.add(btnMulti);
        panel.add(btnAC); panel.add(numButtons[0]); panel.add(btnClear); panel.add(btnDiv);
        panel.add(new JLabel()); panel.add(new JLabel()); panel.add(btnResult); panel.add(new JLabel());

        add(display, BorderLayout.NORTH);
        add(panel);

        setVisible(true);
    }

    // Metodo para crear botones planos y redondeados
    private JButton crearBoton(String texto, Color bg, Color fg) {
        JButton btn = new JButton(texto);
        btn.setFont(new Font("Arial", Font.BOLD, 24));
        btn.setBackground(bg);
        btn.setForeground(fg);

        //Al dar click en un boton, este no queda seleccionado
        btn.setFocusPainted(false);
        btn.setOpaque(true);
        btn.setBorder(BorderFactory.createLineBorder(new Color(0x2C2C2C), 2));
        return btn;
    }

    // Getters para el controlador
    public String getDisplayText() {
        return display.getText();
    }

    public void setDisplayText(String text) {
        display.setText(text);
    }

    public void addNumberListener(int number, ActionListener listener) {
        numButtons[number].addActionListener(listener);
    }

    public void addOperatorListener(String op, ActionListener listener) {
        switch(op) {
            case "+": btnSuma.addActionListener(listener); break;
            case "-": btnResta.addActionListener(listener); break;
            case "*": btnMulti.addActionListener(listener); break;
            case "/": btnDiv.addActionListener(listener); break;
        }
    }
    public void addResultListener(ActionListener listener) {
        btnResult.addActionListener(listener);
    }

    public void addClearListener(ActionListener listener) {
        btnClear.addActionListener(listener);
    }

    public void addACListener(ActionListener listener) {
        btnAC.addActionListener(listener);
    }
}