import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class BiodataMahasiswa extends JFrame {
    
    // Deklarasi Komponen GUI
    private JTextField txtNim, txtNama, txtProdi;
    private JButton btnTampilkan, btnReset;
    private JTextArea txtOutput;

    public BiodataMahasiswa() {
        // Pengaturan dasar Frame (Jendela Aplikasi)
        super("Aplikasi Biodata Mahasiswa");
        setSize(400, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // Agar window muncul di tengah layar
        setLayout(new BorderLayout(10, 10));

        // ==========================================
        // 1. PANEL INPUT DATA
        // ==========================================
        // Menggunakan GridLayout (3 baris, 2 kolom) untuk merapikan Label dan TextField
        JPanel panelInput = new JPanel(new GridLayout(3, 2, 10, 10));
        panelInput.setBorder(BorderFactory.createTitledBorder("Input Data"));

        panelInput.add(new JLabel("NIM"));
        txtNim = new JTextField();
        panelInput.add(txtNim);

        panelInput.add(new JLabel("Nama"));
        txtNama = new JTextField();
        panelInput.add(txtNama);

        panelInput.add(new JLabel("Program Studi"));
        txtProdi = new JTextField();
        panelInput.add(txtProdi);

        // ==========================================
        // 2. PANEL TOMBOL (BUTTON)
        // ==========================================
        // Menggunakan FlowLayout agar tombol berdampingan di tengah
        JPanel panelButton = new JPanel(new FlowLayout());
        btnTampilkan = new JButton("Tampilkan");
        btnReset = new JButton("Reset");
        
        panelButton.add(btnTampilkan);
        panelButton.add(btnReset);

        // Menggabungkan Panel Input dan Tombol di bagian atas (North)
        JPanel panelTop = new JPanel(new BorderLayout());
        panelTop.add(panelInput, BorderLayout.CENTER);
        panelTop.add(panelButton, BorderLayout.SOUTH);

        // ==========================================
        // 3. PANEL OUTPUT
        // ==========================================
        JPanel panelOutput = new JPanel(new BorderLayout());
        panelOutput.setBorder(BorderFactory.createTitledBorder("Output"));
        
        txtOutput = new JTextArea(10, 30);
        txtOutput.setEditable(false); // Agar text area tidak bisa diketik manual
        JScrollPane scrollPane = new JScrollPane(txtOutput); // Menambahkan scrollbar jika teks panjang
        panelOutput.add(scrollPane, BorderLayout.CENTER);

        // Memasukkan semua panel ke dalam Frame utama
        add(panelTop, BorderLayout.NORTH);
        add(panelOutput, BorderLayout.CENTER);

        // ==========================================
        // 4. EVENT HANDLING (Fungsi Tombol)
        // ==========================================
        
        // Aksi untuk tombol "Tampilkan"
        btnTampilkan.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Mengambil teks dari TextField
                String nim = txtNim.getText();
                String nama = txtNama.getText();
                String prodi = txtProdi.getText();

                // Menyusun format teks output
                String hasil = "===== BIODATA MAHASISWA =====\n" +
                               "NIM\t\t: " + nim + "\n" +
                               "Nama\t\t: " + nama + "\n" +
                               "Program Studi\t: " + prodi + "\n";
                
                // Menampilkan ke TextArea
                txtOutput.setText(hasil);
            }
        });

        // Aksi untuk tombol "Reset"
        btnReset.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Mengosongkan semua isian dan output
                txtNim.setText("");
                txtNama.setText("");
                txtProdi.setText("");
                txtOutput.setText("");
                txtNim.requestFocus(); // Mengembalikan kursor ke kolom NIM
            }
        });
    }

    // Method Main untuk menjalankan aplikasi
    public static void main(String[] args) {
        // Disarankan oleh Java untuk menjalankan GUI dalam Event Dispatch Thread
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                new BiodataMahasiswa().setVisible(true);
            }
        });
    }
}