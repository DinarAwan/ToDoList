import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

/**
 * Class GUI Utama.
 * * Diperbarui untuk bekerja dengan 'ArrayList<Tugas>' (tipe induk).
 * GUI tidak perlu tahu jenis tugas apa yang sedang ditampilkannya.
 */
public class ToDoListApp extends JFrame {

    // --- Relasi Komposisi ---
    private TaskList taskList;

    // --- Komponen GUI (View) ---
    // List Model dan JList sekarang menggunakan tipe induk 'Tugas'
    private DefaultListModel<Tugas> listModel;
    private JList<Tugas> taskJList;
    private JTextField taskTextField;
    private JTextField deadlineTextField;
    private JButton addButton;
    private JButton toggleButton;
    private JButton removeButton;

    /**
     * Constructor untuk GUI App
     */
    public ToDoListApp() {
        // 1. Inisialisasi Model Data
        taskList = new TaskList();

        // 2. Setup Window (JFrame)
        setTitle("Aplikasi To-Do List (PBO - Desain Inheritance)");
        setSize(500, 400);
        setMinimumSize(new Dimension(450, 350));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));
        ((JPanel) getContentPane()).setBorder(new EmptyBorder(10, 10, 10, 10));

        // 3. Inisialisasi Komponen GUI
        // Menggunakan tipe data Induk 'Tugas'
        listModel = new DefaultListModel<>();
        taskJList = new JList<>(listModel);
        taskTextField = new JTextField();
        deadlineTextField = new JTextField();
        addButton = new JButton("Tambah");
        toggleButton = new JButton("Selesai/Batal");
        removeButton = new JButton("Hapus");

        Font buttonFont = new Font("Arial", Font.PLAIN, 14);
        addButton.setFont(buttonFont);
        toggleButton.setFont(buttonFont);
        removeButton.setFont(buttonFont);
        addButton.setBackground(new Color(70, 130, 180));
        addButton.setForeground(Color.WHITE);

        // 4. Tata Letak (Layout) Komponen
        JPanel inputPanel = new JPanel(new GridBagLayout());
        inputPanel.setBorder(BorderFactory.createTitledBorder("Input Tugas Baru"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        gbc.gridx = 0; gbc.gridy = 0; gbc.weightx = 0;
        inputPanel.add(new JLabel("Tugas:"), gbc);

        gbc.gridx = 1; gbc.gridy = 0; gbc.weightx = 1;
        inputPanel.add(taskTextField, gbc);

        gbc.gridx = 0; gbc.gridy = 1; gbc.weightx = 0;
        inputPanel.add(new JLabel("Deadline (YYYY-MM-DD):"), gbc);

        gbc.gridx = 1; gbc.gridy = 1; gbc.weightx = 1;
        inputPanel.add(deadlineTextField, gbc);

        gbc.gridx = 2; gbc.gridy = 0; gbc.gridheight = 2; gbc.weightx = 0;
        gbc.fill = GridBagConstraints.VERTICAL;
        inputPanel.add(addButton, gbc);

        add(inputPanel, BorderLayout.NORTH);

        JScrollPane scrollPane = new JScrollPane(taskJList);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Daftar Tugas"));
        add(scrollPane, BorderLayout.CENTER);

        JPanel actionPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        actionPanel.add(toggleButton);
        actionPanel.add(removeButton);
        add(actionPanel, BorderLayout.SOUTH);

        // 5. Setup Event Listeners (Controller)
        setupActionListeners();
    }

    /**
     * Metode privat untuk mendaftarkan semua event listener
     */
    private void setupActionListeners() {
        // Aksi untuk tombol "Tambah"
        addButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String description = taskTextField.getText();
                String deadlineText = deadlineTextField.getText();
                LocalDate deadline = null; // Default 'null'

                if (description.trim().isEmpty()) {
                    JOptionPane.showMessageDialog(ToDoListApp.this, "Deskripsi tugas tidak boleh kosong.", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                if (!deadlineText.trim().isEmpty()) {
                    try {
                        deadline = LocalDate.parse(deadlineText, DateTimeFormatter.ISO_LOCAL_DATE);
                    } catch (DateTimeParseException ex) {
                        JOptionPane.showMessageDialog(ToDoListApp.this, "Format tanggal salah. Gunakan YYYY-MM-DD.", "Error", JOptionPane.ERROR_MESSAGE);
                        return;
                    }
                }

                // --- LOGIKA UTAMA DI SINI ---
                // GUI tidak tahu menahu soal 'TugasSederhana' atau 'TugasDeadline'.
                // GUI hanya memanggil satu method 'addTask' di 'taskList'.
                // 'taskList' yang akan menentukan objek mana yang dibuat.
                // Ini disebut "Separation of Concerns" (Pemisahan Urusan).
                taskList.addTask(description, deadline);

                updateList();
                taskTextField.setText("");
                deadlineTextField.setText("");
            }
        });

        // Aksi "Selesai/Batal"
        // (Tidak perlu diubah)
        toggleButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int selectedIndex = taskJList.getSelectedIndex();
                if (selectedIndex != -1) {
                    taskList.toggleTaskCompletion(selectedIndex);
                    updateList();
                    taskJList.setSelectedIndex(selectedIndex);
                } else {
                    JOptionPane.showMessageDialog(ToDoListApp.this, "Pilih tugas yang ingin diubah statusnya.", "Peringatan", JOptionPane.WARNING_MESSAGE);
                }
            }
        });

        // Aksi "Hapus"
        // (Tidak perlu diubah)
        removeButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int selectedIndex = taskJList.getSelectedIndex();
                if (selectedIndex != -1) {
                    int response = JOptionPane.showConfirmDialog(ToDoListApp.this,
                            "Anda yakin ingin menghapus tugas ini?", "Konfirmasi Hapus",
                            JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);

                    if (response == JOptionPane.YES_OPTION) {
                        taskList.removeTask(selectedIndex);
                        updateList();
                    }
                } else {
                    JOptionPane.showMessageDialog(ToDoListApp.this, "Pilih tugas yang ingin dihapus.", "Peringatan", JOptionPane.WARNING_MESSAGE);
                }
            }
        });
    }

    /**
     * Metode privat untuk menyinkronkan data dari 'TaskList' (model)
     * ke 'JList' (view).
     */
    private void updateList() {
        listModel.clear();

        // --- INTI DARI POLIMORFISME DI GUI ---
        // Kita loop 'ArrayList<Tugas>'
        for (Tugas task : taskList.getTasks()) {
            // 'task' bisa jadi 'TugasSederhana' atau 'TugasDeadline'.
            // Saat 'addElement(task)' dipanggil, JList akan memanggil 'task.toString()'.
            // Java secara otomatis akan memanggil 'toString()'
            // versi 'TugasSederhana' ATAU 'toString()' versi 'TugasDeadline'
            // tergantung objek aslinya.
            listModel.addElement(task);
        }
    }

    /**
     * Main method untuk menjalankan aplikasi.
     */
    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            System.out.println("Tidak dapat mengatur System Look and Feel");
        }

        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new ToDoListApp().setVisible(true);
            }
        });
    }
}

