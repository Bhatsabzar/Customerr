package com.Customerr.Entity;


import jakarta.persistence.*;
import lombok.Data;



@Data
@Entity

public class Address {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String street;
    private String district;

    private String tehsil;
}
