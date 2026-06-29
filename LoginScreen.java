import javax.swing.*;
import java.awt.*;

public class LoginScreen {

    public static void main(String[] args) {

        // ============================================================
        // DESAIN VIEW (GUI)
        // ============================================================

        // Membuat JFrame utama dengan judul dan ukuran sesuai spesifikasi
        JFrame frame = new JFrame("Sistem Login Rahasia");
        frame.setSize(350, 200);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null); // Tampil di tengah layar

        // Membuat JPanel dengan GridLayout 3 baris, 2 kolom
        JPanel panel = new JPanel(new GridLayout(3, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Komponen-komponen GUI
        JLabel labelUsername = new JLabel("Username:");
        JTextField fieldUsername = new JTextField();

        JLabel labelPassword = new JLabel("Password:");
        JPasswordField fieldPassword = new JPasswordField(); // pakai JPasswordField agar aman

        JLabel labelKosong = new JLabel(""); // label kosong sebagai placeholder kolom kiri
        JButton btnLogin = new JButton("Login");

        // Menyusun komponen ke dalam panel (urutan GridLayout: kiri-kanan, atas-bawah)
        panel.add(labelUsername);   // baris 1, kolom 1
        panel.add(fieldUsername);   // baris 1, kolom 2
        panel.add(labelPassword);   // baris 2, kolom 1
        panel.add(fieldPassword);   // baris 2, kolom 2
        panel.add(labelKosong);     // baris 3, kolom 1
        panel.add(btnLogin);        // baris 3, kolom 2

        frame.add(panel);
        frame.setVisible(true);

        // ============================================================
        // DESAIN CONTROLLER (Event Listener dengan Lambda)
        // ============================================================

        btnLogin.addActionListener(e -> {

            // Mengambil (GET) teks yang diketik user dari masing-masing field
            String username = fieldUsername.getText();
            String password = new String(fieldPassword.getPassword());

            // -------------------------------------------------------
            //! LOGIKA KEAMANAN IF-ELSE
            // -------------------------------------------------------

            //! Kondisi IF: cek apakah username SAMA DENGAN "admin"
            //!             DAN password SAMA DENGAN "12345"
            //! Jika kedua syarat terpenuhi → login dianggap BERHASIL
            if (username.equals("admin") && password.equals("12345")) {

                //! Menampilkan dialog sukses menggunakan JOptionPane
                JOptionPane.showMessageDialog(
                    frame,
                    "Login Berhasil! Selamat Datang!",
                    "Sukses",
                    JOptionPane.INFORMATION_MESSAGE
                );

            } else {
                //! Kondisi ELSE: salah satu atau kedua data tidak cocok → login GAGAL
                //! Menampilkan dialog error menggunakan JOptionPane
                JOptionPane.showMessageDialog(
                    frame,
                    "Login Gagal! Periksa kembali data Anda!",
                    "Error",
                    JOptionPane.ERROR_MESSAGE
                );
            }
            // -------------------------------------------------------
        });
    }
}