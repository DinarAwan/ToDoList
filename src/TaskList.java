import java.time.LocalDate;
import java.util.ArrayList;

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

    public void addTask(String description, LocalDate deadline) {
        Tugas newTask; // Deklarasikan sebagai tipe Induk

        if (deadline == null) {
            newTask = new TugasSederhana(description);
        } else {
            newTask = new TugasDeadline(description, deadline);
        }

        tasks.add(newTask); // ArrayList<Tugas> bisa menerima keduanya
    }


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

