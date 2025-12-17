package com.Customerr.Controller;


import com.Customerr.Entity.Address;
import com.Customerr.Entity.Customerr;
import com.Customerr.Service.CustomerService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@CrossOrigin(origins = "http://localhost:5174")
@RestController
@RequestMapping("/customer")
public class CustomerController {

    @Autowired
    CustomerService service;

    private static final Logger logger= LoggerFactory.getLogger(CustomerController.class);

    @PostMapping("/createAddress")
   public ResponseEntity<Address> CreateAddress(@RequestBody Address address){
       return service.CreateAddress(address);
   }

    @PostMapping("/create")
   public ResponseEntity<Customerr>CreateCustomer(@RequestBody Customerr customerr){

       return service.CreateCustomr(customerr);
   }


   public ResponseEntity<Customerr>update(long id,Customerr customerr){
       return service.upDateCustomer(id,customerr);
   }

   public ResponseEntity<String>DeleteCust(Customerr customerr,long id){
       return service.deletetCustomer(customerr,id);
   }
   public ResponseEntity<Customerr>upDate(Customerr customerr,long id){
       return service.upDateCustomer(id,customerr);
   }


@Operation(
        summary = "getAll customers",
        description = "fetch All cust records"
)
@ApiResponse(responseCode = "200",description = "list of all custs")
    @GetMapping("/get")
   public ResponseEntity<List<Customerr>>getAll(){
        return service.GetAllCustomers();
   }

   @GetMapping("/check")
   public String fun(){
       return "Welcome To Java World";
   }
   @GetMapping("/get/{id}")
    public ResponseEntity<Customerr>getById(@PathVariable long id){

        logger.info("Checking fun Class");
        logger.debug("fun debug");
        logger.error("fun Error");
        return service.getCustById(id);
   }

   public String funta(){
        return "welcome to Git World";
   }
}
