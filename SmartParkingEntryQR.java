import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.time.*;
import java.util.HashMap;
import java.awt.image.BufferedImage;
import javax.imageio.ImageIO;
import java.net.URL;
import java.net.URLEncoder;
import java.io.IOException;
import java.text.DecimalFormat;

public class SmartParkingEntryQR extends JFrame {

    // --- parking record ---
    static class ParkingRecord {
        String vehicle;
        LocalDateTime entryTime;
        ParkingRecord(String v, LocalDateTime t) { vehicle = v; entryTime = t; }
    }

    // --- UI + state ---
    private final JTextField entryField = new JTextField();
    private final JTextField exitField = new JTextField();
    private final JTextArea output = new JTextArea();
    private final JLabel qrLabel = new JLabel();
    private final HashMap<String, ParkingRecord> active = new HashMap<>();
    private final int totalSlots = 50;

    // rate per hour
    private final double ratePerHour = 20.0;

    public SmartParkingEntryQR() {
        super("Smart Parking – Entry QR Only");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(620, 800);
        setLayout(null);

        JLabel title = new JLabel("Smart Parking System — Entry QR Only", SwingConstants.CENTER);
        title.setFont(new Font("SansSerif", Font.BOLD, 18));
        title.setBounds(20, 10, 560, 36);
        add(title);

        // Entry controls
        JLabel l1 = new JLabel("Vehicle No (Entry):");
        l1.setBounds(30, 60, 150, 24);
        add(l1);

        entryField.setBounds(180, 60, 200, 24);
        add(entryField);

        JButton entryBtn = new JButton("Generate Entry QR");
        entryBtn.setBounds(400, 60, 160, 24);
        add(entryBtn);

        // Exit controls
        JLabel l2 = new JLabel("Vehicle No (Exit):");
        l2.setBounds(30, 100, 150, 24);
        add(l2);

        exitField.setBounds(180, 100, 200, 24);
        add(exitField);

        JButton exitBtn = new JButton("Process Exit (No QR)");
        exitBtn.setBounds(400, 100, 160, 24);
        add(exitBtn);

        // Output log
        output.setEditable(false);
        JScrollPane sp = new JScrollPane(output);
        sp.setBounds(30, 140, 560, 260);
        add(sp);

        // QR display area
        JPanel qrPanel = new JPanel(null);
        qrPanel.setBorder(BorderFactory.createTitledBorder("Entry QR Code"));
        qrPanel.setBounds(120, 420, 380, 320);
        add(qrPanel);

        qrLabel.setBounds(40, 20, 300, 300);
        qrPanel.add(qrLabel);

        // Buttons
        JButton clearBtn = new JButton("Clear QR");
        clearBtn.setBounds(30, 740, 120, 24);
        add(clearBtn);

        // Action listeners
        entryBtn.addActionListener(e -> doEntry());
        exitBtn.addActionListener(e -> doExit());
        clearBtn.addActionListener(e -> { qrLabel.setIcon(null); output.append("Cleared QR.\n"); });

        // initial hint
        output.append("System ready. QR will be generated on ENTRY only.\n");
        output.append("Exit will calculate fee ONLY (no QR).\n\n");
    }

    // --- handle vehicle entry (QR generated here) ---
    private void doEntry() {
        String v = entryField.getText().trim();

        if (v.isEmpty()) { output.append("❌ Enter vehicle number.\n"); return; }
        if (active.size() >= totalSlots) { output.append("❌ Parking full.\n"); return; }
        if (active.containsKey(v)) { output.append("⚠ Vehicle already inside.\n"); return; }

        LocalDateTime now = LocalDateTime.now();
        active.put(v, new ParkingRecord(v, now));

        output.append("✅ Entry recorded → " + v + "\n");
        output.append("   Time: " + now + "\n");

        // QR content
        try {
            String data = "Vehicle: " + v + "\nEntry: " + now.toString();
            String encoded = URLEncoder.encode(data, "UTF-8");

            String url = "https://api.qrserver.com/v1/create-qr-code/?size=300x300&data=" + encoded;

            BufferedImage img = ImageIO.read(new URL(url));
            if (img == null) throw new IOException("Failed to load QR image");

            Image scaled = img.getScaledInstance(qrLabel.getWidth(), qrLabel.getHeight(), Image.SCALE_SMOOTH);
            qrLabel.setIcon(new ImageIcon(scaled));

            output.append("📷 Entry QR generated.\n\n");

        } catch (Exception ex) {
            output.append("❌ QR generation failed: " + ex.getMessage() + "\n");
        }

        entryField.setText("");
    }

    // --- handle vehicle exit (NO QR) ---
    private void doExit() {
        String v = exitField.getText().trim();
        if (v.isEmpty()) { output.append("❌ Enter vehicle number.\n"); return; }
        if (!active.containsKey(v)) { output.append("❌ Vehicle not found.\n"); return; }

        ParkingRecord r = active.get(v);
        LocalDateTime now = LocalDateTime.now();

        long minutes = Duration.between(r.entryTime, now).toMinutes();
        long hours = Math.max(1, (minutes + 59) / 60);
        double amount = hours * ratePerHour;

        DecimalFormat df = new DecimalFormat("#.00");
        String amt = df.format(amount);

        active.remove(v);

        output.append("🟢 EXIT PROCESSED:\n");
        output.append("   Vehicle: " + v + "\n");
        output.append("   Entry:   " + r.entryTime + "\n");
        output.append("   Exit:    " + now + "\n");
        output.append("   Time:    " + minutes + " minutes → " + hours + " hour(s)\n");
        output.append("   Fee:     ₹" + amt + "\n\n");

        exitField.setText("");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            SmartParkingEntryQR app = new SmartParkingEntryQR();
            app.setVisible(true);
        });
    }
}
