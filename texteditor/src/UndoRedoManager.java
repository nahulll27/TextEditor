import java.util.ArrayDeque;
import java.util.Deque;

// Kelas untuk mengelola stack undo dan redo
class UndoRedoManager {
    private Deque<String> undoStack;  // Stack untuk state sebelumnya (undo)
    private Deque<String> redoStack;  // Stack untuk state yang di-undo (redo)

    public UndoRedoManager() {
        this.undoStack = new ArrayDeque<>();
        this.redoStack = new ArrayDeque<>();
    }

    // Simpan state lama dan baru untuk undo/redo
    public void saveState(String oldText, String newText) {
        undoStack.push(oldText);  // Push state lama ke undo stack
        redoStack.clear();  // Kosongkan redo stack saat ada perubahan baru
    }

    // Undo: Pop dari undo stack dan push ke redo stack
    public String undo(TextBuffer buffer) {
        if (undoStack.isEmpty()) {
            return null;
        }
        String previousText = undoStack.pop();
        redoStack.push(buffer.getText());  // Simpan state saat ini ke redo
        buffer.setText(previousText);
        return previousText;
    }

    // Redo: Pop dari redo stack dan push ke undo stack
    public String redo(TextBuffer buffer) {
        if (redoStack.isEmpty()) {
            return null;
        }
        String nextText = redoStack.pop();
        undoStack.push(buffer.getText());  // Simpan state saat ini ke undo
        buffer.setText(nextText);
        return nextText;
    }
}

