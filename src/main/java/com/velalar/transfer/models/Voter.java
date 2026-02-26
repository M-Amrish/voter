package com.velalar.transfer.models;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
public class Voter {

    @Id
    private String epicNumber;

    private Integer serialNumber;
    private String name;
    private String relationName;
    private String houseNumber;
    private Integer age;
    private String gender;

    // Getters and Setters
}