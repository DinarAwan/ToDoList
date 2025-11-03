import java.time.LocalDate;
import java.util.ArrayList;

/**
 * Class ini mengelola logika bisnis (menambah, menghapus, mengubah) daftar tugas.
 * * Diperbarui untuk menggunakan Polimorfisme:
 * - 'tasks' sekarang adalah 'ArrayList<Tugas>',
 * yang bisa menampung 'TugasSederhana' dan 'TugasDeadline'.
 */
public class TaskList {

    // --- Relasi Komposisi ---
    // 'TaskList' HAS-A 'List' dari 'Tugas' (tipe abstrak/induk)
    private ArrayList<Tugas> tasks;

    /**
     * Constructor
     */
    public TaskList() {
        tasks = new ArrayList<>();
    }

    /**
     * [LOGIKA UTAMA]
     * Metode ini sekarang bertugas menentukan OBJEK MANA yang akan dibuat.
     * Ini disebut "Factory Method" sederhana.
     */
    public void addTask(String description, LocalDate deadline) {
        Tugas newTask; // Deklarasikan sebagai tipe Induk

        if (deadline == null) {
            // Jika tidak ada deadline, buat objek Anak 1
            newTask = new TugasSederhana(description);
        } else {
            // Jika ada deadline, buat objek Anak 2
            newTask = new TugasDeadline(description, deadline);
        }

        tasks.add(newTask); // ArrayList<Tugas> bisa menerima keduanya
    }

    /**
     * Menghapus task dari daftar berdasarkan indeksnya.
     * (Tidak perlu diubah, logika tetap sama)
     */
    public void removeTask(int index) {
        if (isValidIndex(index)) {
            tasks.remove(index);
        }
    }

    /**
     * Mengubah status selesai/belum selesai (toggle) dari sebuah task.
     * (Tidak perlu diubah, berkat Polimorfisme)
     */
    public void toggleTaskCompletion(int index) {
        if (isValidIndex(index)) {
            // 'task' bisa jadi 'TugasSederhana' atau 'TugasDeadline',
            // tapi keduanya PASTI punya method 'setCompleted'
            // karena diwarisi dari 'Tugas'.
            Tugas task = tasks.get(index);
            task.setCompleted(!task.isCompleted());
        }
    }

    /**
     * Getter untuk mendapatkan seluruh daftar task.
     * Mengembalikan list dari tipe Induk.
     */
    public ArrayList<Tugas> getTasks() {
        return tasks;
    }

    /**
     * Metode 'private' internal untuk validasi.
     * (Tidak perlu diubah)
     */
    private boolean isValidIndex(int index) {
        return index >= 0 && index < tasks.size();
    }
}

