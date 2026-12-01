package net.lamine.ebankservice.service;

import net.lamine.ebankservice.entites.BankAccount;
import net.lamine.ebankservice.feign.CustomerRestClient;
import net.lamine.ebankservice.model.Customer;
import net.lamine.ebankservice.repository.BankAccountRepository;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;
import java.util.UUID;

@Service
public class EbankService {
private BankAccountRepository bankAccountRepository;
private CustomerRestClient customerRestClient;

    public EbankService(BankAccountRepository bankAccountRepository, CustomerRestClient customerRestClient) {
        this.bankAccountRepository = bankAccountRepository;
        this.customerRestClient = customerRestClient;
    }

    public List<BankAccount> getAllBankAccount(){
         return bankAccountRepository.findAll();
    }
    public BankAccount getAccountById(String id){
        BankAccount bankAccount = bankAccountRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Account Not Found"));
        bankAccount.setCustomer(customerRestClient.getCustomerById(bankAccount.getCustomerId()));
        return bankAccount;
    }

    public BankAccount save(BankAccount bankAccount){

    try {
        Customer customer = customerRestClient.getCustomerById(bankAccount.getCustomerId());
        bankAccount.setId(UUID.randomUUID().toString());
        bankAccount.setCreatedAd(new Date());

        return bankAccountRepository.save(bankAccount);
    }catch (Exception ex){
        throw new RuntimeException(ex.getMessage());
    }

    }

}
