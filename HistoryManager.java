package Prompt;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class HistoryManager {

    public static class HistoryEntry {
        public final String operation;
        public final String result;
        public final String timestamp;

        public HistoryEntry(String operation, String result) {
            this.operation = operation;
            this.result = result;
            this.timestamp = LocalDateTime.now()
                .format(DateTimeFormatter.ofPattern("HH:mm:ss"));
        }

        @Override
        public String toString() {
            return "[" + timestamp + "] " + operation + " = " + result;
        }
    }

    private final List<HistoryEntry> entries = new ArrayList<>();

    public void addEntry(String operation, String result) {
        entries.add(0, new HistoryEntry(operation, result));
        if (entries.size() > 100) entries.remove(entries.size() - 1);
    }

    public List<HistoryEntry> getEntries() {
        return new ArrayList<>(entries);
    }

    public void removeEntry(int index) {
        if (index >= 0 && index < entries.size()) {
            entries.remove(index);
        }
    }

    public void clearAll() {
        entries.clear();
    }

    public int size() {
        return entries.size();
    }
}