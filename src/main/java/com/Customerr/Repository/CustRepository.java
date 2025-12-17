package com.Customerr.Repository;

import com.Customerr.Entity.Cust;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CustRepository  extends JpaRepository<Cust,Long> {
}
