// Class ini berada di package pbol.pertemuan9 sesuai struktur folder
package pbol.pertemuan9;

// Komponen Swing untuk membuat jendela, label, menu, dan dialog
import javax.swing.*;
// Border untuk padding panel dan sorotan biru pada gambar
import javax.swing.border.*;
// Kelas AWT untuk layout, warna, font, kursor, dan gambar
import java.awt.*;
// Kelas event untuk menangani mouse, jendela, dan keyboard
import java.awt.event.*;
// Kelas File untuk mengecek keberadaan file gambar
import java.io.File;

// Mewarisi JFrame agar class ini langsung menjadi jendela aplikasi
public class GaleriHewan extends JFrame {
    // Ukuran gambar disimpan sekali agar mudah dipakai ulang
    private static final int UKURAN_GAMBAR = 190;

    // Tebal border tetap agar gambar tidak bergeser saat disorot
    private static final int TEBAL_BORDER = 3;

    // Warna biru untuk efek sorotan saat hover
    private static final Color WARNA_SOROT = new Color(0, 102, 255);

    // Constructor menyusun seluruh isi jendela
    public GaleriHewan() {
        // Memberi judul jendela sesuai ketentuan
        setTitle("Galeri Hewan");
        // Mengatur ukuran jendela 750 x 480 piksel
        setSize(750, 480);
        // Menempatkan jendela di tengah layar
        setLocationRelativeTo(null);
        // Program berhenti saat tombol X ditekan
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        // BorderLayout dengan jarak 10 piksel antarkomponen
        setLayout(new BorderLayout(10, 10));

        // Menaruh panel kartu hewan di tengah jendela
        add(buatPanelKartu(), BorderLayout.CENTER);
        // Menaruh tombol sapa di bagian bawah jendela
        add(buatTombolSapa(), BorderLayout.SOUTH);
    }

    // Method untuk menyusun panel berisi tiga kartu hewan
    private JPanel buatPanelKartu() {
        // GridLayout 1 baris 3 kolom agar kartu berjajar rata
        JPanel panelKartu = new JPanel(new GridLayout(1, 3, 20, 0));
        // Latar panel dibuat putih
        panelKartu.setBackground(Color.WHITE);
        // Padding 20 piksel di setiap sisi panel
        panelKartu.setBorder(new EmptyBorder(20, 20, 20, 20));

        // Kartu Anjing ditaruh paling kiri
        panelKartu.add(buatKartuHewan("Anjing", "dog.jpg", "Guk Guk", "Halo! Ayo main lempar bola bareng aku!"));
        // Kartu Kucing ditaruh di tengah
        panelKartu.add(buatKartuHewan("Kucing", "cat.jpg", "Meow Meow", "Elus kepalaku dong, tapi jangan lama-lama ya."));
        // Kartu Hamster ditaruh paling kanan
        panelKartu.add(buatKartuHewan("Hamster", "hamster.jpg", "Ciittt Cittt", "Pipiku penuh biji bunga matahari, mau lihat?"));

        // Mengembalikan panel berisi tiga kartu
        return panelKartu;
    }

    // Satu method pembuat kartu yang dipakai ulang untuk tiap hewan
    private JPanel buatKartuHewan(String namaHewan, String namaFile, String suara, String sapaan) {
        // Kartu memakai BorderLayout: gambar di tengah, suara di bawah
        JPanel kartu = new JPanel(new BorderLayout(0, 10));
        // Latar kartu putih agar menyatu dengan panel
        kartu.setBackground(Color.WHITE);

        // Membuat label gambar dari nama file hewan
        JLabel labelGambar = buatLabelGambar(namaFile);
        // Border kosong awal agar ukuran gambar tidak berubah saat hover
        labelGambar.setBorder(new EmptyBorder(TEBAL_BORDER, TEBAL_BORDER, TEBAL_BORDER, TEBAL_BORDER));
        // Kursor berubah jadi tangan tanda gambar bisa diklik
        labelGambar.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        // Pembungkus agar gambar tetap 190x190 dan berada di tengah
        JPanel pembungkusGambar = new JPanel(new GridBagLayout());
        // Latar pembungkus dibuat putih
        pembungkusGambar.setBackground(Color.WHITE);
        // Memasukkan label gambar ke pembungkus
        pembungkusGambar.add(labelGambar);

        // Label suara hewan dengan teks rata tengah
        JLabel labelSuara = new JLabel(suara, SwingConstants.CENTER);
        // Teks suara dibuat tebal ukuran 14
        labelSuara.setFont(labelSuara.getFont().deriveFont(Font.BOLD, 14f));
        // Menyimpan warna asli teks untuk dikembalikan nanti
        Color warnaAsli = labelSuara.getForeground();

        // MouseAdapter agar cukup menulis event yang dibutuhkan
        labelGambar.addMouseListener(new MouseAdapter() {
            // Dipanggil saat kursor masuk ke gambar
            @Override
            public void mouseEntered(MouseEvent e) {
                // Memberi border biru pada gambar
                labelGambar.setBorder(new LineBorder(WARNA_SOROT, TEBAL_BORDER));
                // Teks suara ikut berubah biru
                labelSuara.setForeground(WARNA_SOROT);
                // Menambahkan tanda seru di akhir suara
                labelSuara.setText(suara + "!");
            }

            // Dipanggil saat kursor keluar dari gambar
            @Override
            public void mouseExited(MouseEvent e) {
                // Border dikembalikan ke kondisi awal tanpa warna
                labelGambar.setBorder(new EmptyBorder(TEBAL_BORDER, TEBAL_BORDER, TEBAL_BORDER, TEBAL_BORDER));
                // Warna teks dikembalikan seperti semula
                labelSuara.setForeground(warnaAsli);
                // Teks suara dikembalikan tanpa tanda seru
                labelSuara.setText(suara);
            }

            // Dipanggil saat gambar diklik
            @Override
            public void mouseClicked(MouseEvent e) {
                // Menampilkan dialog sapaan hewan yang diklik
                tampilkanSapaanHewan(namaHewan, sapaan);
            }
        });

        // Gambar ditaruh di tengah kartu
        kartu.add(pembungkusGambar, BorderLayout.CENTER);
        // Label suara ditaruh di bawah gambar
        kartu.add(labelSuara, BorderLayout.SOUTH);
        // Mengembalikan kartu yang sudah lengkap
        return kartu;
    }

