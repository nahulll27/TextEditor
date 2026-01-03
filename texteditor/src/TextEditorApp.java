import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Scanner;

// Kelas utama untuk menjalankan aplikasi Text Editor
public class TextEditorApp {
    private TextBuffer buffer;  // Buffer teks utama
    private UndoRedoManager undoRedo;  // Manager untuk undo/redo
    private Scanner scanner;

    public TextEditorApp() {
        this.buffer = new TextBuffer();
        this.undoRedo = new UndoRedoManager();
        this.scanner = new Scanner(System.in);
    }

    // Method utama untuk menampilkan menu dan menangani input user
    public void run() {
        System.out.println("=== TEXT EDITOR SIMPEL ===");
        System.out.println("Ketik perintah: show, undo, redo, write <teks>, atau 'exit' untuk keluar.");

        while (true) {
            System.out.print("> ");
            String input = scanner.nextLine().trim();

            if (input.equalsIgnoreCase("exit")) {
                break;
            } else if (input.equalsIgnoreCase("show")) {
                show();
            } else if (input.equalsIgnoreCase("undo")) {
                undo();
            } else if (input.equalsIgnoreCase("redo")) {
                redo();
            } else if (input.startsWith("write ")) {
                write(input.substring(5));  // Ambil teks setelah "write "
            } else {
                System.out.println("Perintah salah! Gunakan: show, undo, redo, write <teks>");
            }
        }
        scanner.close();
    }

    // Show: Tampilkan isi buffer saat ini
    private void show() {
        System.out.println("Isi teks: " + buffer.getText());
    }

    // Undo: Kembalikan ke state sebelumnya
    private void undo() {
        String previousText = undoRedo.undo(buffer);
        if (previousText != null) {
            System.out.println("Undo berhasil. Teks sebelumnya: " + previousText);
        } else {
            System.out.println("Tidak ada yang bisa di-undo!");
        }
    }

    // Redo: Maju ke state yang di-undo sebelumnya
    private void redo() {
        String nextText = undoRedo.redo(buffer);
        if (nextText != null) {
            System.out.println("Redo berhasil. Teks selanjutnya: " + nextText);
        } else {
            System.out.println("Tidak ada yang bisa di-redo!");
        }
    }

    // Write: Tambahkan teks baru ke buffer dan simpan state untuk undo
    private void write(String newText) {
        String oldText = buffer.getText();  // Simpan state lama
        buffer.append(newText);  // Tambah teks baru
        undoRedo.saveState(oldText, buffer.getText());  // Simpan untuk undo/redo
        System.out.println("Teks ditambahkan: " + newText);
    }

    public static void main(String[] args) {
        new TextEditorApp().run();
    }
}
