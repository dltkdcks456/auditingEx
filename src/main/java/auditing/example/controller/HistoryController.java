package auditing.example.controller;

import auditing.example.entity.History;
import auditing.example.repository.HistoryJpaRepository;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HistoryController {
    private final HistoryJpaRepository historyJpaRepository;

    public HistoryController(HistoryJpaRepository historyJpaRepository) {
        this.historyJpaRepository = historyJpaRepository;
    }

    @PostMapping("/history")
    public History saveHistory(@RequestBody String message) {
        return historyJpaRepository.save(new History(message));
    }
}
