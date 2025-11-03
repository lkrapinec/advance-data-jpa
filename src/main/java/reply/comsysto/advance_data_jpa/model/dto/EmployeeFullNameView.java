package reply.comsysto.advance_data_jpa.model.dto;

import org.springframework.beans.factory.annotation.Value;

public interface EmployeeFullNameView {
  //closed projection
  String getFirstName();

  String getLastName();

  //open projection
  @Value("#{target.firstName + ' ' + target.lastName}")
  String getFullName();

}
