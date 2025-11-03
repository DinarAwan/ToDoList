import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

/**
 * [CLASS ANAK 2]
 * Ini adalah 'concrete class' lain yang mewarisi (extends) 'Tugas'.
 * Ini seperti class 'Fish' di contoh Anda, yang punya atribut/behavior unik.
 * * Merepresentasikan tugas yang memiliki deadline.
 */
public class TugasDeadline extends Tugas {

    // Atribut 'private' spesifik hanya untuk kelas ini
    private LocalDate dateDeadline;

    // Formatter dibuat 'static final' (konstanta)
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("dd/MM/yy");

    /**
     * Constructor.
     * Memanggil constructor induknya menggunakan 'super()'.
     */
    public TugasDeadline(String description, LocalDate dateDeadline) {
        super(description);
        this.dateDeadline = dateDeadline;
    }

    // Getter spesifik untuk kelas ini
    public LocalDate getDateDeadline() {
        return dateDeadline;
    }

    /**
     * [IMPLEMENTASI POLIMORFISME]
     * Kelas ini juga WAJIB meng-override method 'toString()'.
     * * Implementasi ini berbeda dari 'TugasSederhana'.
     * Ia menampilkan status, deskripsi, DAN deadline.
     */
    @Override
    public String toString() {
        // 'isCompleted' dan 'description' diwarisi dari 'Tugas'
        String prefix = (isCompleted) ? "[x] " : "[ ] ";
        String deadlineStr = " (Deadline: " + dateDeadline.format(FORMATTER) + ")";

        return prefix + description + deadlineStr;
    }
}
