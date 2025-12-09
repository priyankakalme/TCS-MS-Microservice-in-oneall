package com.tcs.boot.restapi.service;

import com.tcs.boot.restapi.model.Loan;
import com.tcs.boot.restapi.repository.LoanRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class LoanService {

    @Autowired
    LoanRepository loanRepo;

    public Loan addLoan(Loan loan){
        return  loanRepo.save(loan);
    }

    public  Loan getloanId(Long loanId){
       Optional<Loan> optionalLoan= loanRepo.findById(loanId);
        return optionalLoan.get();
    }

    public List<Loan> getAll() {
        return loanRepo.findAll();
    }

    public Loan update(Loan loan) {
        return  loanRepo.save(loan);
    }

    public Loan update2(Loan loan) {
        Optional<Loan> optional=loanRepo.findById(loan.getLoanId());
        Loan tempLoan = optional.get();

        if(loan.getBorrowerName() !=null)
            tempLoan.setBorrowerName(loan.getBorrowerName());
        if(loan.getDateBorrower() !=null)
            tempLoan.setDateBorrower(loan.getDateBorrower());
        //if( ((Integer)(loan.getTenure())) != null )
        if(tempLoan.getTenure() != loan.getTenure() )
            tempLoan.setTenure(loan.getTenure());
        if(tempLoan.getAmount() < loan.getAmount())
            tempLoan.setAmount(loan.getAmount());
        if(tempLoan.isLoanStatus() != loan.isLoanStatus())
            tempLoan.setLoanStatus(loan.isLoanStatus());

        return loanRepo.save(tempLoan);
    }

    public boolean removeById(Long lId) {
        if (loanRepo.existsById(lId)) {
            loanRepo.deleteById(lId);
            return true;
        }
        return false;
    }


}
