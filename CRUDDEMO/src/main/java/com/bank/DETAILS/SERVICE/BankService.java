package com.bank.DETAILS.SERVICE;

import com.bank.DETAILS.MODEL.BankEntry;
import com.bank.DETAILS.REPOSIT.BankEntryRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BankService {

    @Autowired
    private BankEntryRepo bankEntryRepo;

    public List<BankEntry> getAllAccounts() {
        return bankEntryRepo.findAll();
    }

    public void newEntry(BankEntry entry) {
        bankEntryRepo.save(entry);
    }

    public void updateEntry(BankEntry bank) {
        BankEntry existing = bankEntryRepo.findByAcNo(bank.getAcNo());

        if (existing != null)
        {
            int newBalance = existing.getCrBal() + bank.getDeposit() - bank.getWithdraw();
            existing.setCrBal(newBalance);

            if (bank.getName() != null) existing.setName(bank.getName());
            if (bank.getBranch() != null) existing.setBranch(bank.getBranch());

            existing.setDeposit(bank.getDeposit());
            existing.setWithdraw(bank.getWithdraw());

            bankEntryRepo.save(existing);
        }
    }

    public void deleteEntry(int id) {
        bankEntryRepo.deleteById(id);
    }
}
