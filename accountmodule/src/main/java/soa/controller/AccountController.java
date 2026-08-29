package soa.controller;

import java.util.Date;
import java.util.List;

import org.springframework.web.bind.annotation.*;

import soa.model.Account;
import soa.security.JwtUtil;
import soa.service.AccountService;

@RestController
@RequestMapping("/account")
public class AccountController {

    private final AccountService accountService;
    private final JwtUtil jwtUtil;

    public AccountController(AccountService accountService, JwtUtil jwtUtil) {
        this.accountService = accountService;
        this.jwtUtil = jwtUtil;
    }

    // Create account
    @PostMapping("/signup")
    public Account signup(@RequestBody Account account) {
        return accountService.signup(account);
    }

    // Get all accounts
    @GetMapping("/all")
    public List<Account> getAllAccounts() {
        return accountService.getAllAccounts();
    }

    // Get account by username
    @GetMapping("/{username}")
    public Account getAccount(@PathVariable String username) {
        return accountService.getAccount(username);
    }

    // Show JWT token expiry
    @GetMapping("/expiry")
    public String getTokenExpiry(@RequestHeader("Authorization") String authHeader) {
        String token = authHeader.substring(7); // Remove "Bearer "
        Date expiry = jwtUtil.extractExpiration(token);
        return "Token expires at: " + expiry;
    }
}