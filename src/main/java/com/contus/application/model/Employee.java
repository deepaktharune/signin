
package com.contus.application.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer employeeId;

    private String designation;

    @OneToOne
    @JoinColumn(name = "login_id")
    private Login login;
}
 	