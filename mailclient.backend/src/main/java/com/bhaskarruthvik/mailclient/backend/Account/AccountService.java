package com.bhaskarruthvik.mailclient.backend.Account;

import com.bhaskarruthvik.mailclient.backend.Utils.GmailAPIUtils;
import com.google.api.services.gmail.model.Message;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;

@Service
public class AccountService {
    public AccountRepository accountRepository;
    @Autowired
    public AccountService(AccountRepository accountRepository){
        this.accountRepository = accountRepository;
    }

    public List<Account> getAccounts(){
        return accountRepository.findAll();
    }

    public List<String> getEmails(String accessToken){
        List<String> subjects = Collections.emptyList();
        try{
            subjects = GmailAPIUtils.fetchEmails(accessToken);

        }catch (Exception e){
            System.out.println(e);
        }

        return subjects;
    }
}
