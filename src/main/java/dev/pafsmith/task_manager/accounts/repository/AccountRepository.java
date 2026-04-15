package dev.pafsmith.task_manager.accounts.repository;

import dev.pafsmith.task_manager.accounts.entity.Account;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AccountRepository extends JpaRepository<Account, Long> {
  Account findByEmail(String email);
}
