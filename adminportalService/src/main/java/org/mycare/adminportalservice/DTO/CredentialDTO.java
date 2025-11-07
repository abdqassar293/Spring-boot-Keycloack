package org.mycare.adminportalservice.DTO;

import lombok.*;

@Data
@Builder
@AllArgsConstructor
public class CredentialDTO {
    private String type;
    private String value;
    private boolean temporary;
}