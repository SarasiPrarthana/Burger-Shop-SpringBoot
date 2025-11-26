package edu.icet.model.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
@Entity
public class Customer {

    @Id
    private String CustID;
    private String CustTitle;
    private String CustName;
    private int DOB;
    private double Salary;
    private String CustAddress;
    private String City;
    private String Province;
    private String PostalCode;
}
