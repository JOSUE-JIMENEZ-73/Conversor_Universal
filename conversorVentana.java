import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class conversorVentana extends JFrame {
        public static void main(String[] args) {
        new conversorVentana();
    }

    public conversorVentana() {
        setTitle("Conversor de Temperaturas");
        setSize(580, 320);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(5, 1, 5, 5));
        panel.setBackground(new Color(240, 248, 255));

        JLabel lblTitulo = new JLabel("Conversor de Temperaturas", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 16));

        String[] opciones = {
            "Celsius a Fahrenheit", "Fahrenheit a Celsius",
            "Celsius a Kelvin", "Kelvin a Celsius",
            "Fahrenheit a Kelvin", "Kelvin a Fahrenheit"
        };
        JComboBox<String> comboOpciones = new JComboBox<>(opciones);

        JTextField campoEntrada = new JTextField();
        JLabel lblResultado = new JLabel("Resultado: ", SwingConstants.CENTER);
        JButton btnConvertir = new JButton("Convertir");

        btnConvertir.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    double valor = Double.parseDouble(campoEntrada.getText());
                    double resultado = 0;
                    String seleccion = (String) comboOpciones.getSelectedItem();

                    switch (seleccion) {
                        case "Celsius a Fahrenheit":
                            resultado = (valor * 9/5) + 32;
                            lblResultado.setText("Resultado: " + resultado + " °F");
                            break;
                        case "Fahrenheit a Celsius":
                            resultado = (valor - 32) * 5/9;
                            lblResultado.setText("Resultado: " + resultado + " °C");
                            break;
                        case "Celsius a Kelvin":
                            resultado = valor + 273.15;
                            lblResultado.setText("Resultado: " + resultado + " K");
                            break;
                        case "Kelvin a Celsius":
                            resultado = valor - 273.15;
                            lblResultado.setText("Resultado: " + resultado + " °C");
                            break;
                        case "Fahrenheit a Kelvin":
                            resultado = (valor - 32) * 5/9 + 273.15;
                            lblResultado.setText("Resultado: " + resultado + " K");
                            break;
                        case "Kelvin a Fahrenheit":
                            resultado = (valor - 273.15) * 9/5 + 32;
                            lblResultado.setText("Resultado: " + resultado + " °F");
                            break;
                    }
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(null, "Por favor, ingresa un número válido.");
                }
            }
        });

        panel.add(lblTitulo);
        panel.add(comboOpciones);
        panel.add(campoEntrada);
        panel.add(btnConvertir);
        panel.add(lblResultado);

        add(panel);
        // Establecer ícono de la ventana
        try {
            ImageIcon icono = new ImageIcon(getClass().getResource("/icon/icon2.png"));
            setIconImage(icono.getImage());
        } catch (Exception e) {
            System.err.println("Ícono no encontrado. Continuando sin ícono personalizado.");
        }
        setVisible(true);
    }
}
