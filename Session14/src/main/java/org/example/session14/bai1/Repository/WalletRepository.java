package org.example.session14.bai1.Repository;

import org.example.session14.bai1.model.Wallet;
import org.springframework.data.jpa.repository.JpaRepository;

public interface WalletRepository extends JpaRepository<Wallet, Long> {
}