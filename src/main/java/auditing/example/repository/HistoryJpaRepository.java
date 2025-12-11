package auditing.example.repository;

import auditing.example.entity.History;
import org.springframework.data.jpa.repository.JpaRepository;

public interface HistoryJpaRepository extends JpaRepository<History, Long> {
}
