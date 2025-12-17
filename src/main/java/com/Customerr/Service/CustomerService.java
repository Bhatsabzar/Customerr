package com.Customerr.Service;


import com.Customerr.Entity.Address;
import com.Customerr.Entity.Customerr;
import com.Customerr.Repository.AddressRepository;
import com.Customerr.Repository.CustomerRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CustomerService {
    @Autowired
    CustomerRepository customerRepository;

    @Autowired
    AddressRepository addressRepository;

  // private static final Logger logger= LoggerFactory.getLogger(CustomerService.class);

  private static final  Logger logger=LoggerFactory.getLogger(CustomerService.class);

    public ResponseEntity<Address> CreateAddress(Address address){
        Address save=addressRepository.save(address);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(save);

    }

    public ResponseEntity<Customerr> CreateCustomr(Customerr customerr){

       long addId= customerr.getAddress().getId();
      Address addressById=  addressRepository.findById(addId).orElseThrow(()->new RuntimeException());

      customerr.setAddress(addressById);
//        Address address=customerr.getAddress();
//        if(address!=null){
//         Address savedAddress=   addressRepository.save(address);
//         customerr.setAddress(savedAddress);
//        }
        Customerr save=customerRepository.save(customerr);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(save);

    }

    @CachePut(value = "customer",key = "#id")
    public ResponseEntity<Customerr>upDateCustomer(long id ,Customerr customerr){
        Customerr existing=customerRepository.findById(id).orElseThrow(()->new RuntimeException("not Avaliable"));
        existing.setEmail(customerr.getEmail());
        existing.setName(customerr.getName());
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(existing);
    }

    @CacheEvict(value = "customer",key = "#id")
    public ResponseEntity<String>deletetCustomer(Customerr customerr,long id){
        Customerr delete=customerRepository.findById(id).orElseThrow(()->new RuntimeException("not Avaliable"));
        customerRepository.delete(delete);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body("customer data has been deleted");
    }
    public ResponseEntity<List<Customerr>>GetAllCustomers(){
        List<Customerr> getAll=customerRepository.findAll();

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(getAll);
    }

    public ResponseEntity<Customerr>getCustByName(String name){
       Customerr getByName= customerRepository.findByName(name);

       return ResponseEntity
               .status(HttpStatus.OK)
               .body(getByName);
    }

    @Scheduled(cron = "0 0  0 0 *")
    @Cacheable("customer")
    public ResponseEntity<Customerr>getCustById(long id){
        Customerr customerr= customerRepository.findById(id).orElseThrow(()->new RuntimeException("Not avaliable"));
        logger.debug("something");
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(customerr);
    }

    public Optional<Customerr> getByiiid(long id) {
        Optional<Customerr> cust = customerRepository.findById(id);

        cust.ifPresent(c->{
            System.out.println(c.getName()
            );
        });

        return cust;
    }
}
