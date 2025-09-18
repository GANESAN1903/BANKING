package com.bank.DETAILS.MODEL;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Entity
@NoArgsConstructor
@AllArgsConstructor
public class BankEntry
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private long acNo;
    private String name;
    private String branch;
    private int deposit;
    private int withdraw;
    private int crBal;
}
