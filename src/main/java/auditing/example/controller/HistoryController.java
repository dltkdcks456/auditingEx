package auditing.example.controller;

import auditing.example.entity.History;
import auditing.example.repository.HistoryJpaRepository;
import auditing.example.service.HistoryService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class HistoryController {
    private static final Logger log = LoggerFactory.getLogger(HistoryController.class);
    private final HistoryJpaRepository historyJpaRepository;
    private final HistoryService historyService;

    public HistoryController(HistoryJpaRepository historyJpaRepository, HistoryService historyService) {
        this.historyJpaRepository = historyJpaRepository;
        this.historyService = historyService;
    }

    @PostMapping("/history")
    public History saveHistory(@RequestBody String message) {
        return historyJpaRepository.save(new History(message));
    }

    @PostMapping("/history/virtual-thread")
    public void saveHistory(@RequestBody String message, @AuthenticationPrincipal UserDetails user) {
        log.info("user : {}", user.getUsername());
        historyService.saveHistory(message, user.getUsername());
    }

    @GetMapping("/history")
    public List<History> findAll() {
        return historyJpaRepository.findAll();
    }
}
