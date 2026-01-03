import java.util.ArrayDeque;
import java.util.Deque;

// Kelas untuk menyimpan dan mengelola buffer teks (state saat ini)
class TextBuffer {
    private StringBuilder text;  // Gunakan StringBuilder untuk mutable string

    public TextBuffer() {
        this.text = new StringBuilder();
    }

    // Tambahkan teks baru ke akhir buffer
    public void append(String newText) {
        text.append(newText).append("\n");  // Tambah newline untuk pemisah
    }

    // Ambil isi teks saat ini
    public String getText() {
        return text.toString().trim();  // Hapus newline ekstra di akhir
    }

    // Set teks baru (digunakan oleh undo/redo)
    public void setText(String newText) {
        this.text = new StringBuilder(newText);
    }
}
