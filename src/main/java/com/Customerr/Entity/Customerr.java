package com.Customerr.Entity;

import jakarta.persistence.*;
import lombok.Data;
import org.springframework.context.annotation.Lazy;
import org.springframework.data.repository.cdi.Eager;


@Entity
@Data
public class Customerr {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false, unique = true)
    private String phoneNumber;

    @Column(nullable = false)
    private String email;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "address_id")
    private Address address;

    // Example: PREPAID, POSTPAID
    @Column(nullable = false)
    private String customerType;

}


