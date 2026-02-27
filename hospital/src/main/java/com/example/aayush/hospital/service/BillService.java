package com.example.aayush.hospital.service;

import com.example.aayush.hospital.models.Bill;
import com.example.aayush.hospital.repository.BillRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BillService {

    private static final Logger logger = LoggerFactory.getLogger(DoctorService.class);

    @Autowired
    private BillRepository billRepository;

    public Page<Bill> getAllBills(int page, int size){
        try{
            System.out.println("into Bill service layer");
            Pageable pageable = PageRequest.of(page, size);
            return billRepository.findAll(pageable);
        }
        catch(Exception e){
            System.out.println("Error message" + e.getMessage());
            logger.error("An error occured while fetching all bills: {}", e.getMessage());
            return null;
        }
    }

    public Bill getBillById(Long id){
        try{
            return null;
        }
        catch(Exception e){
            System.out.println("Error message" + e.getMessage());
            return null;
        }
    }

    public Bill createBill(Bill bill){
        try{
            return null;
        }
        catch(Exception e){
            System.out.println("Error message" + e.getMessage());
            logger.error("An error occured while creating doctor: {}", e.getMessage());
            return null;
        }
    }

    public void deleteBill(Long id){
        try{

        }
        catch(Exception e){
            System.out.println("Error message" + e.getMessage());
            logger.error("An error occured while deleting doctor by ID {}: {}", id, e.getMessage());
        }
    }

    public void updateBill(Long id, Bill bill){
        try{

        }
        catch(Exception e){
            System.out.println("Error message" + e.getMessage());
            logger.error("An error occured while updating doctor by ID {}: {}", id, e.getMessage());
        }
    }



}
