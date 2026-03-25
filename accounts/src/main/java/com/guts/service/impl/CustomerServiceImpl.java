package com.guts.service.impl;

import com.guts.dto.AccountsDTO;
import com.guts.dto.CardsDTO;
import com.guts.dto.CustomerDetailsDTO;
import com.guts.dto.LoanDTO;
import com.guts.exception.ResourceNotExistException;
import com.guts.mapper.AccountMapper;
import com.guts.mapper.CustomerMapper;
import com.guts.modal.Accounts;
import com.guts.modal.Customer;
import com.guts.repo.AccountsRepo;
import com.guts.repo.CustomerRepo;
import com.guts.service.ICustomerService;
import com.guts.service.client.CardsFeignClient;
import com.guts.service.client.LoansFeignClient;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class CustomerServiceImpl implements ICustomerService {

    private AccountsRepo accountsRepo;
    private CustomerRepo customerRepo;

    private CardsFeignClient cardsFeignClient;
    private LoansFeignClient loansFeignClient;

    @Override
    public CustomerDetailsDTO fetchCustomerDetails(String mobileNumber, String correlationId) {
        Customer customer = customerRepo.findByMobileNumber(mobileNumber)
                .orElseThrow(()-> new ResourceNotExistException("Customer", "mobileNumber" , mobileNumber));
        Accounts accounts = accountsRepo.findByCustomerId(customer.getCustomerId())
                .orElseThrow(() -> new ResourceNotExistException("Account", "customerId" , customer.getCustomerId().toString()));

        CustomerDetailsDTO customerDetailsDTO = CustomerMapper.mapToCustomerDetailsDTO(customer, new CustomerDetailsDTO());
        customerDetailsDTO.setAccountDetails(AccountMapper.mapToAccountsDTO(accounts, new AccountsDTO()));

        ResponseEntity<LoanDTO> loanDTOResponseEntity = loansFeignClient.fetchLoan(correlationId, mobileNumber);
        if(null != loanDTOResponseEntity) {
            customerDetailsDTO.setLoanDTO(loanDTOResponseEntity.getBody());
        }

        ResponseEntity<CardsDTO> cardsDTOResponseEntity = cardsFeignClient.getCard(correlationId, mobileNumber);
        if(null != cardsDTOResponseEntity) {
            customerDetailsDTO.setCardsDTO(cardsDTOResponseEntity.getBody());
        }

        return customerDetailsDTO;
    }
}