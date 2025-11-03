package reply.comsysto.advance_data_jpa.model.repositories;

import jakarta.persistence.EntityManager;
import jakarta.persistence.Tuple;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.ActiveProfiles;
import reply.comsysto.advance_data_jpa.model.dto.EmployeeFullNameDTO;
import reply.comsysto.advance_data_jpa.model.dto.EmployeeFullNameView;
import reply.comsysto.advance_data_jpa.model.entities.Employee;
import reply.comsysto.advance_data_jpa.model.entities.Task;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
@ActiveProfiles(profiles = "test")
class EmployeeRepositoryTest {

  @Autowired
  private EmployeeRepository employeeRepository;
  @Autowired
  private TaskRepository taskRepository;

  @Autowired
  private EntityManager entityManager;

  @BeforeEach
  void setUp() {

    employeeRepository.deleteAll();
    taskRepository.deleteAll();

    Employee employee1 = new Employee("Alice", "Smith", 75000.0);
    Employee employee2 = new Employee("Bob", "Johnson", 82000.0);
    Employee employee3 = new Employee("Charlie", "Brown", 45000.0);

    employeeRepository.saveAll(List.of(employee1, employee2, employee3));

    Task task1 = new Task("Task 1", false, employee1);
    Task task2 = new Task("Task 2", true, employee2);
    Task task3 = new Task("Task 3", false, employee3);
    Task task4 = new Task("Task 4", false, employee1);
    Task task5 = new Task("Task 5", true, employee2);

    taskRepository.saveAll(List.of(task1, task2, task3, task4, task5));

    entityManager.flush();
    entityManager.clear();
  }

  @Test
  void testFindEmployeeNameAndSalary() {
    double minSalary = 60000.0;

    List<Object[]> results = employeeRepository.findEmployeeNameAndSalary(minSalary);

    assertThat(results).hasSize(2);

    Object[] firstRow = results.get(0);
    assertThat(firstRow[0]).isInstanceOf(String.class);
    assertThat(firstRow[1]).isInstanceOf(Double.class);

    results.forEach(row ->
        System.out.println("Name: " + row[0] + ", Salary: " + row[1])
    );
  }

  @Test
  void testFindEmployeeNameAndSalaryTuple() {
    double minSalary = 60000.0;

    List<Tuple> results = employeeRepository.findEmployeeNameAndSalaryTuple(minSalary);

    assertThat(results).hasSize(2);

    Tuple firstRow = results.get(0);
    assertThat(firstRow.get("firstName")).isInstanceOf(String.class);
    assertThat(firstRow.get("salary")).isInstanceOf(Double.class);

    results.forEach(row ->
        System.out.println("Name: " + row.get("firstName") + ", Salary: " + row.get("salary"))
    );
  }

  @Test
  void testFindEmployeeFullNameDTOsBySalary() {
    double minSalary = 60000.0;

    List<EmployeeFullNameDTO> results = employeeRepository.findEmployeeFullNameDTOsBySalary(minSalary);

    assertThat(results).hasSize(2);

    results.forEach(row ->
        System.out.println("Full name: " + row.toString())
    );
  }

  @Test
  void testFindEmployeeFullNameViewsBySalary() {
    double minSalary = 60000.0;

    List<EmployeeFullNameView> results = employeeRepository.findEmployeeFullNameViewsBySalary(minSalary);

    assertThat(results).hasSize(2);

    results.forEach(row ->
        System.out.println("first name: " + row.getFirstName() + " , last name : " + row.getLastName())
    );

    results.forEach(row ->
        System.out.println("Full name: " + row.getFullName())
    );
  }

  @Test
  void testNPlusOneProblem() {
    List<Employee> employees = employeeRepository.findAllEmployees();

    employees.forEach(e -> {
      System.out.println("Employee " + e.getFirstName() + " " + e.getLastName() + " has next tasks:");
      e.getTasks().forEach(t -> {
        System.out.println(e.getFirstName() + " has " + t.getDescription() + " status: " + t.isCompleted());
      });
    });
  }

  @Test
  void testJoinFetch() {
    List<Employee> employees = employeeRepository.findAllEmployeesJoinFetch();

    employees.forEach(e -> {
      System.out.println("Employee " + e.getFirstName() + " " + e.getLastName() + " has next tasks:");
      e.getTasks().forEach(t -> {
        System.out.println(e.getFirstName() + " has " + t.getDescription() + " status: " + t.isCompleted());
      });
    });
  }

  @Test
  void testEntityGraph() {
    List<Employee> employees = employeeRepository.findAllEmployeesEntityGraph();

    employees.forEach(e -> {
      System.out.println("Employee " + e.getFirstName() + " " + e.getLastName() + " has next tasks:");
      e.getTasks().forEach(t -> {
        System.out.println(e.getFirstName() + " has " + t.getDescription() + " status: " + t.isCompleted());
      });
    });
  }

  @Test
  void testNameEntityGraph() {
    List<Employee> employees = employeeRepository.findAllEmployeesNamedEntityGraph();

    employees.forEach(e -> {
      System.out.println("Employee " + e.getFirstName() + " " + e.getLastName() + " has next tasks:");
      e.getTasks().forEach(t -> {
        System.out.println(e.getFirstName() + " has " + t.getDescription() + " status: " + t.isCompleted());
      });
    });
  }

  @Test
  void testDynamicQuery() {
    double minSalary = 75000.0;

    List<EmployeeFullNameDTO> resultAsClasses = employeeRepository.findBySalary(minSalary, EmployeeFullNameDTO.class);
    List<EmployeeFullNameView> resultAsInterfaces =
        employeeRepository.findBySalary(minSalary, EmployeeFullNameView.class);

    assertThat(resultAsClasses).hasSize(1);
    assertThat(resultAsInterfaces).hasSize(1);

    resultAsClasses.forEach(row ->
        System.out.println("Full name: " + row.toString())
    );

    resultAsInterfaces.forEach(row ->
        System.out.println("Full name: " + row.getFullName())
    );
  }
}