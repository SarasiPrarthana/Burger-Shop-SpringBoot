package edu.icet.model.dto;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class CustomerDTO {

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
