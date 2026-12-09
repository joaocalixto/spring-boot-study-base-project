package com.example.demo.repository;

import com.example.demo.entity.AccountEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Acesso à tabela "users". O Spring Data gera a implementação.
 * Já vem com findById, findAll, save, deleteById etc.
 */
@Repository
public interface AccountRepository extends JpaRepository<AccountEntity, Long> {
}
