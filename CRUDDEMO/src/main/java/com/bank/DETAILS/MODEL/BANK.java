package com.bank.DETAILS.MODEL;

import jakarta.persistence.*;

@Entity
public class BANK {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private long acNo;
    private String name;
    private String branch;
    private int deposit;
    private int withdraw;
    private int crBal;

    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public long getAcNo()
    {
        return acNo;
    }

    public void setAcNo(long acNo)
    {
        this.acNo = acNo;
    }

    public String getName()
    {
        return name;
    }

    public void setName(String name)
    {
        this.name = name;
    }

    public String getBranch()
    {
        return branch;
    }

    public void setBranch(String branch) { this.branch = branch; }

    public int getDeposit() { return deposit; }
    public void setDeposit(int deposit) { this.deposit = deposit; }

    public int getWithdraw() { return withdraw; }
    public void setWithdraw(int withdraw) { this.withdraw = withdraw; }

    public int getCrBal() { return crBal; }
    public void setCrBal(int crBal) { this.crBal = crBal; }
}
