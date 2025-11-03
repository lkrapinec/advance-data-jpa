package reply.comsysto.advance_data_jpa.model.repositories;

import jakarta.persistence.Tuple;
import java.util.List;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import reply.comsysto.advance_data_jpa.model.dto.EmployeeFullNameDTO;
import reply.comsysto.advance_data_jpa.model.dto.EmployeeFullNameView;
import reply.comsysto.advance_data_jpa.model.entities.Employee;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long> {

  @Query("SELECT e.firstName, e.salary FROM Employee e WHERE e.salary > :minSalary")
  List<Object[]> findEmployeeNameAndSalary(@Param("minSalary") double minSalary);

  @Query("SELECT e.firstName as firstName, e.salary as salary FROM Employee e WHERE e.salary > :minSalary")
  List<Tuple> findEmployeeNameAndSalaryTuple(@Param("minSalary") double minSalary);

  @Query("SELECT NEW reply.comsysto.advance_data_jpa.model.dto.EmployeeFullNameDTO(e.firstName, e.lastName) FROM Employee e WHERE e.salary > :minSalary")
  List<EmployeeFullNameDTO> findEmployeeFullNameDTOsBySalary(@Param("minSalary") double minSalary);

  //  @Query("SELECT e.firstName , e.lastName  FROM Employee e WHERE e.salary > :minSalary")
  @Query("SELECT e.firstName as firstName, e.lastName as lastName FROM Employee e WHERE e.salary > :minSalary")
  List<EmployeeFullNameView> findEmployeeFullNameViewsBySalary(@Param("minSalary") double minSalary);

  @Query("SELECT e FROM Employee e LEFT JOIN FETCH e.tasks")
  List<Employee> findAllEmployees();

  @Query("SELECT DISTINCT e FROM Employee e LEFT JOIN FETCH e.tasks")
  List<Employee> findAllEmployeesJoinFetch();

  @EntityGraph(attributePaths = {"tasks"})
  @Query("SELECT e FROM Employee e")
  List<Employee> findAllEmployeesEntityGraph();

  @EntityGraph(value = "Employee.tasks")
  @Query("SELECT e FROM Employee e")
  List<Employee> findAllEmployeesNamedEntityGraph();

  <T> List<T> findBySalary(double salary, Class<T> type);
}

