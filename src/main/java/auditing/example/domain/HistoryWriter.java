package auditing.example.domain;

import auditing.example.entity.History;
import auditing.example.repository.HistoryJpaRepository;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
public class HistoryWriter {

    private final HistoryJpaRepository historyJpaRepository;

    public HistoryWriter(HistoryJpaRepository historyJpaRepository) {
        this.historyJpaRepository = historyJpaRepository;
    }

    @Transactional
    public void saveHistory(History history) {
        historyJpaRepository.save(history);
    }
}
