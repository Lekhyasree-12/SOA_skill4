package soa.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import soa.model.Account;

public interface AccountRepo extends JpaRepository<Account, String> {
}