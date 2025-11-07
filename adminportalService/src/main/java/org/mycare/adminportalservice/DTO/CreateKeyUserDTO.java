package org.mycare.adminportalservice.DTO;

import lombok.*;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CreateKeyUserDTO {
    private String username;
    private String firstName;
    private String lastName;
    private String email;
    private boolean enabled;
    private List<CredentialDTO> credentials;
}
