import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class TugasDeadline extends Tugas {

    // Atribut 'private' spesifik hanya untuk kelas ini
    private LocalDate dateDeadline;

    // Formatter dibuat 'static final' (konstanta)
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("dd/MM/yy");


    public TugasDeadline(String description, LocalDate dateDeadline) {
        super(description);
        this.dateDeadline = dateDeadline;
    }

    // Getter
    public LocalDate getDateDeadline() {
        return dateDeadline;
    }


    @Override
    public String toString() {
        // 'isCompleted' dan 'description' diwarisi dari 'Tugas'
        String prefix = (isCompleted) ? "[x] " : "[ ] ";
        String deadlineStr = " (Deadline: " + dateDeadline.format(FORMATTER) + ")";

        return prefix + description + deadlineStr;
    }
}
