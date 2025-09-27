package com.bhaskarruthvik.mailclient.backend.Account;

import com.google.api.services.gmail.model.Message;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Collections;
import java.util.List;

@RestController
@RequestMapping(path = "api/v1/account")
@CrossOrigin(origins= "http://localhost:5173")
public class AccountController{
    private final AccountService accountService;

    @Autowired
    public AccountController(AccountService accountService){
        this.accountService = accountService;
    }
    @GetMapping
    public List<Account> getAccounts(){
        return accountService.getAccounts();
    }

    @PostMapping
    public List<String> getEmails(@RequestBody MailResp mailResp){
        return accountService.getEmails(mailResp.accessToken);
    }
}

class MailResp{
    public String getAccessToken() {
        return accessToken;
    }

    public void setAccessToken(String accessToken) {
        this.accessToken = accessToken;
    }

    String accessToken;
    public MailResp() {}
    public MailResp(String accessToken) {
        this.accessToken = accessToken;
    }

    @Override
    public String toString() {
        return "{" + accessToken + "}";
    }
}
