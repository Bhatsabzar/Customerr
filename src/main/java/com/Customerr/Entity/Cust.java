package com.Customerr.Entity;


import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Data;

@Entity
@Data
public class Cust {
    @Id
    private long id;
    private String first_name;
    private String last_name;
    private String email;
    private String plan_code;

}
