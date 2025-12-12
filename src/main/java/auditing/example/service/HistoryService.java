package auditing.example.service;

import auditing.example.domain.HistoryWriter;
import auditing.example.entity.History;
import org.springframework.stereotype.Service;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

@Service
public class HistoryService {
    private final HistoryWriter historyWriter;
    private final ExecutorService executorService = Executors.newFixedThreadPool(5);

    public HistoryService(HistoryWriter historyWriter) {
        this.historyWriter = historyWriter;
    }

    public void saveHistory(String message, String username) {
        for (int i = 0; i < 20; i++) {
            final String temp = String.valueOf(i);
            CompletableFuture.runAsync(() -> historyWriter.saveHistory(new History(message + temp, username + temp)));
        }
    }
}
