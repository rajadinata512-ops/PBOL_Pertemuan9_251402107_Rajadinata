// Class ini berada di package pbol.pertemuan9 sesuai struktur folder
package pbol.pertemuan9;

// Komponen Swing untuk membuat jendela, label, menu, dan dialog
import javax.swing.*;
// Border untuk padding panel dan sorotan biru pada gambar
import javax.swing.border.*;
// Kelas AWT untuk layout, warna, font, kursor, dan gambar
import java.awt.*;
// Kelas File untuk mengecek keberadaan file gambar
import java.io.File;

// Mewarisi JFrame agar class ini langsung menjadi jendela aplikasi
public class GaleriHewan extends JFrame {
    // Ukuran gambar disimpan sekali agar mudah dipakai ulang
    private static final int UKURAN_GAMBAR = 190;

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