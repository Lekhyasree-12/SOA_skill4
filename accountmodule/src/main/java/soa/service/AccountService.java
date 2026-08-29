package soa.service;

import java.util.Date;
import java.util.List;

import org.springframework.stereotype.Service;

import soa.model.Account;
import soa.repo.AccountRepo;
import soa.security.JwtUtil;

@Service
public class AccountService {

    private final AccountRepo accountRepository;
    private final JwtUtil jwtUtil;

    public AccountService(AccountRepo accountRepository, JwtUtil jwtUtil) {
        this.accountRepository = accountRepository;
        this.jwtUtil = jwtUtil;
    }

    // Signup
    public Account signup(Account account) {
        return accountRepository.save(account);
    }

    // Get all accounts
    public List<Account> getAllAccounts() {
        return accountRepository.findAll();
    }

    // Get account by username
    public Account getAccount(String username) {
        return accountRepository.findById(username).orElse(null);
    }

    // Get JWT token expiry
    public Date getTokenExpiry(String authHeader) {
        String token = authHeader.substring(7); // Remove "Bearer "
        return jwtUtil.extractExpiration(token);
    }
}