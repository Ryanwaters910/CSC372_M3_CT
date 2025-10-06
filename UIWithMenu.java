import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Random;

public class UIWithMenu extends JFrame {
    private final JTextArea textArea = new JTextArea(8, 40);
    private final JPanel canvas = new JPanel();
    private final JMenuItem greenItem = new JMenuItem("Set Random Green");
    private Float initialGreenHue = null;
    private final Random rng = new Random();

    public UIWithMenu() {
        super("Module 3 — Menu UI (Option #1: Green)");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        textArea.setLineWrap(true);
        textArea.setWrapStyleWord(true);
        JScrollPane scroll = new JScrollPane(textArea);

        canvas.setPreferredSize(new Dimension(520, 220));
        canvas.setLayout(new BorderLayout());
        canvas.add(scroll, BorderLayout.CENTER);

        JMenuBar bar = new JMenuBar();
        JMenu menu = new JMenu("Actions");

        JMenuItem stampItem = new JMenuItem("Insert Date & Time");
        stampItem.addActionListener((ActionEvent e) -> {
            String stamp = LocalDateTime.now()
                    .format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
            textArea.append("Timestamp: " + stamp + System.lineSeparator());
        });

        JMenuItem saveItem = new JMenuItem("Save TextBox to log.txt");
        saveItem.addActionListener((ActionEvent e) -> {
            try {
                Files.writeString(Path.of("log.txt"), textArea.getText());
                JOptionPane.showMessageDialog(this, "Wrote text to log.txt");
            } catch (IOException ex) {
                JOptionPane.showMessageDialog(this, "Error writing file: " + ex.getMessage(),
                        "I/O Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        greenItem.addActionListener((ActionEvent e) -> {
            if (initialGreenHue == null) {
                float hue = 0.33f + (rng.nextFloat() - 0.5f) * 0.20f;
                initialGreenHue = Math.max(0f, Math.min(1f, hue));
                int deg = Math.round(initialGreenHue * 360f);
                greenItem.setText("Set Random Green (h=" + deg + "°)");
                textArea.append("Initial green hue this run: " + deg + "°" + System.lineSeparator());
            }
            Color c = Color.getHSBColor(initialGreenHue, 0.55f, 0.95f);
            canvas.setBackground(c);
            canvas.repaint();
        });

        JMenuItem exitItem = new JMenuItem("Exit");
        exitItem.addActionListener((ActionEvent e) -> System.exit(0));

        menu.add(stampItem);
        menu.add(saveItem);
        menu.add(greenItem);
        menu.add(exitItem);
        bar.add(menu);

        setJMenuBar(bar);
        setContentPane(canvas);
        pack();
        setLocationRelativeTo(null);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new UIWithMenu().setVisible(true));
    }
}