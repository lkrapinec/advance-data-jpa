package reply.comsysto.advance_data_jpa.model.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class EmployeeFullNameDTO {
  private String firstName;
  private String lastName;

  @Override
  public String toString() {
    return firstName + " " + lastName;
  }
}
