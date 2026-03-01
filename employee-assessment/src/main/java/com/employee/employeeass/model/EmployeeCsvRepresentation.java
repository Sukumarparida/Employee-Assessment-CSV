package com.employee.employeeass.model;

import com.opencsv.bean.CsvBindByName;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class EmployeeCsvRepresentation {
    @CsvBindByName(column = "id")
    private Long id;
    @CsvBindByName(column = "name")
    private String name;
    @CsvBindByName(column = "email")
    private String email;
    @CsvBindByName(column = "department")
    private String dept;
    @CsvBindByName(column = "age")
    private int age;
    @CsvBindByName(column = "salary")
    private double salary;

    public long getId() {
        return id;
    }
    public Integer getAge(){
        return age;
    }
}
