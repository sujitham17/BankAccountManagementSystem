package com.wipro.bank.main;

import java.util.Date;

import com.wipro.bank.bean.TransferBean;
import com.wipro.bank.service.BankService;

public class Main {

    public static void main(String[] args) throws Exception {

        BankService service = new BankService();
        System.out.println(service.checkBalance("1234567892"));

       
        TransferBean transferBean = new TransferBean(1, "1234567890", "1234567891", new Date(), 69500);
        System.out.println(service.transfer(transferBean));

    
        System.out.println(service.checkBalance("1234567890"));
        System.out.println(service.checkBalance("1234567891"));
    }
}