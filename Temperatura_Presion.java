import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.text.NumberFormat;
import java.util.Locale;

public class Temperatura_Presion extends JFrame {

    private JTabbedPane tabbedPane;
    private JPanel panelTemperatura;
    private JPanel panelPresion;

    // Formateador numérico
    private final NumberFormat nf = NumberFormat.getInstance(Locale.getDefault());

    // Unidades de temperatura
    private final String[] UNIDADES_TEMP = {"Celsius", "Fahrenheit", "Kelvin", "Rankine"};

    // Unidades de presión
    private final String[] UNIDADES_PRESION = {
        "Pascal (Pa)", "Kilopascal (kPa)", "Bar", "Atmósfera (atm)", "Torr (mmHg)", "Psi"
    };

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Temperatura_Presion());
    }

    public Temperatura_Presion() {
        nf.setMinimumFractionDigits(2);
        nf.setMaximumFractionDigits(6); // Mayor precisión para presión
        nf.setGroupingUsed(true);

        setTitle("Conversor Universal - Temperatura y Presión");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);

        tabbedPane = new JTabbedPane();
        tabbedPane.setFont(new Font("Arial", Font.PLAIN, 14));

        panelTemperatura = crearPanelTemperatura();
        panelPresion = crearPanelPresion();

        tabbedPane.addTab("Temperatura", panelTemperatura);
        tabbedPane.addTab("Presión", panelPresion);

        add(tabbedPane);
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

    private JPanel crearPanelTemperatura() {
        return crearPanelConversor(
            "Conversor Universal de Temperaturas",
            "Ingrese un valor y obtenga las equivalencias en todas las unidades",
            UNIDADES_TEMP,
            this::aCelsiusTemp,
            this::desdeCelsiusTemp,
            this::obtenerSimboloTemp
        );
    }

    private JPanel crearPanelPresion() {
        return crearPanelConversor(
            "Conversor Universal de Presión",
            "Ingrese un valor y obtenga las equivalencias en todas las unidades",
            UNIDADES_PRESION,
            this::aPascal,
            this::desdePascal,
            this::obtenerSimboloPresion
        );
    }

    private JPanel crearPanelConversor(String titulo, String subtitulo,
                                      String[] unidades,
                                      ConvertidorABase convertirABase,
                                      ConvertidorDesdeBase convertirDesdeBase,
                                      ObtenedorSimbolo obtenerSimbolo) {

        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(new Color(240, 248, 255));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Título
        JLabel lblTitulo = new JLabel(titulo, SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 20));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        panel.add(lblTitulo, gbc);

        // Subtítulo
        JLabel lblSubtitulo = new JLabel(subtitulo, SwingConstants.CENTER);
        lblSubtitulo.setFont(new Font("Arial", Font.ITALIC, 12));
        lblSubtitulo.setForeground(Color.GRAY);
        gbc.gridy = 1;
        panel.add(lblSubtitulo, gbc);

        // Selección de unidad
        JLabel lblSeleccion = new JLabel("Unidad de origen:", SwingConstants.RIGHT);
        lblSeleccion.setFont(new Font("Arial", Font.PLAIN, 14));
        gbc.gridy = 2;
        gbc.gridwidth = 1;
        panel.add(lblSeleccion, gbc);

        JComboBox<String> comboUnidad = new JComboBox<>(unidades);
        comboUnidad.setFont(new Font("Arial", Font.PLAIN, 14));
        gbc.gridx = 1;
        panel.add(comboUnidad, gbc);

        // Campo de entrada con símbolo de unidad
        JLabel lblSimbolo = new JLabel(obtenerSimbolo.apply((String) comboUnidad.getSelectedItem()), SwingConstants.RIGHT);
        lblSimbolo.setFont(new Font("Arial", Font.BOLD, 18));
        lblSimbolo.setPreferredSize(new Dimension(60, 30));

        JTextField campoEntrada = new JTextField(18);
        campoEntrada.setFont(new Font("Arial", Font.PLAIN, 18));
        campoEntrada.setHorizontalAlignment(JTextField.RIGHT);

        JPanel panelEntrada = new JPanel(new BorderLayout(8, 0));
        panelEntrada.add(lblSimbolo, BorderLayout.WEST);
        panelEntrada.add(campoEntrada, BorderLayout.CENTER);

        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.gridwidth = 2;
        panel.add(panelEntrada, gbc);

        // Botones
        JButton btnConvertir = new JButton("Convertir");
        btnConvertir.setFont(new Font("Arial", Font.BOLD, 14));
        JButton btnLimpiar = new JButton("Limpiar");
        btnLimpiar.setFont(new Font("Arial", Font.PLAIN, 14));

        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 0));
        panelBotones.add(btnConvertir);
        panelBotones.add(btnLimpiar);

        gbc.gridy = 4;
        panel.add(panelBotones, gbc);

        // Panel de resultados
        JPanel panelResultados = new JPanel();
        panelResultados.setLayout(new GridLayout(0, 1, 10, 12));
        panelResultados.setBackground(new Color(240, 248, 255));

        JLabel lblInicial = new JLabel(
            "<html><div style='text-align: center; color: gray;'>Los resultados aparecerán aquí tras la conversión</div></html>",
            SwingConstants.CENTER);
        lblInicial.setFont(new Font("Arial", Font.PLAIN, 14));
        panelResultados.add(lblInicial);

        JScrollPane scroll = new JScrollPane(panelResultados);
        scroll.setPreferredSize(new Dimension(500, 220));
        scroll.setBorder(null);

        gbc.gridy = 5;
        panel.add(scroll, gbc);

        // Eventos
        comboUnidad.addActionListener(e -> lblSimbolo.setText(obtenerSimbolo.apply((String) comboUnidad.getSelectedItem())));

        btnConvertir.addActionListener(e -> realizarConversion(panelResultados, campoEntrada, comboUnidad, unidades,
                                                                convertirABase, convertirDesdeBase, obtenerSimbolo, nf));

        btnLimpiar.addActionListener(e -> {
            campoEntrada.setText("");
            campoEntrada.setBackground(Color.WHITE);
            panelResultados.removeAll();
            panelResultados.add(lblInicial);
            panelResultados.revalidate();
            panelResultados.repaint();
            campoEntrada.requestFocusInWindow();
        });

        campoEntrada.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                    realizarConversion(panelResultados, campoEntrada, comboUnidad, unidades,
                                        convertirABase, convertirDesdeBase, obtenerSimbolo, nf);
                }
            }
        });

        return panel;
    }

    private void realizarConversion(JPanel panelResultados, JTextField campoEntrada, JComboBox<String> comboUnidad,
                                    String[] unidades, ConvertidorABase aBase, ConvertidorDesdeBase desdeBase,
                                    ObtenedorSimbolo simbolo, NumberFormat nf) {
        try {
            String texto = campoEntrada.getText().trim();
            if (texto.isEmpty()) throw new NumberFormatException();

            double valor = Double.parseDouble(texto);
            String unidadOrigen = (String) comboUnidad.getSelectedItem();

            double valorBase = aBase.convertir(valor, unidadOrigen);

            panelResultados.removeAll();
            panelResultados.setLayout(new GridLayout(0, 1, 10, 12));

            for (String unidadDestino : unidades) {
                if (!unidadDestino.equals(unidadOrigen)) {
                    double resultado = desdeBase.convertir(valorBase, unidadDestino);
                    JLabel lbl = new JLabel(
                        "<html><div style='text-align: center; font-size: 16px;'><b>" +
                        nf.format(resultado) + "</b> " + simbolo.apply(unidadDestino) +
                        "  →  " + unidadDestino + "</div></html>",
                        SwingConstants.CENTER);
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

    // Interfaces funcionales para reutilización
    @FunctionalInterface
    private interface ConvertidorABase {
        double convertir(double valor, String unidadOrigen);
    }

    @FunctionalInterface
    private interface ConvertidorDesdeBase {
        double convertir(double valorBase, String unidadDestino);
    }

    @FunctionalInterface
    private interface ObtenedorSimbolo {
        String apply(String unidad);
    }

    // ---------- Temperatura ----------
    private double aCelsiusTemp(double valor, String unidad) {
        return switch (unidad) {
            case "Celsius" -> valor;
            case "Fahrenheit" -> (valor - 32) * 5.0 / 9.0;
            case "Kelvin" -> valor - 273.15;
            case "Rankine" -> (valor - 491.67) * 5.0 / 9.0;
            default -> valor;
        };
    }

    private double desdeCelsiusTemp(double celsius, String unidad) {
        return switch (unidad) {
            case "Celsius" -> celsius;
            case "Fahrenheit" -> celsius * 9.0 / 5.0 + 32;
            case "Kelvin" -> celsius + 273.15;
            case "Rankine" -> (celsius + 273.15) * 9.0 / 5.0;
            default -> celsius;
        };
    }

    private String obtenerSimboloTemp(String unidad) {
        return switch (unidad) {
            case "Celsius" -> "°C";
            case "Fahrenheit" -> "°F";
            case "Kelvin" -> "K";
            case "Rankine" -> "°R";
            default -> "";
        };
    }

    // ---------- Presión ----------
    private double aPascal(double valor, String unidad) {
        return switch (unidad) {
            case "Pascal (Pa)" -> valor;
            case "Kilopascal (kPa)" -> valor * 1000;
            case "Bar" -> valor * 100000;
            case "Atmósfera (atm)" -> valor * 101325;
            case "Torr (mmHg)" -> valor * 133.322368;
            case "Psi" -> valor * 6894.75729;
            default -> valor;
        };
    }

    private double desdePascal(double pascal, String unidad) {
        return switch (unidad) {
            case "Pascal (Pa)" -> pascal;
            case "Kilopascal (kPa)" -> pascal / 1000;
            case "Bar" -> pascal / 100000;
            case "Atmósfera (atm)" -> pascal / 101325;
            case "Torr (mmHg)" -> pascal / 133.322368;
            case "Psi" -> pascal / 6894.75729;
            default -> pascal;
        };
    }

    private String obtenerSimboloPresion(String unidad) {
        return switch (unidad) {
            case "Pascal (Pa)" -> "Pa";
            case "Kilopascal (kPa)" -> "kPa";
            case "Bar" -> "bar";
            case "Atmósfera (atm)" -> "atm";
            case "Torr (mmHg)" -> "Torr";
            case "Psi" -> "psi";
            default -> "";
        };
    }
}