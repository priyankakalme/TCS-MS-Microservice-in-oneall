package com.tcs.boot.restapi.controller;

import com.tcs.boot.restapi.model.Loan;
import com.tcs.boot.restapi.model.LoanDTO;
import com.tcs.boot.restapi.service.LoanService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/loan/api/v1.0")
public class LoanController {
    //http://localhost:9090/loan/api/v1.0/


    @Autowired
    LoanService loanService;
                   //http://localhost:9090/loan/api/v1.0/create


    @GetMapping("/test")
    public String Hello(){
        return "connecting....responded...!!";
    }
    @PostMapping(value = "/create", consumes = MediaType.APPLICATION_JSON_VALUE,
    produces = MediaType.APPLICATION_JSON_VALUE   )
    public ResponseEntity<Loan> loanApplication(@RequestBody Loan loan){
        Loan newLoan=loanService.addLoan(loan);
        //return loanService.addLoan(loan);
        //return  new ResponseEntity<Loan>(HttpStatus.CREATED);
        //return  new ResponseEntity<>(newLoan,HttpStatus.OK);
       // HttpHeaders headers= new HttpHeaders();
       // headers.add("xx-created-by","Priyanka");
       // headers.add("content-type","application/json");//MIME type
      // return new ResponseEntity<Loan>(newLoan,headers,HttpStatus.OK);
        return ResponseEntity.ok(newLoan);
    }



    @GetMapping("/fetchById/{lId}")
   // public ResponseEntity<Loan> getLoanById(@PathVariable Long lId ){
    public Loan getLoanById(@PathVariable Long lId ){

            return  loanService.getloanId(lId);
        //do it when id is not found
        //return  new ResponseEntity<>(HttpStatus.BAD_REQUEST);
       // return ResponseEntity.badRequest().build();
    }

    @GetMapping("/getAll")
    public List<Loan> getAll(){
        return  loanService.getAll();
    }
//full update
    @PutMapping("/modify")
    public Loan doUpdate(@RequestBody Loan loan){
        return loanService.update(loan);
    }
    @PutMapping("/modify2")
   // @PatchMapping("/updateById/{id}")
    public Loan doUpdateById(@RequestBody Loan loan){
        return loanService.update2(loan);
    }
    @DeleteMapping("/deleteById/{lId}")
    public ResponseEntity<Void> delete(@PathVariable Long lId){
        boolean removed = loanService.removeById(lId);
        if (removed) {
            return ResponseEntity.noContent().build(); // 204 No Content
        } else {
            return ResponseEntity.notFound().build();  // 404 Not Found
        }
    }



    @PutMapping("/modify/{id}")
    public Loan updateLoan(@PathVariable Long id, @RequestBody LoanDTO dto) {
        Loan existingLoan = loanService.getloanId(id);
        if (existingLoan == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Loan not found");
        }
        // Only update allowed fields
        existingLoan.setAmount(dto.getAmount());
        existingLoan.setTenure(dto.getTenure());

        return loanService.update(existingLoan);
    }
}
