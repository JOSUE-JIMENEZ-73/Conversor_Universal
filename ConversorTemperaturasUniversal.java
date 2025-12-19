import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.text.NumberFormat;
import java.util.Locale;

public class ConversorTemperaturasUniversal extends JFrame {

    private JComboBox<String> comboUnidadOrigen;
    private JTextField campoEntrada;
    private JLabel lblUnidadOrigen;
    private JPanel panelResultados;
    private final NumberFormat nf = NumberFormat.getInstance(Locale.getDefault());

    private final String[] UNIDADES = {"Celsius", "Fahrenheit", "Kelvin", "Rankine"};

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new ConversorTemperaturasUniversal());
    }

    public ConversorTemperaturasUniversal() {
        nf.setMinimumFractionDigits(2);
        nf.setMaximumFractionDigits(2);
        nf.setGroupingUsed(true);

        setTitle("Conversor Universal de Temperaturas");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);

        initComponents();

        pack();
        setLocationRelativeTo(null);
        // Establecer ícono de la ventana
        try {
            ImageIcon icono = new ImageIcon(getClass().getResource("/icon/icon2.png"));
            setIconImage(icono.getImage());
        } catch (Exception e) {
            System.err.println("Ícono no encontrado. Continuando sin ícono personalizado.");
        }
        setVisible(true);
    }

    private void initComponents() {
        JPanel panelPrincipal = new JPanel(new GridBagLayout());
        panelPrincipal.setBackground(new Color(240, 248, 255));
        panelPrincipal.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Título
        JLabel lblTitulo = new JLabel("Conversor Universal de Temperaturas", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 20));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        panelPrincipal.add(lblTitulo, gbc);

        // Subtítulo
        JLabel lblSubtitulo = new JLabel("Ingrese un valor y obtenga las equivalencias en todas las unidades", SwingConstants.CENTER);
        lblSubtitulo.setFont(new Font("Arial", Font.ITALIC, 12));
        lblSubtitulo.setForeground(Color.GRAY);
        gbc.gridy = 1;
        panelPrincipal.add(lblSubtitulo, gbc);

        // Selección de unidad de origen
        JLabel lblSeleccion = new JLabel("Unidad de origen:", SwingConstants.RIGHT);
        lblSeleccion.setFont(new Font("Arial", Font.PLAIN, 14));
        gbc.gridy = 2;
        gbc.gridwidth = 1;
        panelPrincipal.add(lblSeleccion, gbc);

        comboUnidadOrigen = new JComboBox<>(UNIDADES);
        comboUnidadOrigen.setFont(new Font("Arial", Font.PLAIN, 14));
        gbc.gridx = 1;
        panelPrincipal.add(comboUnidadOrigen, gbc);

        // Campo de entrada con unidad
        lblUnidadOrigen = new JLabel("°C", SwingConstants.RIGHT);
        lblUnidadOrigen.setFont(new Font("Arial", Font.BOLD, 18));
        lblUnidadOrigen.setPreferredSize(new Dimension(40, 30));

        campoEntrada = new JTextField(15);
        campoEntrada.setFont(new Font("Arial", Font.PLAIN, 18));
        campoEntrada.setHorizontalAlignment(JTextField.RIGHT);

        JPanel panelEntrada = new JPanel(new BorderLayout(8, 0));
        panelEntrada.add(lblUnidadOrigen, BorderLayout.WEST);
        panelEntrada.add(campoEntrada, BorderLayout.CENTER);

        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.gridwidth = 2;
        panelPrincipal.add(panelEntrada, gbc);

        // Botones
        JButton btnConvertir = new JButton("Convertir");
        btnConvertir.setFont(new Font("Arial", Font.BOLD, 14));
        JButton btnLimpiar = new JButton("Limpiar");
        btnLimpiar.setFont(new Font("Arial", Font.PLAIN, 14));

        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 0));
        panelBotones.add(btnConvertir);
        panelBotones.add(btnLimpiar);

        gbc.gridy = 4;
        panelPrincipal.add(panelBotones, gbc);

        // Panel para resultados (se reconstruye en cada conversión)
        panelResultados = new JPanel();
        panelResultados.setLayout(new GridLayout(4, 1, 10, 10));
        panelResultados.setBackground(new Color(240, 248, 255));

        JLabel lblInicial = new JLabel("<html><div style='text-align: center; color: gray;'>Los resultados aparecerán aquí tras la conversión</div></html>", SwingConstants.CENTER);
        lblInicial.setFont(new Font("Arial", Font.PLAIN, 14));
        panelResultados.add(lblInicial);

        gbc.gridy = 5;
        panelPrincipal.add(panelResultados, gbc);

        // Eventos
        comboUnidadOrigen.addActionListener(e -> actualizarSimboloUnidad());
        btnConvertir.addActionListener(e -> realizarConversionCompleta());
        btnLimpiar.addActionListener(e -> limpiarTodo());

        campoEntrada.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                    realizarConversionCompleta();
                }
            }
        });

        // Inicializar símbolo de unidad
        actualizarSimboloUnidad();

        add(panelPrincipal);
    }

    private void actualizarSimboloUnidad() {
        String unidad = (String) comboUnidadOrigen.getSelectedItem();
        lblUnidadOrigen.setText(obtenerSimbolo(unidad));
    }

    private String obtenerSimbolo(String unidad) {
        return switch (unidad) {
            case "Celsius" -> "°C";
            case "Fahrenheit" -> "°F";
            case "Kelvin" -> "K";
            case "Rankine" -> "°R";
            default -> "";
        };
    }

    private void limpiarTodo() {
        campoEntrada.setText("");
        campoEntrada.setBackground(Color.WHITE);
        panelResultados.removeAll();
        JLabel lblInicial = new JLabel("<html><div style='text-align: center; color: gray;'>Los resultados aparecerán aquí tras la conversión</div></html>", SwingConstants.CENTER);
        lblInicial.setFont(new Font("Arial", Font.PLAIN, 14));
        panelResultados.add(lblInicial);
        panelResultados.revalidate();
        panelResultados.repaint();
        campoEntrada.requestFocusInWindow();
    }

    private void realizarConversionCompleta() {
        try {
            String texto = campoEntrada.getText().trim();
            if (texto.isEmpty()) {
                throw new NumberFormatException("Entrada vacía");
            }

            double valor = Double.parseDouble(texto);
            String unidadOrigen = (String) comboUnidadOrigen.getSelectedItem();

            // Convertir a Celsius primero (unidad base intermedia)
            double celsius = aCelsius(valor, unidadOrigen);

            // Luego convertir desde Celsius a las otras tres unidades
            panelResultados.removeAll();
            panelResultados.setLayout(new GridLayout(4, 1, 10, 15));

            for (String unidadDestino : UNIDADES) {
                if (!unidadDestino.equals(unidadOrigen)) {
                    double resultado = desdeCelsius(celsius, unidadDestino);
                    JLabel lbl = new JLabel("<html><div style='text-align: center; font-size: 16px;'><b>" +
                            nf.format(resultado) + "</b> " + obtenerSimbolo(unidadDestino) +
                            "  →  " + unidadDestino + "</div></html>", SwingConstants.CENTER);
                    lbl.setFont(new Font("Arial", Font.PLAIN, 16));
                    panelResultados.add(lbl);
                }
            }

            panelResultados.revalidate();
            panelResultados.repaint();
            campoEntrada.setBackground(Color.WHITE);

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this,
                    "Por favor, ingrese un número válido (use punto como separador decimal).",
                    "Entrada inválida", JOptionPane.ERROR_MESSAGE);
            campoEntrada.setBackground(new Color(255, 180, 180));
            campoEntrada.requestFocusInWindow();
        }
    }

    // Convierte cualquier unidad a Celsius
    private double aCelsius(double valor, String unidad) {
        return switch (unidad) {
            case "Celsius" -> valor;
            case "Fahrenheit" -> (valor - 32) * 5.0 / 9.0;
            case "Kelvin" -> valor - 273.15;
            case "Rankine" -> (valor - 491.67) * 5.0 / 9.0; // Rankine 0 = -459.67 °F → -273.15 °C
            default -> valor;
        };
    }

    // Convierte desde Celsius a la unidad destino
    private double desdeCelsius(double celsius, String unidad) {
        return switch (unidad) {
            case "Celsius" -> celsius;
            case "Fahrenheit" -> celsius * 9.0 / 5.0 + 32;
            case "Kelvin" -> celsius + 273.15;
            case "Rankine" -> (celsius + 273.15) * 9.0 / 5.0;
            default -> celsius;
        };
    }
}