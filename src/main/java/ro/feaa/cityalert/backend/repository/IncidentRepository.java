package ro.feaa.cityalert.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ro.feaa.cityalert.backend.model.Incident;

@Repository
public interface IncidentRepository extends JpaRepository<Incident, Integer> {
}