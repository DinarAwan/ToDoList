/**
 * [CLASS ANAK 1]
 * Ini adalah 'concrete class' yang mewarisi (extends) 'Tugas'.
 * Ini seperti class 'Zebra' atau 'Duck' di contoh Anda.
 * * Merepresentasikan tugas biasa tanpa deadline.
 */
public class TugasSederhana extends Tugas {

    /**
     * Constructor.
     * Memanggil constructor induknya menggunakan 'super()'.
     */
    public TugasSederhana(String description) {
        super(description);
    }

    /**
     * [IMPLEMENTASI POLIMORFISME]
     * Kelas ini WAJIB meng-override method 'toString()'
     * karena di induknya ditandai 'abstract'.
     * * Implementasi ini hanya menampilkan status dan deskripsi.
     */
    @Override
    public String toString() {
        // 'isCompleted' dan 'description' diwarisi dari 'Tugas'
        String prefix = (isCompleted) ? "[x] " : "[ ] ";
        return prefix + description;
    }
}
