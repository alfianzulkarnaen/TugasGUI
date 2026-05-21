import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.*;

/**
 * Aplikasi Konverter Suhu menggunakan Swing
 * 
 * Swing adalah library GUI Java yang lebih modern dari AWT.
 * Komponen Swing (JFrame, JPanel, JLabel, JTextField, JButton, JComboBox)
 * digambar sendiri oleh Java (lightweight) → tampilan konsisten di semua OS
 * dan bisa di-custom secara bebas (Look and Feel).
 */
public class KonverterSuhuSwing extends JFrame implements ActionListener {

    // Komponen Swing (perhatikan prefix "J" di setiap komponen)
    private JLabel lblJudul, lblSub;
    private JLabel lblDari, lblKe, lblInput, lblOutput;
    private JTextField tfInput, tfOutput;
    private JComboBox<String> cbDari, cbKe;
    private JButton btnKonversi, btnReset;
    private JLabel lblInfo;
    private JPanel panelKartu;

    private String[] satuanSuhu = {"Celsius (°C)", "Fahrenheit (°F)", "Kelvin (K)", "Reamur (°R)"};

    // Palet warna (custom — tidak terikat native OS)
    private final Color PRIMARY    = new Color(41, 128, 185);
    private final Color ACCENT     = new Color(39, 174, 96);
    private final Color DANGER     = new Color(192, 57, 43);
    private final Color BG_DARK    = new Color(44, 62, 80);
    private final Color BG_PANEL   = new Color(52, 73, 94);
    private final Color BG_INPUT   = new Color(236, 240, 241);
    private final Color TEXT_LIGHT = new Color(236, 240, 241);
    private final Color TEXT_MUTED = new Color(149, 165, 166);

    public KonverterSuhuSwing() {
        // Setup JFrame
        setTitle("Konverter Suhu - Swing");
        setSize(460, 430);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
        getContentPane().setBackground(BG_DARK);
        setLayout(new BorderLayout());

        // ── PANEL HEADER ──────────────────────────────────────
        JPanel panelHeader = new JPanel(new GridLayout(2, 1, 0, 4));
        panelHeader.setBackground(PRIMARY);
        panelHeader.setBorder(new EmptyBorder(18, 20, 18, 20));

        lblJudul = new JLabel("🌡  KONVERTER SUHU", SwingConstants.CENTER);
        lblJudul.setFont(new Font("Segoe UI", Font.BOLD, 22));
        lblJudul.setForeground(Color.WHITE);

        lblSub = new JLabel("Menggunakan Java Swing", SwingConstants.CENTER);
        lblSub.setFont(new Font("Segoe UI", Font.ITALIC, 12));
        lblSub.setForeground(new Color(200, 230, 255));

        panelHeader.add(lblJudul);
        panelHeader.add(lblSub);

        // ── PANEL KARTU (konten utama) ────────────────────────
        panelKartu = new JPanel(new GridBagLayout());
        panelKartu.setBackground(BG_PANEL);
        panelKartu.setBorder(new CompoundBorder(
            new EmptyBorder(15, 20, 15, 20),
            new CompoundBorder(
                BorderFactory.createLineBorder(new Color(68, 95, 118), 1),
                new EmptyBorder(20, 25, 20, 25)
            )
        ));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(8, 8, 8, 8);

        // Baris 0: Label "Dari"
        gbc.gridx = 0; gbc.gridy = 0; gbc.weightx = 0.3;
        lblDari = buatLabel("Dari :");
        panelKartu.add(lblDari, gbc);

        gbc.gridx = 1; gbc.gridy = 0; gbc.weightx = 0.7;
        cbDari = new JComboBox<>(satuanSuhu);
        styleComboBox(cbDari);
        panelKartu.add(cbDari, gbc);

        // Baris 1: Label "Ke"
        gbc.gridx = 0; gbc.gridy = 1;
        lblKe = buatLabel("Ke :");
        panelKartu.add(lblKe, gbc);

        gbc.gridx = 1; gbc.gridy = 1;
        cbKe = new JComboBox<>(satuanSuhu);
        cbKe.setSelectedIndex(1);
        styleComboBox(cbKe);
        panelKartu.add(cbKe, gbc);

        // Separator visual
        gbc.gridx = 0; gbc.gridy = 2; gbc.gridwidth = 2;
        JSeparator sep = new JSeparator();
        sep.setForeground(new Color(80, 110, 130));
        sep.setBackground(new Color(80, 110, 130));
        panelKartu.add(sep, gbc);
        gbc.gridwidth = 1;

        // Baris 3: Input nilai
        gbc.gridx = 0; gbc.gridy = 3;
        lblInput = buatLabel("Nilai :");
        panelKartu.add(lblInput, gbc);

        gbc.gridx = 1; gbc.gridy = 3;
        tfInput = buatTextField("0", false);
        panelKartu.add(tfInput, gbc);

        // Baris 4: Output nilai
        gbc.gridx = 0; gbc.gridy = 4;
        lblOutput = buatLabel("Hasil :");
        panelKartu.add(lblOutput, gbc);

        gbc.gridx = 1; gbc.gridy = 4;
        tfOutput = buatTextField("—", true);
        tfOutput.setBackground(new Color(30, 60, 50));
        tfOutput.setForeground(new Color(80, 255, 140));
        tfOutput.setFont(new Font("Segoe UI", Font.BOLD, 15));
        panelKartu.add(tfOutput, gbc);

        // Baris 5: Tombol-tombol
        JPanel panelBtn = new JPanel(new GridLayout(1, 2, 12, 0));
        panelBtn.setOpaque(false);

        btnKonversi = buatTombol("⟶  KONVERSI", ACCENT);
        btnReset    = buatTombol("✕  RESET", DANGER);

        btnKonversi.addActionListener(this);
        btnReset.addActionListener(this);

        panelBtn.add(btnKonversi);
        panelBtn.add(btnReset);

        gbc.gridx = 0; gbc.gridy = 5; gbc.gridwidth = 2;
        gbc.insets = new Insets(16, 8, 0, 8);
        panelKartu.add(panelBtn, gbc);

        // ── PANEL FOOTER ──────────────────────────────────────
        JPanel panelFooter = new JPanel();
        panelFooter.setBackground(new Color(36, 50, 62));
        panelFooter.setBorder(new EmptyBorder(8, 10, 8, 10));
        lblInfo = new JLabel("ℹ Swing: Komponen lightweight, tampilan konsisten lintas OS & bisa dikustomisasi");
        lblInfo.setFont(new Font("Segoe UI", Font.ITALIC, 10));
        lblInfo.setForeground(TEXT_MUTED);
        lblInfo.setHorizontalAlignment(SwingConstants.CENTER);
        panelFooter.add(lblInfo);

        // Rakit semua
        add(panelHeader, BorderLayout.NORTH);
        add(panelKartu, BorderLayout.CENTER);
        add(panelFooter, BorderLayout.SOUTH);
    }

