import java.time.LocalDate;

public abstract class Tugas {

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


    @Override
    public abstract String toString();
}
