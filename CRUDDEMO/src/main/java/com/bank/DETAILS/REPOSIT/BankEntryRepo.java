package com.bank.DETAILS.REPOSIT;

import com.bank.DETAILS.MODEL.BankEntry;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BankEntryRepo extends JpaRepository<BankEntry, Integer> {
    BankEntry findByAcNo(long acNo);
}
