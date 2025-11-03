import java.time.LocalDate;

/**
 * [CLASS INDUK ABSTRAK]
 * Ini adalah 'abstract class' yang menjadi dasar untuk semua jenis tugas.
 * Ini seperti class 'Animal' pada contoh Anda.
 * * Class ini tidak bisa dibuat objeknya secara langsung (new Tugas()),
 * tapi harus di-extend oleh class anaknya.
 */
public abstract class Tugas {

    // 'protected' berarti atribut ini private,
    // tapi bisa diakses oleh class anak (TugasSederhana, TugasDeadline)
    protected String description;
    protected boolean isCompleted;
    protected LocalDate dateCreated;

    /**
     * Constructor untuk kelas induk.
     * Akan dipanggil oleh 'super()' di kelas anak.
     */
    public Tugas(String description) {
        this.description = description;
        this.isCompleted = false;
        this.dateCreated = LocalDate.now(); // Diisi otomatis
    }

    // --- Getter & Setter Umum ---
    // Metode ini akan diwarisi oleh semua kelas anak.

    public String getDescription() {
        return description;
    }

    public boolean isCompleted() {
        return isCompleted;
    }

    public LocalDate getDateCreated() {
        return dateCreated;
    }

    public void setCompleted(boolean completed) {
        isCompleted = completed;
    }

    // --- METODE ABSTRAK UNTUK POLIMORFISME ---
    /**
     * Ini adalah inti dari Polimorfisme, mirip 'Swim()' atau 'run()' di contoh Anda.
     * * Kita 'override' method toString() dari class Object,
     * dan kita paksa (abstract) semua class anak untuk
     * menyediakan implementasi mereka sendiri.
     * * JList akan secara otomatis memanggil method ini.
     */
    @Override
    public abstract String toString();
}