    // ─── Helper: buat label bergaya ──────────────────────────
    private JLabel buatLabel(String teks) {
        JLabel lbl = new JLabel(teks);
        lbl.setFont(new Font("Segoe UI", Font.BOLD, 13));
        lbl.setForeground(TEXT_LIGHT);
        return lbl;
    }

    // ─── Helper: buat text field bergaya ─────────────────────
    private JTextField buatTextField(String nilai, boolean readOnly) {
        JTextField tf = new JTextField(nilai);
        tf.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        tf.setBackground(BG_INPUT);
        tf.setForeground(new Color(30, 40, 50));
        tf.setBorder(new CompoundBorder(
            BorderFactory.createLineBorder(new Color(100, 140, 170), 1),
            new EmptyBorder(5, 8, 5, 8)
        ));
        tf.setEditable(!readOnly);
        if (readOnly) tf.setCursor(Cursor.getDefaultCursor());
        return tf;
    }

    // ─── Helper: buat tombol bergaya ─────────────────────────
    private JButton buatTombol(String teks, Color warna) {
        JButton btn = new JButton(teks);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btn.setBackground(warna);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.setOpaque(true);

        // Efek hover (fitur khas Swing)
        btn.addMouseListener(new MouseAdapter() {
            Color warnaAsli = warna;
            public void mouseEntered(MouseEvent e) {
                btn.setBackground(warnaAsli.brighter());
            }
            public void mouseExited(MouseEvent e) {
                btn.setBackground(warnaAsli);
            }
        });
        return btn;
    }

    // ─── Helper: style ComboBox ───────────────────────────────
    private void styleComboBox(JComboBox<String> cb) {
        cb.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        cb.setBackground(BG_INPUT);
        cb.setForeground(new Color(30, 40, 50));
        cb.setBorder(BorderFactory.createLineBorder(new Color(100, 140, 170), 1));
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnKonversi) {
            konversi();
        } else if (e.getSource() == btnReset) {
            tfInput.setText("0");
            tfOutput.setText("—");
            cbDari.setSelectedIndex(0);
            cbKe.setSelectedIndex(1);
        }
    }

    private void konversi() {
        try {
            double input = Double.parseDouble(tfInput.getText().trim());
            int dari = cbDari.getSelectedIndex();
            int ke   = cbKe.getSelectedIndex();

            // Konversi ke Celsius dulu (sebagai perantara)
            double celsius;
            switch (dari) {
                case 0: celsius = input; break;
                case 1: celsius = (input - 32) * 5.0 / 9; break;
                case 2: celsius = input - 273.15; break;
                case 3: celsius = input * 5.0 / 4; break;
                default: celsius = input;
            }

            // Konversi dari Celsius ke tujuan
            double hasil;
            switch (ke) {
                case 0: hasil = celsius; break;
                case 1: hasil = celsius * 9.0 / 5 + 32; break;
                case 2: hasil = celsius + 273.15; break;
                case 3: hasil = celsius * 4.0 / 5; break;
                default: hasil = celsius;
            }

            tfOutput.setText(String.format("%.4f", hasil));

            // Swing mendukung dialog popup yang lebih kaya
            String satuanDari = (String) cbDari.getSelectedItem();
            String satuanKe   = (String) cbKe.getSelectedItem();
            String pesan = String.format(
                "<html><b>%.2f %s</b><br>= <font color='green'><b>%.4f %s</b></font></html>",
                input, satuanDari.split(" ")[0],
                hasil, satuanKe.split(" ")[0]
            );
            JOptionPane.showMessageDialog(this, pesan,
                "Hasil Konversi", JOptionPane.INFORMATION_MESSAGE);

        } catch (NumberFormatException ex) {
            // Swing punya dialog error yang lebih bagus dari AWT
            JOptionPane.showMessageDialog(this,
                "Input tidak valid!\nMasukkan angka yang benar.",
                "Error Input", JOptionPane.ERROR_MESSAGE);
            tfOutput.setText("ERROR");
        }
    }

    public static void main(String[] args) {
        // SwingUtilities.invokeLater → best practice Swing (thread-safe UI)
        SwingUtilities.invokeLater(() -> {
            try {
                // Bisa ganti Look and Feel! (fitur khas Swing)
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception e) {
                e.printStackTrace();
            }
            new KonverterSuhuSwing().setVisible(true);
        });
    }
}
