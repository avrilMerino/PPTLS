import javax.swing.*;
import java.awt.*;
import java.util.Random;

public class PiedraPapelTijeraLagartoSpock extends JFrame {
    private Random random;
    private String[] opciones = {"Piedra", "Papel", "Tijera", "Lagarto", "Spock"};
    private int victoriasJugador = 0;
    private int victoriasPC = 0;
    private int empates = 0;

    private JLabel marcador;
    private JLabel resultadoRonda;

    public PiedraPapelTijeraLagartoSpock() {
        super("Piedra, Papel, Tijera, Lagarto, Spock");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(600, 500);
        setLocationRelativeTo(null);

        random = new Random();

//Panel principal azul
        JPanel panelPrincipal = new JPanel(new BorderLayout());
        panelPrincipal.setBackground(Color.gray);

//Panel de botones rosas arriba
        JPanel panelBotones = new JPanel(new GridLayout(1, 5, 10, 10));
        panelBotones.setBackground(Color.gray);

        for (String opcion : opciones) {
            JButton boton = new JButton(opcion);
            boton.setBackground(Color.PINK);
            boton.setForeground(Color.BLACK);
            boton.setFont(new Font("Arial", Font.BOLD, 14));
            boton.addActionListener(e -> jugar(opcion));
            panelBotones.add(boton);
        }

//Marcador grande en el centro
        marcador = new JLabel("Jugador: 0  |  PC: 0  |  Empates: 0", SwingConstants.CENTER);
        marcador.setFont(new Font("Arial", Font.BOLD, 28));
        marcador.setForeground(Color.WHITE);

//Resultado grande debajo del marcador
        resultadoRonda = new JLabel("¡Haz tu elección!", SwingConstants.CENTER);
        resultadoRonda.setFont(new Font("Arial", Font.BOLD, 22));
        resultadoRonda.setForeground(Color.black);

//Panel central que contiene marcador y resultado
        JPanel panelCentral = new JPanel(new GridLayout(2, 1));
        panelCentral.setBackground(Color.gray);
        panelCentral.add(marcador);
        panelCentral.add(resultadoRonda);

//Añadirtodo al panel principal
        panelPrincipal.add(panelBotones, BorderLayout.NORTH);
        panelPrincipal.add(panelCentral, BorderLayout.CENTER);

        add(panelPrincipal);
    }

    private void jugar(String eleccionJugador) {
        String eleccionPC = opciones[random.nextInt(opciones.length)];
        String resultado = determinarGanador(eleccionJugador, eleccionPC);

//Mostrar resultado
        resultadoRonda.setText("Tú: " + eleccionJugador + " | PC: " + eleccionPC + " → " + resultado);

//Actualizar marcador
        if (resultado.equals("¡Ganaste!")) {
            victoriasJugador++;
        } else if (resultado.equals("Perdiste")) {
            victoriasPC++;
        } else if (resultado.equals("Empate")) {
            empates++;
        }

        marcador.setText("Jugador: " + victoriasJugador + "  |  PC: " + victoriasPC + "  |  Empates: " + empates);
    }

    private String determinarGanador(String jugador, String pc) {
        if (jugador.equals(pc)) {
            return "Empate";
        }

        switch (jugador) {
            case "Piedra":
                if (pc.equals("Tijera") || pc.equals("Lagarto")) return "¡Ganaste!";
                else return "Perdiste";
            case "Papel":
                if (pc.equals("Piedra") || pc.equals("Spock")) return "¡Ganaste!";
                else return "Perdiste";
            case "Tijera":
                if (pc.equals("Papel") || pc.equals("Lagarto")) return "¡Ganaste!";
                else return "Perdiste";
            case "Lagarto":
                if (pc.equals("Spock") || pc.equals("Papel")) return "¡Ganaste!";
                else return "Perdiste";
            case "Spock":
                if (pc.equals("Tijera") || pc.equals("Piedra")) return "¡Ganaste!";
                else return "Perdiste";
        }
        return "Error";
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new PiedraPapelTijeraLagartoSpock().setVisible(true);
        });
    }
}
