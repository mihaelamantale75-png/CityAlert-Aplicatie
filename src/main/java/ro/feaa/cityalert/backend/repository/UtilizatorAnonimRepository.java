package ro.feaa.cityalert.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ro.feaa.cityalert.backend.model.UtilizatorAnonim;
import java.util.Optional;

@Repository
public interface UtilizatorAnonimRepository extends JpaRepository<UtilizatorAnonim, Integer> {
    Optional<UtilizatorAnonim> findByDispozitivToken(String dispozitivToken);
}
