package com.bank.DETAILS.CONTROLLER;

import com.bank.DETAILS.MODEL.BankEntry;
import com.bank.DETAILS.SERVICE.BankService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "http://localhost:5500")
public class BankController {

    @Autowired
    private BankService bankService;

    @GetMapping ("/accounts")
    public List<BankEntry> getAllAccounts() {
        return bankService.getAllAccounts();
    }

    @PostMapping("/accounts/new")
    public String newEntry(@RequestBody BankEntry bank) {
        bankService.newEntry(bank);
        return "Account created successfully for " + bank.getName();
    }

    @PutMapping("/accounts/edit")
    public String updateEntry(@RequestBody BankEntry bank) {
        bankService.updateEntry(bank);
        return "Account updated for A/C No: " + bank.getAcNo();
    }

    @DeleteMapping("/accounts/{id}")
    public String deleteEntry(@PathVariable int id) {
        bankService.deleteEntry(id);
        return "Deleted successfully (ID: " + id + ")";
    }
}
