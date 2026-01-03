import java.util.Stack;

class StateTeks {
    String isi;
    StateTeks(String t) { isi = t; }
}

public class TextEditor {
    private StringBuilder teksBuilder = new StringBuilder();  // Efisien untuk append
    private Stack<StateTeks> stackUndo = new Stack<>();
    private Stack<StateTeks> stackRedo = new Stack<>();

    // Tampilkan teks
    public void show() {
        System.out.println("\n[show] Teks: \"" + teksBuilder.toString() + "\"");
    }

    // Write: tambah char satu per satu (bisa loop untuk string)
    public void write(char ch) {
        // Simpan snapshot state sebelum ubah
        stackUndo.push(new StateTeks(teksBuilder.toString()));
        teksBuilder.append(ch);  // Append efisien
        stackRedo.clear();       // Reset redo branch baru
        System.out.println("[TAMBAH] Char '" + ch + "' ditambahkan");
    }

    public void tambahString(String kata) {
        for (char ch : kata.toCharArray()) {
            write(ch);
        }
    }

    // Undo: ambil state lama
    public void Undo() {
        if (stackUndo.empty()) {
            System.out.println("[Undo] Stack undo kosong");
            return;
        }
        stackRedo.push(new StateTeks(teksBuilder.toString()));
        StateTeks stateLama = stackUndo.pop();
        teksBuilder = new StringBuilder(stateLama.isi);
        System.out.println("[Undo] State dikembalikan");
    }

    // Redo: ambil state dari redo
    public void redo() {
        if (stackRedo.empty()) {
            System.out.println("[Redo] Stack redo kosong");
            return;
        }
        stackUndo.push(new StateTeks(teksBuilder.toString()));
        StateTeks stateMaju = stackRedo.pop();
        teksBuilder = new StringBuilder(stateMaju.isi);
        System.out.println("[Redo] State dimajukan");
    }

    // Test main
    public static void main(String[] args) {
        TextEditor editor = new TextEditor();

        editor.tambahString("Halo ");
        editor.tambahString("Najwa!");
        editor.show();

        editor.Undo();
        editor.show();

        editor.redo();
        editor.show();

        editor.tambahString(" Senang bertemu.");
        editor.show();
    }
}
