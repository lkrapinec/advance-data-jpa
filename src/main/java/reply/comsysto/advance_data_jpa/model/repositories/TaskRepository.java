package reply.comsysto.advance_data_jpa.model.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import reply.comsysto.advance_data_jpa.model.entities.Task;

@Repository
public interface TaskRepository extends JpaRepository<Task, Long> {
}
