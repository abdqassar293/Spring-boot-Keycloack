package org.mycare.adminportalservice.DTO;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

@AllArgsConstructor
@Builder
@Data
public class CreateAccountDTO {
    private String MSISDN;
    private String firstName;
    private String lastName;
    private String email;
    private String password;
    private Boolean locked;
    private String type;
}