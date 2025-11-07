package org.mycare.adminportalservice.domain;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

@AllArgsConstructor
@Builder
@Data
public class Account {
    private String MSISDN;
    private String firstName;
    private String lastName;
    private String email;
    private String password;
    private Boolean locked;
    private String type;
}
