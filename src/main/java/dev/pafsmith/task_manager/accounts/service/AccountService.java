package dev.pafsmith.task_manager.accounts.service;

import org.springframework.stereotype.Service;

import dev.pafsmith.task_manager.accounts.repository.AccountRepository;

@Service
public class AccountService {

  private final AccountRepository accountRepository;

  public AccountService(AccountRepository accountRepository) {
    this.accountRepository = accountRepository;
  }

}
