package com.Customerr.Repository;

import com.Customerr.Entity.Customerr;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface CustomerRepository extends JpaRepository<Customerr,Long> {

    public Customerr findByName(String name);



}