    // Method untuk membuat label gambar atau teks pengganti
    private JLabel buatLabelGambar(String namaFile) {
        // Membuat label kosong untuk diisi gambar atau teks
        JLabel label = new JLabel();
        // Isi label diratakan ke tengah
        label.setHorizontalAlignment(SwingConstants.CENTER);
        // Menunjuk file gambar di folder project
        File fileGambar = new File(namaFile);

        // Gambar hanya dibaca jika filenya ada
        if (fileGambar.exists()) {
            // Membaca file gambar
            ImageIcon ikonAsli = new ImageIcon(fileGambar.getPath());
            // Memastikan gambar berhasil terbaca dan tidak rusak
            if (ikonAsli.getImageLoadStatus() == MediaTracker.COMPLETE) {
                // Mengubah ukuran gambar menjadi 190x190 tanpa dipotong
                Image gambarKecil = ikonAsli.getImage().getScaledInstance(UKURAN_GAMBAR, UKURAN_GAMBAR, Image.SCALE_SMOOTH);
                // Memasang gambar hasil resize ke label
                label.setIcon(new ImageIcon(gambarKecil));
                // Mengembalikan label berisi gambar
                return label;
            }
        }

        // Teks pengganti saat gambar tidak ditemukan
        label.setText("[" + namaFile + " tidak ditemukan]");
        // Opaque agar warna latar label terlihat
        label.setOpaque(true);
        // Latar abu-abu untuk teks pengganti
        label.setBackground(Color.LIGHT_GRAY);
        // Ukuran kotak pengganti disamakan dengan gambar
        label.setPreferredSize(new Dimension(UKURAN_GAMBAR, UKURAN_GAMBAR));
        // Mengembalikan label teks pengganti
        return label;
    }

    // Method untuk membuat tombol Sapa Mereka
    private JButton buatTombolSapa() {
        // Membuat tombol bertuliskan Sapa Mereka!
        JButton tombolSapa = new JButton("Sapa Mereka!");
        // Tulisan tombol dibuat tebal
        tombolSapa.setFont(tombolSapa.getFont().deriveFont(Font.BOLD));
        // Kursor tangan saat berada di atas tombol
        tombolSapa.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        // Saat diklik, tampilkan dialog Sapaan Terkirim
        tombolSapa.addActionListener(e -> tampilkanSapaanTerkirim());
        // Mengembalikan tombol yang sudah diatur
        return tombolSapa;
    }

    // Method dialog untuk tombol Sapa Mereka
    private void tampilkanSapaanTerkirim() {
        // Empat baris sapaan dipisah dengan \n
        String pesan = "Halo teman-teman kecil!\nAnjing: Guk Guk!\nKucing: Meow Meow!\nHamster: Ciittt Cittt!";
        // Menampilkan dialog berjudul Sapaan Terkirim
        JOptionPane.showMessageDialog(this, pesan, "Sapaan Terkirim", JOptionPane.INFORMATION_MESSAGE);
    }

    // Method dialog sapaan untuk satu hewan
    private void tampilkanSapaanHewan(String namaHewan, String sapaan) {
        // Menyusun pesan format <nama hewan> berkata: "<sapaan>"
        String pesan = namaHewan + " berkata: \"" + sapaan + "\"";
        // Menampilkan dialog berjudul Sapa <nama hewan>
        JOptionPane.showMessageDialog(this, pesan, "Sapa " + namaHewan, JOptionPane.INFORMATION_MESSAGE);
    }

    // Titik awal program dijalankan
    public static void main(String[] args) {
        // Mencoba memasang Look and Feel sistem
        try {
            // Tampilan mengikuti Look and Feel sistem operasi
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        }
        // Jika gagal, program tetap jalan dengan tampilan bawaan
        catch (Exception e) {
            // Mencatat pesan kegagalan ke konsol
            System.err.println("Look and Feel sistem gagal dipakai: " + e.getMessage());
        }

        // Menampilkan jendela lewat Event Dispatch Thread
        SwingUtilities.invokeLater(() -> new GaleriHewan().setVisible(true));
    }
}