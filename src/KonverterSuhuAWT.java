import java.awt.*;
import java.awt.event.*;

/**
 * Aplikasi Konverter Suhu menggunakan AWT (Abstract Window Toolkit)
 * 
 * AWT menggunakan komponen native OS → tampilan mengikuti style sistem operasi
 * Komponen: Frame, Panel, Label, TextField, Button, Choice
 */
public class KonverterSuhuAWT extends Frame implements ActionListener {

    // Komponen AWT
    private Label lblJudul;
    private Label lblInput, lblOutput, lblDari, lblKe;
    private TextField tfInput, tfOutput;
    private Choice cbDari, cbKe;
    private Button btnKonversi, btnReset;
    private Label lblHasil;

    private String[] satuanSuhu = {"Celsius (°C)", "Fahrenheit (°F)", "Kelvin (K)", "Reamur (°R)"};

    public KonverterSuhuAWT() {
        // Setup Frame (window utama AWT)
        setTitle("Konverter Suhu - AWT");
        setSize(420, 380);
        setBackground(new Color(220, 220, 220)); // abu-abu default AWT
        setLayout(new BorderLayout());
        setLocationRelativeTo(null);
        setResizable(false);

        // ── PANEL JUDUL ──────────────────────────────────────
        Panel panelJudul = new Panel();
        panelJudul.setBackground(new Color(0, 120, 215)); // biru Windows
        lblJudul = new Label("KONVERTER SUHU", Label.CENTER);
        lblJudul.setFont(new Font("Dialog", Font.BOLD, 18));
        lblJudul.setForeground(Color.WHITE);
        panelJudul.add(lblJudul);

        Label lblSub = new Label("Menggunakan Java AWT", Label.CENTER);
        lblSub.setFont(new Font("Dialog", Font.ITALIC, 11));
        lblSub.setForeground(new Color(200, 230, 255));
        panelJudul.setLayout(new GridLayout(2, 1));
        panelJudul.add(lblSub);

        // ── PANEL UTAMA ───────────────────────────────────────
        Panel panelUtama = new Panel(new GridBagLayout());
        panelUtama.setBackground(new Color(235, 235, 235));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 10, 8, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Baris 1: Label "Dari"
        gbc.gridx = 0; gbc.gridy = 0; gbc.weightx = 0.3;
        lblDari = new Label("Dari :");
        lblDari.setFont(new Font("Dialog", Font.BOLD, 12));
        panelUtama.add(lblDari, gbc);

        // Choice "Dari"
        gbc.gridx = 1; gbc.gridy = 0; gbc.weightx = 0.7;
        cbDari = new Choice();
        for (String s : satuanSuhu) cbDari.add(s);
        cbDari.setFont(new Font("Dialog", Font.PLAIN, 12));
        panelUtama.add(cbDari, gbc);

        // Baris 2: Label "Ke"
        gbc.gridx = 0; gbc.gridy = 1;
        lblKe = new Label("Ke :");
        lblKe.setFont(new Font("Dialog", Font.BOLD, 12));
        panelUtama.add(lblKe, gbc);

        // Choice "Ke"
        gbc.gridx = 1; gbc.gridy = 1;
        cbKe = new Choice();
        for (String s : satuanSuhu) cbKe.add(s);
        cbKe.select(1); // default Fahrenheit
        cbKe.setFont(new Font("Dialog", Font.PLAIN, 12));
        panelUtama.add(cbKe, gbc);

        // Baris 3: Input suhu
        gbc.gridx = 0; gbc.gridy = 2;
        lblInput = new Label("Nilai :");
        lblInput.setFont(new Font("Dialog", Font.BOLD, 12));
        panelUtama.add(lblInput, gbc);

        gbc.gridx = 1; gbc.gridy = 2;
        tfInput = new TextField("0");
        tfInput.setFont(new Font("Dialog", Font.PLAIN, 13));
        panelUtama.add(tfInput, gbc);

        // Baris 4: Output suhu
        gbc.gridx = 0; gbc.gridy = 3;
        lblOutput = new Label("Hasil :");
        lblOutput.setFont(new Font("Dialog", Font.BOLD, 12));
        panelUtama.add(lblOutput, gbc);

        gbc.gridx = 1; gbc.gridy = 3;
        tfOutput = new TextField("0");
        tfOutput.setFont(new Font("Dialog", Font.PLAIN, 13));
        tfOutput.setEditable(false);
        tfOutput.setBackground(new Color(200, 255, 200));
        panelUtama.add(tfOutput, gbc);

        // Baris 5: Tombol
        gbc.gridx = 0; gbc.gridy = 4;
        btnKonversi = new Button("KONVERSI");
        btnKonversi.setFont(new Font("Dialog", Font.BOLD, 12));
        btnKonversi.setBackground(new Color(0, 120, 215));
        btnKonversi.setForeground(Color.WHITE);
        btnKonversi.addActionListener(this);
        panelUtama.add(btnKonversi, gbc);

        gbc.gridx = 1; gbc.gridy = 4;
        btnReset = new Button("RESET");
        btnReset.setFont(new Font("Dialog", Font.BOLD, 12));
        btnReset.setBackground(new Color(180, 30, 30));
        btnReset.setForeground(Color.WHITE);
        btnReset.addActionListener(this);
        panelUtama.add(btnReset, gbc);

        // ── PANEL BAWAH (info AWT) ────────────────────────────
        Panel panelBawah = new Panel();
        panelBawah.setBackground(new Color(200, 200, 200));
        lblHasil = new Label("ℹ AWT: Komponen native OS, tampilan tergantung sistem", Label.CENTER);
        lblHasil.setFont(new Font("Dialog", Font.ITALIC, 10));
        lblHasil.setForeground(new Color(80, 80, 80));
        panelBawah.add(lblHasil);

        // Rakit semua panel
        add(panelJudul, BorderLayout.NORTH);
        add(panelUtama, BorderLayout.CENTER);
        add(panelBawah, BorderLayout.SOUTH);

        // Tombol close window
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                dispose();
            }
        });
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnKonversi) {
            konversi();
        } else if (e.getSource() == btnReset) {
            tfInput.setText("0");
            tfOutput.setText("0");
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
                case 0: celsius = input; break;                    // dari Celsius
                case 1: celsius = (input - 32) * 5 / 9; break;    // dari Fahrenheit
                case 2: celsius = input - 273.15; break;           // dari Kelvin
                case 3: celsius = input * 5 / 4; break;            // dari Reamur
                default: celsius = input;
            }

            // Konversi dari Celsius ke satuan tujuan
            double hasil;
            switch (ke) {
                case 0: hasil = celsius; break;                    // ke Celsius
                case 1: hasil = celsius * 9 / 5 + 32; break;      // ke Fahrenheit
                case 2: hasil = celsius + 273.15; break;           // ke Kelvin
                case 3: hasil = celsius * 4 / 5; break;            // ke Reamur
                default: hasil = celsius;
            }

            tfOutput.setText(String.format("%.4f", hasil));

        } catch (NumberFormatException ex) {
            tfOutput.setText("ERROR: Input tidak valid!");
        }
    }

    public static void main(String[] args) {
        KonverterSuhuAWT app = new KonverterSuhuAWT();
        app.setVisible(true);
    }
}